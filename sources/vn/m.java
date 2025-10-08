package vn;

import android.hardware.Camera;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f384847d;

    public m(n nVar, int i16) {
        this.f384847d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f384847d;
        try {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(i16, cameraInfo);
            tn.q.f365960a.g(i16, cameraInfo);
        } catch (Throwable th6) {
            m2.e("CameraUtilImplConfig", "CameraUtilImplConfig update CameraInfo Cache failed : " + th6.getMessage(), null);
        }
    }
}
