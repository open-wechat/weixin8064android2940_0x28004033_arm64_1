package com.tencent.mm.vending.base;

import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes15.dex */
public abstract class Vending<_Struct, _Index, _Change> implements c65.a {
    private static final int MESSAGE_DO_DESTROY = 2;
    private static final int MESSAGE_NOTIFY_DATA_LOADED = 1;
    private static final int MESSAGE_PREPARE_VENDING_DATA = 1;
    private static final int SYNC_MESSAGE_APPLY_CHANGE = 1;
    private static final int SYNC_MESSAGE_CLEAR_RESOLVED_ONLY = 3;
    private static final int SYNC_MESSAGE_PREPARE_DATA_DEGRADE = 2;
    private static final String TAG = "Vending";
    private v mArray;
    private byte[] mArrayDataLock;
    private AtomicBoolean mCallDestroyed;
    private volatile z55.d mDataChangedCallback;
    private volatile z55.d mDataResolvedCallback;
    private o mDeadlock;
    private boolean mFreezeDataChange;
    private boolean mHasPendingDataChange;
    private u mLoader;
    private byte[] mPendingDataChangeLock;
    private boolean mResolveFromVending;
    private Handler mSubscriberHandler;
    private Looper mSubscriberLooper;
    HashSet<w> mVendingDeferring;
    private Handler mVendingHandler;
    private Looper mVendingLooper;
    private b0 mVendingSync;

    public Vending() {
        this(Looper.getMainLooper());
    }

    public void callPrepareVendingData() {
        if (this.mCallDestroyed.get()) {
            return;
        }
        d65.b.b(TAG, "Vending.callPrepareVendingData()", new Object[0]);
        this.mVendingSync.a(1, prepareVendingDataAsynchronous());
    }

    public void deadlock() {
        if (this.mDeadlock.f199341a.f199340a != null) {
            d65.b.a(TAG, "Catch deadlock! Tell Carl! .. " + this.mDeadlock.f199341a.f199340a, new Object[0]);
            x xVar = this.mDeadlock.f199342b;
            if (xVar != null) {
                synchronized (xVar.f199357c) {
                    this.mDeadlock.f199342b.f199357c.notify();
                }
                o oVar = this.mDeadlock;
                oVar.f199341a.f199340a = null;
                oVar.f199342b = null;
            }
        }
    }

    public void deferResolved(w wVar, _Index _index, _Struct _struct) {
        if (this.mVendingDeferring.contains(wVar)) {
            x lock = getLock(_index);
            synchronized (lock.f199357c) {
                lock.f199361g = false;
                lockResolved(lock, _index, _struct);
            }
            notifyDataLoadedIfNeed(lock);
        }
    }

    private x forSubscriberSync(x xVar, _Index _index) {
        if (!g65.b.f236433b.f236434a.isAlive()) {
            d65.b.a(TAG, "Vending thread is not running!", new Object[0]);
            return xVar;
        }
        synchronized (xVar.f199357c) {
            boolean zRequestIndex = requestIndex(xVar, _index);
            if (!xVar.f199360f || xVar.f199358d) {
                if (!zRequestIndex) {
                    return xVar;
                }
                this.mDeadlock.f199341a.f199340a = _index;
                this.mDeadlock.f199342b = xVar;
                d65.b.b(TAG, "%s waiting %s", this, _index);
                long jNanoTime = System.nanoTime();
                try {
                    xVar.f199357c.wait();
                } catch (InterruptedException unused) {
                }
                d65.b.b(TAG, "%s waiting duration %s", this, Long.valueOf(System.nanoTime() - jNanoTime));
                o oVar = this.mDeadlock;
                oVar.f199341a.f199340a = null;
                oVar.f199342b = null;
            }
            return xVar;
        }
    }

    private _Struct getAsync(_Index _index) {
        if (invalidIndex(_index)) {
            return null;
        }
        x lock = getLock(_index);
        if (requestIndex(lock, _index) && !lock.f199358d) {
            return (_Struct) lock.f199356b;
        }
        return null;
    }

