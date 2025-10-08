package org.chromium.base;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes14.dex */
public final class CallbackController {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private ArrayList<WeakReference<Cancelable>> mCancelables = new ArrayList<>();
    private final ReentrantLock mReentrantLock = new ReentrantLock(true);

    public static class AutoCloseableLock implements AutoCloseable {
        private boolean mIsLocked;
        private final Lock mLock;

        private AutoCloseableLock(Lock lock, boolean z16) {
            this.mLock = lock;
            this.mIsLocked = z16;
        }

        public static AutoCloseableLock lock(Lock lock) {
            lock.lock();
            return new AutoCloseableLock(lock, true);
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            if (!this.mIsLocked) {
                throw new IllegalStateException("mLock isn't locked.");
            }
            this.mIsLocked = false;
            this.mLock.unlock();
        }
    }

    public interface Cancelable {
        void cancel();
    }

    public class CancelableCallback<T> implements Cancelable, Callback<T> {
        private Callback<T> mCallback;

        @Override // org.chromium.base.CallbackController.Cancelable
        public void cancel() {
            this.mCallback = null;
        }

        @Override // org.chromium.base.Callback
        /* renamed from: onResult */
        public void lambda$bind$0(T t16) {
            AutoCloseableLock autoCloseableLockLock = AutoCloseableLock.lock(CallbackController.this.mReentrantLock);
            try {
                Callback<T> callback = this.mCallback;
                if (callback != null) {
                    callback.lambda$bind$0(t16);
                }
                if (autoCloseableLockLock != null) {
                    autoCloseableLockLock.close();
                }
            } catch (Throwable th6) {
                if (autoCloseableLockLock != null) {
                    try {
                        autoCloseableLockLock.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        }

        private CancelableCallback(Callback<T> callback) {
            this.mCallback = callback;
        }
    }

    public class CancelableRunnable implements Cancelable, Runnable {
        private Runnable mRunnable;

        @Override // org.chromium.base.CallbackController.Cancelable
        public void cancel() {
            this.mRunnable = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            AutoCloseableLock autoCloseableLockLock = AutoCloseableLock.lock(CallbackController.this.mReentrantLock);
            try {
                Runnable runnable = this.mRunnable;
                if (runnable != null) {
                    runnable.run();
                }
                if (autoCloseableLockLock != null) {
                    autoCloseableLockLock.close();
                }
            } catch (Throwable th6) {
                if (autoCloseableLockLock != null) {
                    try {
                        autoCloseableLockLock.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        }

        private CancelableRunnable(Runnable runnable) {
            this.mRunnable = runnable;
        }
    }

    private void checkNotCanceled() {
        if (this.mCancelables == null) {
            throw new IllegalStateException("This CallbackController has already been destroyed.");
        }
    }

    public void destroy() {
        AutoCloseableLock autoCloseableLockLock = AutoCloseableLock.lock(this.mReentrantLock);
        try {
            checkNotCanceled();
            Iterator it = CollectionUtil.strengthen(this.mCancelables).iterator();
            while (it.hasNext()) {
                ((Cancelable) it.next()).cancel();
            }
            this.mCancelables = null;
            if (autoCloseableLockLock != null) {
                autoCloseableLockLock.close();
            }
        } catch (Throwable th6) {
            if (autoCloseableLockLock != null) {
                try {
                    autoCloseableLockLock.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public <T> Callback<T> makeCancelable(Callback<T> callback) {
        AutoCloseableLock autoCloseableLockLock = AutoCloseableLock.lock(this.mReentrantLock);
        try {
            checkNotCanceled();
            CancelableCallback cancelableCallback = new CancelableCallback(callback);
            this.mCancelables.add(new WeakReference<>(cancelableCallback));
            if (autoCloseableLockLock != null) {
                autoCloseableLockLock.close();
            }
            return cancelableCallback;
        } catch (Throwable th6) {
            if (autoCloseableLockLock != null) {
                try {
                    autoCloseableLockLock.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public Runnable makeCancelable(Runnable runnable) {
        AutoCloseableLock autoCloseableLockLock = AutoCloseableLock.lock(this.mReentrantLock);
        try {
            checkNotCanceled();
            CancelableRunnable cancelableRunnable = new CancelableRunnable(runnable);
            this.mCancelables.add(new WeakReference<>(cancelableRunnable));
            if (autoCloseableLockLock != null) {
                autoCloseableLockLock.close();
            }
            return cancelableRunnable;
        } catch (Throwable th6) {
            if (autoCloseableLockLock != null) {
                try {
                    autoCloseableLockLock.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }
}
