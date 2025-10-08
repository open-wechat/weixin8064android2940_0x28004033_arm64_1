package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.camera2.internal.compat.workaround.FlashAvailabilityChecker;
import androidx.camera.core.CameraControl;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.lifecycle.g0;
import androidx.lifecycle.j0;
import java.util.concurrent.Executor;
import m3.k;
import m3.m;
import m3.p;
import ma.a;

/* loaded from: classes14.dex */
final class TorchControl {
    static final int DEFAULT_TORCH_STATE = 0;
    private static final String TAG = "TorchControl";
    private final Camera2CameraControlImpl mCamera2CameraControlImpl;
    k mEnableTorchCompleter;
    private final Executor mExecutor;
    private final boolean mHasFlashUnit;
    private boolean mIsActive;
    boolean mTargetTorchEnabled;
    private final j0 mTorchState = new j0(0);

    public TorchControl(Camera2CameraControlImpl camera2CameraControlImpl, CameraCharacteristicsCompat cameraCharacteristicsCompat, Executor executor) {
        this.mCamera2CameraControlImpl = camera2CameraControlImpl;
        this.mExecutor = executor;
        this.mHasFlashUnit = FlashAvailabilityChecker.isFlashAvailable(cameraCharacteristicsCompat);
        camera2CameraControlImpl.addCaptureResultListener(new Camera2CameraControlImpl.CaptureResultListener() { // from class: androidx.camera.camera2.internal.TorchControl$$c
            @Override // androidx.camera.camera2.internal.Camera2CameraControlImpl.CaptureResultListener
            public final boolean onCaptureResult(TotalCaptureResult totalCaptureResult) {
                return this.f5768a.lambda$new$0(totalCaptureResult);
            }
        });
    }

    public /* synthetic */ Object lambda$enableTorch$2(final boolean z16, final k kVar) {
        this.mExecutor.execute(new Runnable() { // from class: androidx.camera.camera2.internal.TorchControl$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f5763d.lambda$enableTorch$1(kVar, z16);
            }
        });
        return "enableTorch: " + z16;
    }

    public /* synthetic */ boolean lambda$new$0(TotalCaptureResult totalCaptureResult) {
        if (this.mEnableTorchCompleter != null) {
            Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
            if ((num != null && num.intValue() == 2) == this.mTargetTorchEnabled) {
                this.mEnableTorchCompleter.a(null);
                this.mEnableTorchCompleter = null;
            }
        }
        return false;
    }

    private <T> void setLiveDataValue(j0 j0Var, T t16) {
        if (Threads.isMainThread()) {
            j0Var.setValue(t16);
        } else {
            j0Var.postValue(t16);
        }
    }

    public a enableTorch(final boolean z16) {
        if (this.mHasFlashUnit) {
            setLiveDataValue(this.mTorchState, Integer.valueOf(z16 ? 1 : 0));
            return p.a(new m() { // from class: androidx.camera.camera2.internal.TorchControl$$b
                @Override // m3.m
                public final Object attachCompleter(k kVar) {
                    return this.f5766a.lambda$enableTorch$2(z16, kVar);
                }
            });
        }
        Logger.d(TAG, "Unable to enableTorch due to there is no flash unit.");
        return Futures.immediateFailedFuture(new IllegalStateException("No flash unit"));
    }

    /* renamed from: enableTorchInternal */
    public void lambda$enableTorch$1(k kVar, boolean z16) {
        if (!this.mHasFlashUnit) {
            if (kVar != null) {
                kVar.b(new IllegalStateException("No flash unit"));
            }
        } else {
            if (!this.mIsActive) {
                setLiveDataValue(this.mTorchState, 0);
                if (kVar != null) {
                    kVar.b(new CameraControl.OperationCanceledException("Camera is not active."));
                    return;
                }
                return;
            }
            this.mTargetTorchEnabled = z16;
            this.mCamera2CameraControlImpl.enableTorchInternal(z16);
            setLiveDataValue(this.mTorchState, Integer.valueOf(z16 ? 1 : 0));
            k kVar2 = this.mEnableTorchCompleter;
            if (kVar2 != null) {
                kVar2.b(new CameraControl.OperationCanceledException("There is a new enableTorch being set"));
            }
            this.mEnableTorchCompleter = kVar;
        }
    }

    public g0 getTorchState() {
        return this.mTorchState;
    }

    public void setActive(boolean z16) {
        if (this.mIsActive == z16) {
            return;
        }
        this.mIsActive = z16;
        if (z16) {
            return;
        }
        if (this.mTargetTorchEnabled) {
            this.mTargetTorchEnabled = false;
            this.mCamera2CameraControlImpl.enableTorchInternal(false);
            setLiveDataValue(this.mTorchState, 0);
        }
        k kVar = this.mEnableTorchCompleter;
        if (kVar != null) {
            kVar.b(new CameraControl.OperationCanceledException("Camera is not active."));
            this.mEnableTorchCompleter = null;
        }
    }
}
