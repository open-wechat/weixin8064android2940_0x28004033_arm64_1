package androidx.lifecycle;

import android.os.Looper;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class g0 {
    static final Object NOT_SET = new Object();
    static final int START_VERSION = -1;
    int mActiveCount;
    private boolean mChangingActiveState;
    private volatile Object mData;
    final Object mDataLock;
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    private n0.h mObservers;
    volatile Object mPendingData;
    private final Runnable mPostValueRunnable;
    private int mVersion;

    public g0(Object obj) {
        this.mDataLock = new Object();
        this.mObservers = new n0.h();
        this.mActiveCount = 0;
        this.mPendingData = NOT_SET;
        this.mPostValueRunnable = new d0(this);
        this.mData = obj;
        this.mVersion = 0;
    }

    public static void assertMainThread(String str) {
        ((m0.d) m0.b.a().f301584a).getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    public final void a(f0 f0Var) {
        if (f0Var.f7299e) {
            if (!f0Var.d()) {
                f0Var.a(false);
                return;
            }
            int i16 = f0Var.f7300f;
            int i17 = this.mVersion;
            if (i16 >= i17) {
                return;
            }
            f0Var.f7300f = i17;
            f0Var.f7298d.onChanged(this.mData);
        }
    }

    public void changeActiveCounter(int i16) {
        int i17 = this.mActiveCount;
        this.mActiveCount = i16 + i17;
        if (this.mChangingActiveState) {
            return;
        }
        this.mChangingActiveState = true;
        while (true) {
            try {
                int i18 = this.mActiveCount;
                if (i17 == i18) {
                    return;
                }
                boolean z16 = i17 == 0 && i18 > 0;
                boolean z17 = i17 > 0 && i18 == 0;
                if (z16) {
                    onActive();
                } else if (z17) {
                    onInactive();
                }
                i17 = i18;
            } finally {
                this.mChangingActiveState = false;
            }
        }
    }

    public void dispatchingValue(f0 f0Var) {
        if (this.mDispatchingValue) {
            this.mDispatchInvalidated = true;
            return;
        }
        this.mDispatchingValue = true;
        do {
            this.mDispatchInvalidated = false;
            if (f0Var != null) {
                a(f0Var);
                f0Var = null;
            } else {
                n0.h hVar = this.mObservers;
                hVar.getClass();
                n0.e eVar = new n0.e(hVar);
                hVar.f307899f.put(eVar, Boolean.FALSE);
                while (eVar.hasNext()) {
                    a((f0) ((Map.Entry) eVar.next()).getValue());
                    if (this.mDispatchInvalidated) {
                        break;
                    }
                }
            }
        } while (this.mDispatchInvalidated);
        this.mDispatchingValue = false;
    }

    public Object getValue() {
        Object obj = this.mData;
        if (obj != NOT_SET) {
            return obj;
        }
        return null;
    }

    int getVersion() {
        return this.mVersion;
    }

    public boolean hasActiveObservers() {
        return this.mActiveCount > 0;
    }

    public boolean hasObservers() {
        return this.mObservers.f307900g > 0;
    }

    public void observe(y yVar, k0 k0Var) {
        assertMainThread("observe");
        if (yVar.getLifecycle().b() == n.DESTROYED) {
            return;
        }
        LiveData$LifecycleBoundObserver liveData$LifecycleBoundObserver = new LiveData$LifecycleBoundObserver(this, yVar, k0Var);
        f0 f0Var = (f0) this.mObservers.e(k0Var, liveData$LifecycleBoundObserver);
        if (f0Var != null && !f0Var.c(yVar)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (f0Var != null) {
            return;
        }
        yVar.getLifecycle().a(liveData$LifecycleBoundObserver);
    }

    public void observeForever(k0 k0Var) {
        assertMainThread("observeForever");
        e0 e0Var = new e0(this, k0Var);
        f0 f0Var = (f0) this.mObservers.e(k0Var, e0Var);
        if (f0Var instanceof LiveData$LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (f0Var != null) {
            return;
        }
        e0Var.a(true);
    }

    public void onActive() {
    }

    public void onInactive() {
    }

    public void postValue(Object obj) {
        boolean z16;
        synchronized (this.mDataLock) {
            z16 = this.mPendingData == NOT_SET;
            this.mPendingData = obj;
        }
        if (z16) {
            m0.b.a().b(this.mPostValueRunnable);
        }
    }

    public void removeObserver(k0 k0Var) {
        assertMainThread("removeObserver");
        f0 f0Var = (f0) this.mObservers.g(k0Var);
        if (f0Var == null) {
            return;
        }
        f0Var.b();
        f0Var.a(false);
    }

    public void removeObservers(y yVar) {
        assertMainThread("removeObservers");
        Iterator it = this.mObservers.iterator();
        while (true) {
            n0.f fVar = (n0.f) it;
            if (!fVar.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) fVar.next();
            if (((f0) entry.getValue()).c(yVar)) {
                removeObserver((k0) entry.getKey());
            }
        }
    }

    public void setValue(Object obj) {
        assertMainThread("setValue");
        this.mVersion++;
        this.mData = obj;
        dispatchingValue(null);
    }

    public g0() {
        this.mDataLock = new Object();
        this.mObservers = new n0.h();
        this.mActiveCount = 0;
        Object obj = NOT_SET;
        this.mPendingData = obj;
        this.mPostValueRunnable = new d0(this);
        this.mData = obj;
        this.mVersion = -1;
    }
}
