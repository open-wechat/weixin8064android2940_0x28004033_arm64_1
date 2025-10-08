package androidx.camera.core.impl.utils.futures;

import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import ma.a;

/* loaded from: classes14.dex */
class ChainingListenableFuture<I, O> extends FutureChain<O> implements Runnable {
    private AsyncFunction<? super I, ? extends O> mFunction;
    private a mInputFuture;
    private final BlockingQueue<Boolean> mMayInterruptIfRunningChannel = new LinkedBlockingQueue(1);
    private final CountDownLatch mOutputCreated = new CountDownLatch(1);
    volatile a mOutputFuture;

    public ChainingListenableFuture(AsyncFunction<? super I, ? extends O> asyncFunction, a aVar) {
        asyncFunction.getClass();
        this.mFunction = asyncFunction;
        aVar.getClass();
        this.mInputFuture = aVar;
    }

    private <E> void putUninterruptibly(BlockingQueue<E> blockingQueue, E e16) {
        boolean z16 = false;
        while (true) {
            try {
                blockingQueue.put(e16);
                break;
            } catch (InterruptedException unused) {
                z16 = true;
            } catch (Throwable th6) {
                if (z16) {
                    Thread.currentThread().interrupt();
                }
                throw th6;
            }
        }
        if (z16) {
            Thread.currentThread().interrupt();
        }
    }

    private <E> E takeUninterruptibly(BlockingQueue<E> blockingQueue) {
        E eTake;
        boolean z16 = false;
        while (true) {
            try {
                eTake = blockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z16 = true;
            } catch (Throwable th6) {
                if (z16) {
                    Thread.currentThread().interrupt();
                }
                throw th6;
            }
        }
        if (z16) {
            Thread.currentThread().interrupt();
        }
        return eTake;
    }

    @Override // androidx.camera.core.impl.utils.futures.FutureChain, java.util.concurrent.Future
    public boolean cancel(boolean z16) {
        if (!super.cancel(z16)) {
            return false;
        }
        putUninterruptibly(this.mMayInterruptIfRunningChannel, Boolean.valueOf(z16));
        cancel(this.mInputFuture, z16);
        cancel(this.mOutputFuture, z16);
        return true;
    }

    @Override // androidx.camera.core.impl.utils.futures.FutureChain, java.util.concurrent.Future
    public O get() throws ExecutionException, InterruptedException {
        if (!isDone()) {
            a aVar = this.mInputFuture;
            if (aVar != null) {
                aVar.get();
            }
            this.mOutputCreated.await();
            a aVar2 = this.mOutputFuture;
            if (aVar2 != null) {
                aVar2.get();
            }
        }
        return (O) super.get();
    }

    @Override // java.lang.Runnable
    public void run() {
        final a aVarApply;
        try {
        } catch (Exception e16) {
            setException(e16);
        }
        try {
            try {
                try {
                    aVarApply = this.mFunction.apply(Futures.getUninterruptibly(this.mInputFuture));
                    this.mOutputFuture = aVarApply;
                } catch (Error e17) {
                    setException(e17);
                } catch (UndeclaredThrowableException e18) {
                    setException(e18.getCause());
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e19) {
                setException(e19.getCause());
            }
            if (!isCancelled()) {
                aVarApply.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.ChainingListenableFuture.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            try {
                                ChainingListenableFuture.this.set(Futures.getUninterruptibly(aVarApply));
                            } catch (CancellationException unused2) {
                                ChainingListenableFuture.this.cancel(false);
                                ChainingListenableFuture.this.mOutputFuture = null;
                                return;
                            } catch (ExecutionException e26) {
                                ChainingListenableFuture.this.setException(e26.getCause());
                            }
                            ChainingListenableFuture.this.mOutputFuture = null;
                        } catch (Throwable th6) {
                            ChainingListenableFuture.this.mOutputFuture = null;
                            throw th6;
                        }
                    }
                }, CameraXExecutors.directExecutor());
                this.mFunction = null;
                this.mInputFuture = null;
                this.mOutputCreated.countDown();
                return;
            }
            aVarApply.cancel(((Boolean) takeUninterruptibly(this.mMayInterruptIfRunningChannel)).booleanValue());
            this.mOutputFuture = null;
            this.mFunction = null;
            this.mInputFuture = null;
            this.mOutputCreated.countDown();
        } catch (Throwable th6) {
            this.mFunction = null;
            this.mInputFuture = null;
            this.mOutputCreated.countDown();
            throw th6;
        }
    }

    private void cancel(Future<?> future, boolean z16) {
        if (future != null) {
            future.cancel(z16);
        }
    }

    @Override // androidx.camera.core.impl.utils.futures.FutureChain, java.util.concurrent.Future
    public O get(long j16, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j16 = timeUnit2.convert(j16, timeUnit);
                timeUnit = timeUnit2;
            }
            a aVar = this.mInputFuture;
            if (aVar != null) {
                long jNanoTime = System.nanoTime();
                aVar.get(j16, timeUnit);
                j16 -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (this.mOutputCreated.await(j16, timeUnit)) {
                j16 -= Math.max(0L, System.nanoTime() - jNanoTime2);
                a aVar2 = this.mOutputFuture;
                if (aVar2 != null) {
                    aVar2.get(j16, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return (O) super.get(j16, timeUnit);
    }
}
