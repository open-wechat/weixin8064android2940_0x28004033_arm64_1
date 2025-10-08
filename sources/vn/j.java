package vn;

import android.hardware.Camera;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f384839d;

    public j(k kVar, int i16) {
        this.f384839d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f384839d;
        try {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(i16, cameraInfo);
            tn.q.f365960a.g(i16, cameraInfo);
        } catch (Throwable th6) {
            m2.e("MicroMsg.CameraUtil.CameraUtilImpl22", "CameraUtilImpl22 update cache failed : " + th6.getMessage(), null);
        }
    }
}
