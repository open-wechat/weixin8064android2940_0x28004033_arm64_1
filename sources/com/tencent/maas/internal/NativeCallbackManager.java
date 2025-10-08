package com.tencent.maas.internal;

import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes12.dex */
public class NativeCallbackManager {
    public static final int INVALID_CALLBACK_ID = -1;
    private static final int MSG_INVOKE_CALLBACK = 1000001;
    private static final String TAG = "NativeCallbackManager";
    private final HandlerThread mCallbackHandlerThread;
    private final SparseArray<a> mCallbackMap;
    private final ReentrantReadWriteLock mCallbackMapLock;
    private final SparseArray<b> mCallbackWithReturnReturnValueMap;
    private final AtomicInteger mCurrentID;
    private final SparseIntArray mProgressCallbackMap;
    private final c myHandler;

    /* loaded from: classes6.dex */
    public static abstract class CallbackArgs {
    }

    public NativeCallbackManager() {
        this.mCurrentID = new AtomicInteger(0);
        this.mCallbackMapLock = new ReentrantReadWriteLock();
        this.mCallbackMap = new SparseArray<>();
        this.mProgressCallbackMap = new SparseIntArray();
        this.mCallbackWithReturnReturnValueMap = new SparseArray<>();
        HandlerThread handlerThread = new HandlerThread(TAG);
        this.mCallbackHandlerThread = handlerThread;
        handlerThread.start();
        this.myHandler = new c(this, handlerThread.getLooper());
    }

    private Object invokeWithReturnValue(int i16, CallbackArgs callbackArgs, SparseArray<b> sparseArray) {
        b bVar;
        ReentrantReadWriteLock.ReadLock lock = this.mCallbackMapLock.readLock();
        lock.lock();
        try {
            bVar = sparseArray.get(i16);
            lock.unlock();
        } catch (Exception unused) {
            lock.unlock();
            bVar = null;
        } catch (Throwable th6) {
            lock.unlock();
            throw th6;
        }
        if (bVar == null) {
            return null;
        }
        Object objInvoke = bVar.invoke(callbackArgs);
        if (bVar.callOnce) {
            ReentrantReadWriteLock.WriteLock writeLock = this.mCallbackMapLock.writeLock();
            writeLock.lock();
            try {
                this.mCallbackMap.remove(i16);
            } catch (Exception unused2) {
            } catch (Throwable th7) {
                writeLock.unlock();
                throw th7;
            }
            writeLock.unlock();
        }
        return objInvoke;
    }

    private void notifyInvokeCallback(int i16) {
        notifyInvokeCallbackArg(i16, null);
    }

    private void notifyInvokeCallbackArg(int i16, CallbackArgs callbackArgs) {
        this.myHandler.obtainMessage(1000001, i16, 0, callbackArgs).sendToTarget();
    }

    private Object notifyInvokeCallbackArgWithReturnValue(int i16, CallbackArgs callbackArgs) {
        return invokeWithReturnValue(i16, callbackArgs, this.mCallbackWithReturnReturnValueMap);
    }

    public int registerCallback(a aVar) {
        int iIncrementAndGet = this.mCurrentID.incrementAndGet();
        ReentrantReadWriteLock.WriteLock writeLock = this.mCallbackMapLock.writeLock();
        writeLock.lock();
        try {
            this.mCallbackMap.put(iIncrementAndGet, aVar);
        } catch (Exception unused) {
        } catch (Throwable th6) {
            writeLock.unlock();
            throw th6;
        }
        writeLock.unlock();
        return iIncrementAndGet;
    }

    public int registerCallbackWithReturnValue(b bVar) {
        int iIncrementAndGet = this.mCurrentID.incrementAndGet();
        ReentrantReadWriteLock.WriteLock writeLock = this.mCallbackMapLock.writeLock();
        writeLock.lock();
        try {
            this.mCallbackWithReturnReturnValueMap.put(iIncrementAndGet, bVar);
        } catch (Exception unused) {
        } catch (Throwable th6) {
            writeLock.unlock();
            throw th6;
        }
        writeLock.unlock();
        return iIncrementAndGet;
    }

    public int[] registerProgressWithComplete(a aVar, a aVar2) {
        if (aVar == null || aVar2 == null) {
            return new int[]{-1, -1};
        }
        int iRegisterCallback = registerCallback(aVar);
        int iRegisterCallback2 = registerCallback(aVar2);
        ReentrantReadWriteLock.WriteLock writeLock = this.mCallbackMapLock.writeLock();
        writeLock.lock();
        try {
            this.mProgressCallbackMap.put(iRegisterCallback2, iRegisterCallback);
        } catch (Exception unused) {
        } catch (Throwable th6) {
            writeLock.unlock();
            throw th6;
        }
        writeLock.unlock();
        return new int[]{iRegisterCallback, iRegisterCallback2};
    }

    public void removeAllCallback() {
        ReentrantReadWriteLock.WriteLock writeLock = this.mCallbackMapLock.writeLock();
        writeLock.lock();
        try {
            this.mCallbackMap.clear();
        } catch (Exception unused) {
        } catch (Throwable th6) {
            writeLock.unlock();
            throw th6;
        }
        writeLock.unlock();
    }

    public void removeAllCallbackWithReturnValue() {
        ReentrantReadWriteLock.WriteLock writeLock = this.mCallbackMapLock.writeLock();
        writeLock.lock();
        try {
            this.mCallbackWithReturnReturnValueMap.clear();
        } catch (Exception unused) {
        } catch (Throwable th6) {
            writeLock.unlock();
            throw th6;
        }
        writeLock.unlock();
    }

    public NativeCallbackManager(Looper looper) {
        this.mCurrentID = new AtomicInteger(0);
        this.mCallbackMapLock = new ReentrantReadWriteLock();
        this.mCallbackMap = new SparseArray<>();
        this.mProgressCallbackMap = new SparseIntArray();
        this.mCallbackWithReturnReturnValueMap = new SparseArray<>();
        this.myHandler = new c(this, looper);
        this.mCallbackHandlerThread = null;
    }
}
