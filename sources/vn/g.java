package vn;

import android.hardware.Camera;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f384798d;

    public g(int i16) {
        this.f384798d = i16;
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
                if (cameraInfo.facing == 1) {
                    break;
                } else {
                    i16++;
                }
            }
            m2.j("MicroMsg.CameraUtil", "getFrontCameraId cacheFid = %d, noCacheFid = %d", Integer.valueOf(this.f384798d), Integer.valueOf(i16));
            tn.q qVar = tn.q.f365960a;
            m2.j("MicroMsg.PluginCamera", "updateFrontCameraId " + i16, null);
            tn.q.f365968i = i16;
            r4.G().x("PluginCamera_FrontCameraId", i16);
        } catch (Throwable th6) {
            m2.e("MicroMsg.CameraUtil", "getFrontCameraId get cache failed : " + th6.getMessage(), null);
        }
    }
}
