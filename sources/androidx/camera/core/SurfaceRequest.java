package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import f4.h;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import m3.k;
import m3.m;
import m3.p;
import m3.t;
import ma.a;

/* loaded from: classes14.dex */
public final class SurfaceRequest {
    private final CameraInternal mCamera;
    private final DeferrableSurface mInternalDeferrableSurface;
    private final Object mLock = new Object();
    private final boolean mRGBA8888Required;
    private final k mRequestCancellationCompleter;
    private final Size mResolution;
    private final a mSessionStatusFuture;
    private final k mSurfaceCompleter;
    final a mSurfaceFuture;
    private TransformationInfo mTransformationInfo;
    private Executor mTransformationInfoExecutor;
    private TransformationInfoListener mTransformationInfoListener;

    public static final class RequestCancelledException extends RuntimeException {
        public RequestCancelledException(String str, Throwable th6) {
            super(str, th6);
        }
    }

    public static abstract class Result {
        public static final int RESULT_INVALID_SURFACE = 2;
        public static final int RESULT_REQUEST_CANCELLED = 1;
        public static final int RESULT_SURFACE_ALREADY_PROVIDED = 3;
        public static final int RESULT_SURFACE_USED_SUCCESSFULLY = 0;
        public static final int RESULT_WILL_NOT_PROVIDE_SURFACE = 4;

        @Retention(RetentionPolicy.SOURCE)
        public @interface ResultCode {
        }

        public static Result of(int i16, Surface surface) {
            return new AutoValue_SurfaceRequest_Result(i16, surface);
        }

        public abstract int getResultCode();

        public abstract Surface getSurface();
    }

    public static abstract class TransformationInfo {
        public static TransformationInfo of(Rect rect, int i16, int i17) {
            return new AutoValue_SurfaceRequest_TransformationInfo(rect, i16, i17);
        }

        public abstract Rect getCropRect();

        public abstract int getRotationDegrees();

        public abstract int getTargetRotation();
    }

    public interface TransformationInfoListener {
        void onTransformationInfoUpdate(TransformationInfo transformationInfo);
    }

