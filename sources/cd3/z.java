package cd3;

import android.hardware.camera2.CameraManager;

/* loaded from: classes11.dex */
public class z extends CameraManager.AvailabilityCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f23137a;

    public z(a0 a0Var) {
        this.f23137a = a0Var;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public void onCameraAvailable(String str) {
        this.f23137a.f23040d.d(str, true);
        a0.f23038f.postDelayed(new x(this), 2000L);
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public void onCameraUnavailable(String str) {
        this.f23137a.f23040d.d(str, false);
        a0.f23038f.postDelayed(new y(this), 2000L);
    }
}
