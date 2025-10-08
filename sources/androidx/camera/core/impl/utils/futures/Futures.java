package androidx.camera.core.impl.utils.futures;

import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.ImmediateFuture;
import f4.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import m3.k;
import m3.m;
import m3.p;
import m3.t;
import o0.a;

/* loaded from: classes14.dex */
public final class Futures {
    private static final a IDENTITY_FUNCTION = new a() { // from class: androidx.camera.core.impl.utils.futures.Futures.2
        @Override // o0.a
        public Object apply(Object obj) {
            return obj;
        }
    };

    /* renamed from: androidx.camera.core.impl.utils.futures.Futures$1 */
    public class AnonymousClass1<I, O> implements AsyncFunction<I, O> {
        public AnonymousClass1() {
        }

        @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
        public ma.a apply(I i16) {
            return Futures.immediateFuture(aVar.apply(i16));
        }
    }

    /* renamed from: androidx.camera.core.impl.utils.futures.Futures$2 */
    /* loaded from: classes11.dex */
    public class AnonymousClass2 implements a {
        @Override // o0.a
        public Object apply(Object obj) {
            return obj;
        }
    }

    /* renamed from: androidx.camera.core.impl.utils.futures.Futures$3 */
    /* loaded from: classes11.dex */
    public class AnonymousClass3<I> implements FutureCallback<I> {
        final /* synthetic */ a val$function;

        public AnonymousClass3(a aVar) {
            aVar = aVar;
        }

        @Override // androidx.camera.core.impl.utils.futures.FutureCallback
        public void onFailure(Throwable th6) {
            kVar.b(th6);
        }

        @Override // androidx.camera.core.impl.utils.futures.FutureCallback
        public void onSuccess(I i16) {
            try {
                kVar.a(aVar.apply(i16));
            } catch (Throwable th6) {
                kVar.b(th6);
            }
        }
    }

    /* renamed from: androidx.camera.core.impl.utils.futures.Futures$4 */
    /* loaded from: classes11.dex */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            aVar.cancel(true);
        }
    }

    /* loaded from: classes13.dex */
    public static final class CallbackListener<V> implements Runnable {
        final FutureCallback<? super V> mCallback;
        final Future<V> mFuture;

        public CallbackListener(Future<V> future, FutureCallback<? super V> futureCallback) {
            this.mFuture = future;
            this.mCallback = futureCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.mCallback.onSuccess(Futures.getDone(this.mFuture));
            } catch (Error e16) {
                e = e16;
                this.mCallback.onFailure(e);
            } catch (RuntimeException e17) {
                e = e17;
                this.mCallback.onFailure(e);
            } catch (ExecutionException e18) {
                this.mCallback.onFailure(e18.getCause());
            }
        }

        public String toString() {
            return CallbackListener.class.getSimpleName() + "," + this.mCallback;
        }
    }

    private Futures() {
    }

    public static <V> void addCallback(ma.a aVar, FutureCallback<? super V> futureCallback, Executor executor) {
        futureCallback.getClass();
        aVar.addListener(new CallbackListener(aVar, futureCallback), executor);
    }

    public static <V> ma.a allAsList(Collection<? extends ma.a> collection) {
        return new ListFuture(new ArrayList(collection), true, CameraXExecutors.directExecutor());
    }

    public static <V> V getDone(Future<V> future) {
        h.e(future.isDone(), "Future was expected to be done, " + future);
        return (V) getUninterruptibly(future);
    }

    public static <V> V getUninterruptibly(Future<V> future) {
        V v16;
        boolean z16 = false;
        while (true) {
            try {
                v16 = future.get();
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
        return v16;
    }

    public static <V> ma.a immediateFailedFuture(Throwable th6) {
        return new ImmediateFuture.ImmediateFailedFuture(th6);
    }

    public static <V> ScheduledFuture<V> immediateFailedScheduledFuture(Throwable th6) {
        return new ImmediateFuture.ImmediateFailedScheduledFuture(th6);
    }

    public static <V> ma.a immediateFuture(V v16) {
        return v16 == null ? ImmediateFuture.nullFuture() : new ImmediateFuture.ImmediateSuccessfulFuture(v16);
    }

    public static /* synthetic */ Object lambda$nonCancellationPropagating$0(ma.a aVar, k kVar) {
        propagateTransform(false, aVar, IDENTITY_FUNCTION, kVar, CameraXExecutors.directExecutor());
        return "nonCancellationPropagating[" + aVar + "]";
    }

    public static <V> ma.a nonCancellationPropagating(final ma.a aVar) {
        aVar.getClass();
        return aVar.isDone() ? aVar : p.a(new m() { // from class: androidx.camera.core.impl.utils.futures.Futures$$a
            @Override // m3.m
            public final Object attachCompleter(k kVar) {
                return Futures.lambda$nonCancellationPropagating$0(aVar, kVar);
            }
        });
    }

    public static <V> void propagate(ma.a aVar, k kVar) {
        propagateTransform(aVar, IDENTITY_FUNCTION, kVar, CameraXExecutors.directExecutor());
    }

    private static <I, O> void propagateTransform(boolean z16, ma.a aVar, a aVar2, k kVar, Executor executor) {
        aVar.getClass();
        aVar2.getClass();
        kVar.getClass();
        executor.getClass();
        addCallback(aVar, new FutureCallback<I>() { // from class: androidx.camera.core.impl.utils.futures.Futures.3
            final /* synthetic */ a val$function;

            public AnonymousClass3(a aVar22) {
                aVar = aVar22;
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onFailure(Throwable th6) {
                kVar.b(th6);
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onSuccess(I i16) {
                try {
                    kVar.a(aVar.apply(i16));
                } catch (Throwable th6) {
                    kVar.b(th6);
                }
            }
        }, executor);
        if (z16) {
            AnonymousClass4 anonymousClass4 = new Runnable() { // from class: androidx.camera.core.impl.utils.futures.Futures.4
                public AnonymousClass4() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    aVar.cancel(true);
                }
            };
            Executor executorDirectExecutor = CameraXExecutors.directExecutor();
            t tVar = kVar.f302101c;
            if (tVar != null) {
                tVar.addListener(anonymousClass4, executorDirectExecutor);
            }
        }
    }

    public static <V> ma.a successfulAsList(Collection<? extends ma.a> collection) {
        return new ListFuture(new ArrayList(collection), false, CameraXExecutors.directExecutor());
    }

    public static <I, O> ma.a transform(ma.a aVar, a aVar2, Executor executor) {
        aVar2.getClass();
        return transformAsync(aVar, new AsyncFunction<I, O>() { // from class: androidx.camera.core.impl.utils.futures.Futures.1
            public AnonymousClass1() {
            }

            @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
            public ma.a apply(I i16) {
                return Futures.immediateFuture(aVar.apply(i16));
            }
        }, executor);
    }

    public static <I, O> ma.a transformAsync(ma.a aVar, AsyncFunction<? super I, ? extends O> asyncFunction, Executor executor) {
        ChainingListenableFuture chainingListenableFuture = new ChainingListenableFuture(asyncFunction, aVar);
        aVar.addListener(chainingListenableFuture, executor);
        return chainingListenableFuture;
    }

    public static <I, O> void propagateTransform(ma.a aVar, a aVar2, k kVar, Executor executor) {
        propagateTransform(true, aVar, aVar2, kVar, executor);
    }
}
