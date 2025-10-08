package vn;

import android.hardware.Camera;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f384796d;

    public f(int i16) {
        this.f384796d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            int iD = tn.q.f365960a.d();
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            int i16 = 0;
            while (true) {
                if (i16 >= iD) {
                    i16 = 0;
                    break;
                }
                Camera.getCameraInfo(i16, cameraInfo);
                if (cameraInfo.facing == 0) {
                    break;
                } else {
                    i16++;
                }
            }
            m2.j("MicroMsg.CameraUtil", "getBackCameraId cacheBid = %d, noCacheBid = %d", Integer.valueOf(this.f384796d), Integer.valueOf(i16));
            tn.q qVar = tn.q.f365960a;
            m2.j("MicroMsg.PluginCamera", "updateBackCameraId " + i16, null);
            tn.q.f365967h = i16;
            r4.G().x("PluginCamera_BackCameraId", i16);
        } catch (Throwable th6) {
            m2.e("MicroMsg.CameraUtil", "getBackCameraId get cache failed : " + th6.getMessage(), null);
        }
    }
}