    public SurfaceRequest(Size size, CameraInternal cameraInternal, boolean z16) {
        this.mResolution = size;
        this.mCamera = cameraInternal;
        this.mRGBA8888Required = z16;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        final a aVarA = p.a(new m() { // from class: androidx.camera.core.SurfaceRequest$$c
            @Override // m3.m
            public final Object attachCompleter(k kVar) {
                return SurfaceRequest.lambda$new$0(atomicReference, str, kVar);
            }
        });
        final k kVar = (k) atomicReference.get();
        kVar.getClass();
        this.mRequestCancellationCompleter = kVar;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        a aVarA2 = p.a(new m() { // from class: androidx.camera.core.SurfaceRequest$$d
            @Override // m3.m
            public final Object attachCompleter(k kVar2) {
                return SurfaceRequest.lambda$new$1(atomicReference2, str, kVar2);
            }
        });
        this.mSessionStatusFuture = aVarA2;
        Futures.addCallback(aVarA2, new FutureCallback<Void>() { // from class: androidx.camera.core.SurfaceRequest.1
            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onFailure(Throwable th6) {
                if (th6 instanceof RequestCancelledException) {
                    h.e(aVarA.cancel(false), null);
                } else {
                    h.e(kVar.a(null), null);
                }
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onSuccess(Void r26) {
                h.e(kVar.a(null), null);
            }
        }, CameraXExecutors.directExecutor());
        final k kVar2 = (k) atomicReference2.get();
        kVar2.getClass();
        final AtomicReference atomicReference3 = new AtomicReference(null);
        a aVarA3 = p.a(new m() { // from class: androidx.camera.core.SurfaceRequest$$e
            @Override // m3.m
            public final Object attachCompleter(k kVar3) {
                return SurfaceRequest.lambda$new$2(atomicReference3, str, kVar3);
            }
        });
        this.mSurfaceFuture = aVarA3;
        k kVar3 = (k) atomicReference3.get();
        kVar3.getClass();
        this.mSurfaceCompleter = kVar3;
        DeferrableSurface deferrableSurface = new DeferrableSurface(size, 34) { // from class: androidx.camera.core.SurfaceRequest.2
            @Override // androidx.camera.core.impl.DeferrableSurface
            public a provideSurface() {
                return SurfaceRequest.this.mSurfaceFuture;
            }
        };
        this.mInternalDeferrableSurface = deferrableSurface;
        final a terminationFuture = deferrableSurface.getTerminationFuture();
        Futures.addCallback(aVarA3, new FutureCallback<Surface>() { // from class: androidx.camera.core.SurfaceRequest.3
            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onFailure(Throwable th6) {
                if (!(th6 instanceof CancellationException)) {
                    kVar2.a(null);
                    return;
                }
                h.e(kVar2.b(new RequestCancelledException(str + " cancelled.", th6)), null);
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onSuccess(Surface surface) {
                Futures.propagate(terminationFuture, kVar2);
            }
        }, CameraXExecutors.directExecutor());
        terminationFuture.addListener(new Runnable() { // from class: androidx.camera.core.SurfaceRequest$$f
            @Override // java.lang.Runnable
            public final void run() {
                this.f5976d.lambda$new$3();
            }
        }, CameraXExecutors.directExecutor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$new$0(AtomicReference atomicReference, String str, k kVar) {
        atomicReference.set(kVar);
        return str + "-cancellation";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$new$1(AtomicReference atomicReference, String str, k kVar) {
        atomicReference.set(kVar);
        return str + "-status";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$new$2(AtomicReference atomicReference, String str, k kVar) {
        atomicReference.set(kVar);
        return str + "-Surface";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3() {
        this.mSurfaceFuture.cancel(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$provideSurface$4(f4.a aVar, Surface surface) {
        aVar.accept(Result.of(3, surface));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$provideSurface$5(f4.a aVar, Surface surface) {
        aVar.accept(Result.of(4, surface));
    }

    public void addRequestCancellationListener(Executor executor, Runnable runnable) {
        t tVar = this.mRequestCancellationCompleter.f302101c;
        if (tVar != null) {
            tVar.addListener(runnable, executor);
        }
    }

    public void clearTransformationInfoListener() {
        synchronized (this.mLock) {
            this.mTransformationInfoListener = null;
            this.mTransformationInfoExecutor = null;
        }
    }

    public CameraInternal getCamera() {
        return this.mCamera;
    }

    public DeferrableSurface getDeferrableSurface() {
        return this.mInternalDeferrableSurface;
    }

    public Size getResolution() {
        return this.mResolution;
    }

    public boolean isRGBA8888Required() {
        return this.mRGBA8888Required;
    }

    public void provideSurface(final Surface surface, Executor executor, final f4.a aVar) throws ExecutionException, InterruptedException {
        if (this.mSurfaceCompleter.a(surface) || this.mSurfaceFuture.isCancelled()) {
            Futures.addCallback(this.mSessionStatusFuture, new FutureCallback<Void>() { // from class: androidx.camera.core.SurfaceRequest.4
                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public void onFailure(Throwable th6) {
                    h.e(th6 instanceof RequestCancelledException, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th6);
                    aVar.accept(Result.of(1, surface));
                }

                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public void onSuccess(Void r36) {
                    aVar.accept(Result.of(0, surface));
                }
            }, executor);
            return;
        }
        h.e(this.mSurfaceFuture.isDone(), null);
        try {
            this.mSurfaceFuture.get();
            executor.execute(new Runnable() { // from class: androidx.camera.core.SurfaceRequest$$a
                @Override // java.lang.Runnable
                public final void run() {
                    SurfaceRequest.lambda$provideSurface$4(aVar, surface);
                }
            });
        } catch (InterruptedException | ExecutionException unused) {
            executor.execute(new Runnable() { // from class: androidx.camera.core.SurfaceRequest$$b
                @Override // java.lang.Runnable
                public final void run() {
                    SurfaceRequest.lambda$provideSurface$5(aVar, surface);
                }
            });
        }
    }

    public void setTransformationInfoListener(Executor executor, final TransformationInfoListener transformationInfoListener) {
        final TransformationInfo transformationInfo;
        synchronized (this.mLock) {
            this.mTransformationInfoListener = transformationInfoListener;
            this.mTransformationInfoExecutor = executor;
            transformationInfo = this.mTransformationInfo;
        }
        if (transformationInfo != null) {
            executor.execute(new Runnable() { // from class: androidx.camera.core.SurfaceRequest$$g
                @Override // java.lang.Runnable
                public final void run() {
                    transformationInfoListener.onTransformationInfoUpdate(transformationInfo);
                }
            });
        }
    }

    public void updateTransformationInfo(final TransformationInfo transformationInfo) {
        final TransformationInfoListener transformationInfoListener;
        Executor executor;
        synchronized (this.mLock) {
            this.mTransformationInfo = transformationInfo;
            transformationInfoListener = this.mTransformationInfoListener;
            executor = this.mTransformationInfoExecutor;
        }
        if (transformationInfoListener == null || executor == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: androidx.camera.core.SurfaceRequest$$h
            @Override // java.lang.Runnable
            public final void run() {
                transformationInfoListener.onTransformationInfoUpdate(transformationInfo);
            }
        });
    }

    public boolean willNotProvideSurface() {
        return this.mSurfaceCompleter.b(new DeferrableSurface.SurfaceUnavailableException("Surface request will not complete."));
    }
}