    private _Struct getSync(_Index _index) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != this.mSubscriberLooper && looperMyLooper != this.mVendingLooper) {
            throw new IllegalAccessError("Call from wrong looper");
        }
        if (this.mCallDestroyed.get()) {
            return null;
        }
        x lock = getLock(_index);
        if (invalidIndex(_index)) {
            return (_Struct) lock.f199356b;
        }
        if (looperMyLooper == this.mSubscriberLooper) {
            return (_Struct) forSubscriberSync(lock, _index).f199356b;
        }
        loadFromVending(lock, _index);
        return (_Struct) lock.f199356b;
    }

    public boolean loadFromVending(x xVar, _Index _index) {
        synchronized (xVar.f199357c) {
            if (xVar.f199360f && !xVar.f199358d && !xVar.f199359e) {
                return true;
            }
            this.mResolveFromVending = true;
            _Struct _structResolveAsynchronous = resolveAsynchronous(_index);
            this.mResolveFromVending = false;
            if (xVar.f199361g) {
                return false;
            }
            lockResolved(xVar, _index, _structResolveAsynchronous);
            return false;
        }
    }

    private void lockResolved(x xVar, _Index _index, _Struct _struct) {
        xVar.f199356b = _struct;
        xVar.f199355a = _index;
        xVar.f199358d = false;
        xVar.f199359e = false;
        xVar.f199360f = true;
        if (this.mDeadlock.f199342b == xVar) {
            xVar.f199362h = true;
        }
        xVar.f199357c.notify();
    }

    public void notifyDataLoadedIfNeed(x xVar) {
        if (xVar.f199362h) {
            xVar.f199362h = false;
        } else {
            Handler handler = this.mSubscriberHandler;
            handler.sendMessage(handler.obtainMessage(1, xVar));
        }
    }

    public void onDataResolved(_Index _index, _Struct _struct) {
        if (this.mCallDestroyed.get() || this.mDataResolvedCallback == null) {
            return;
        }
        z55.d dVar = this.mDataResolvedCallback;
        h65.a aVarB = h65.j.b(_index);
        synchronized (dVar) {
            dVar.x(aVarB);
        }
    }

    private void refillImpl(_Index _index, boolean z16) {
        looperCheckBoth();
        if (this.mCallDestroyed.get()) {
            return;
        }
        x lock = getLock(_index);
        synchronized (lock.f199357c) {
            if (lock.f199360f) {
                if (z16) {
                    lock.f199358d = true;
                } else {
                    lock.f199359e = true;
                }
            }
        }
        getAsync(_index);
    }

    private boolean requestIndex(x xVar, _Index _index) {
        if (invalidIndex(_index)) {
            return false;
        }
        if (this.mCallDestroyed.get()) {
            d65.b.a(TAG, "Vending.destroyed() has called.", new Object[0]);
            return false;
        }
        u uVar = this.mLoader;
        if (!uVar.f199350c.get()) {
            synchronized (uVar.f199351d) {
                uVar.f199348a.put(_index, t.PENDING);
            }
            Handler handler = uVar.f199352e;
            handler.sendMessageAtFrontOfQueue(handler.obtainMessage(0, _index));
        }
        requestIndexImpl(xVar, _index);
        return true;
    }

    public z55.b addVendingDataChangedCallback(p pVar) {
        z55.d dVar = this.mDataChangedCallback;
        dVar.getClass();
        z55.b bVar = new z55.b(pVar, dVar);
        synchronized (dVar) {
            dVar.f442006d.add(bVar);
        }
        return bVar;
    }

    public z55.b addVendingDataResolvedCallback(q qVar) {
        z55.d dVar = this.mDataResolvedCallback;
        dVar.getClass();
        z55.b bVar = new z55.b(qVar, dVar);
        synchronized (dVar) {
            dVar.f442006d.add(bVar);
        }
        return bVar;
    }

    public abstract void applyChangeSynchronized(_Change _change);

    @Override // c65.a
    public final void dead() {
        looperCheckBoth();
        d65.b.b(TAG, "Vending.destroy()", new Object[0]);
        this.mCallDestroyed.set(true);
        this.mVendingHandler.removeCallbacksAndMessages(null);
        this.mSubscriberHandler.removeCallbacksAndMessages(null);
        this.mLoader.f199350c.set(true);
        this.mLoader.a();
        Handler handler = this.mVendingHandler;
        handler.sendMessage(handler.obtainMessage(2));
    }

    public w defer(_Index _index) {
        looperCheckForVending();
        if (!this.mResolveFromVending) {
            d65.b.c(TAG, "Please call defer in resolveAsynchronous()", new Object[0]);
            return null;
        }
        getLock(_index).f199361g = true;
        w wVar = new w(this, _index);
        this.mVendingDeferring.add(wVar);
        return wVar;
    }

    public abstract void destroyAsynchronous();

    public void freezeDataChange() {
        if (this.mCallDestroyed.get()) {
            return;
        }
        synchronized (this.mPendingDataChangeLock) {
            this.mFreezeDataChange = true;
        }
    }

    public <T> T get(_Index _index) {
        return getSync(_index);
    }

    public u getLoader() {
        return this.mLoader;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x getLock(_Index _index) {
        x xVar;
        synchronized (this.mArrayDataLock) {
            xVar = (x) this.mArray.get(_index);
            if (xVar == null) {
                xVar = new x();
                this.mArray.put(_index, xVar);
            }
        }
        return xVar;
    }

    public Looper getLooper() {
        return this.mVendingLooper;
    }

    public boolean invalidIndex(_Index _index) {
        return false;
    }

    public void loaderClear() {
    }

    public void looperCheckBoth() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != this.mSubscriberLooper && looperMyLooper != this.mVendingLooper) {
            throw new IllegalAccessError("Call from wrong looper");
        }
    }

    public void looperCheckForSubscriber() {
        if (Looper.myLooper() != this.mSubscriberLooper) {
            throw new IllegalAccessError("Call from wrong looper");
        }
    }

    public void looperCheckForVending() {
        if (Looper.myLooper() != this.mVendingLooper) {
            throw new IllegalAccessError("Call from wrong looper");
        }
    }

    public void notifyVendingDataChange() {
        notifyVendingDataChange(false);
    }

    public void notifyVendingDataChangeSynchronize() {
        notifyVendingDataChange(true);
    }

    public <T> T peek(_Index _index) {
        x xVarPeekLock;
        if (this.mCallDestroyed.get() || invalidIndex(_index) || (xVarPeekLock = peekLock(_index)) == null || xVarPeekLock.f199358d) {
            return null;
        }
        return (T) xVarPeekLock.f199356b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x peekLock(_Index _index) {
        x xVar;
        synchronized (this.mArrayDataLock) {
            xVar = (x) this.mArray.get(_index);
        }
        return xVar;
    }

    public abstract _Change prepareVendingDataAsynchronous();

    public void removeVendingDataChangedCallback(p pVar) {
        z55.d dVar = this.mDataChangedCallback;
        dVar.getClass();
        z55.b bVar = new z55.b(pVar, dVar);
        synchronized (dVar) {
            dVar.f442006d.remove(bVar);
        }
    }

    public void removeVendingDataResolvedCallback(q qVar) {
        z55.d dVar = this.mDataResolvedCallback;
        dVar.getClass();
        z55.b bVar = new z55.b(qVar, dVar);
        synchronized (dVar) {
            dVar.f442006d.remove(bVar);
        }
    }

    public void request(_Index _index) {
        refillImpl(_index, false);
    }

    public void requestConsistent(_Index _index) {
        refillImpl(_index, true);
    }

    public void requestIndexImpl(x xVar, _Index _index) {
    }

    public abstract _Struct resolveAsynchronous(_Index _index);

    public void resolvedClear() {
        looperCheckBoth();
        if (this.mCallDestroyed.get()) {
            return;
        }
        this.mVendingSync.a(3, null);
    }

    public void synchronizing(int i16, Object obj) {
    }

    public void unfreezeDataChange() {
        if (this.mCallDestroyed.get()) {
            return;
        }
        synchronized (this.mPendingDataChangeLock) {
            this.mFreezeDataChange = false;
            if (this.mHasPendingDataChange) {
                notifyVendingDataChange();
                this.mHasPendingDataChange = false;
            }
        }
    }

    public Vending(Looper looper) {
        this.mCallDestroyed = new AtomicBoolean(false);
        this.mArrayDataLock = new byte[0];
        this.mPendingDataChangeLock = new byte[0];
        this.mHasPendingDataChange = false;
        this.mFreezeDataChange = false;
        this.mDeadlock = new o(null);
        f65.j jVar = f65.d.f226142a;
        this.mDataChangedCallback = new e(this, jVar);
        this.mDataResolvedCallback = new f(this, jVar);
        this.mArray = new v();
        this.mVendingDeferring = new HashSet<>();
        this.mResolveFromVending = false;
        this.mSubscriberLooper = looper;
        Looper looper2 = g65.b.f236433b.f236434a.getLooper();
        this.mVendingLooper = looper2;
        this.mArray.f199353d = new g(this);
        b0 b0Var = new b0(this.mSubscriberLooper, looper2);
        this.mVendingSync = b0Var;
        b0Var.f199328f = new h(this);
        this.mSubscriberHandler = new i(this, this.mSubscriberLooper);
        this.mVendingHandler = new j(this, this.mVendingLooper);
        this.mLoader = new u(this.mVendingLooper, new k(this));
    }

    private void notifyVendingDataChange(boolean z16) {
        if (this.mCallDestroyed.get()) {
            return;
        }
        if (Looper.myLooper() != this.mSubscriberLooper && Looper.myLooper() != this.mVendingLooper) {
            throw new IllegalAccessError("Call from wrong thread");
        }
        if (z16) {
            this.mVendingSync.a(2, null);
            return;
        }
        synchronized (this.mPendingDataChangeLock) {
            if (this.mFreezeDataChange) {
                this.mHasPendingDataChange = true;
                return;
            }
            if (Looper.myLooper() == this.mVendingLooper) {
                callPrepareVendingData();
                return;
            }
            this.mVendingHandler.removeMessages(1);
            Handler handler = this.mVendingHandler;
            handler.sendMessage(handler.obtainMessage(1));
            this.mVendingHandler.post(new l(this));
        }
    }
}
