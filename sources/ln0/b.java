package ln0;

import android.hardware.Camera;
import com.tencent.mm.sdk.platformtools.m2;
import vn.i;

/* loaded from: classes13.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final b f298814d = new b();

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        try {
            int[] iArr = c.f298815a;
            int iC = i.c();
            c.f298816b = iC;
            boolean z17 = false;
            int i16 = 0;
            while (true) {
                if (i16 >= iC) {
                    z16 = false;
                    break;
                }
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i16, cameraInfo);
                if (cameraInfo.facing == 1) {
                    z16 = true;
                    break;
                }
                i16++;
            }
            c.f298817c = z16;
            int[] iArr2 = c.f298815a;
            int i17 = c.f298816b;
            int i18 = 0;
            while (true) {
                if (i18 >= i17) {
                    break;
                }
                Camera.CameraInfo cameraInfo2 = new Camera.CameraInfo();
                Camera.getCameraInfo(i18, cameraInfo2);
                if (cameraInfo2.facing == 0) {
                    z17 = true;
                    break;
                }
                i18++;
            }
            c.f298818d = z17;
            StringBuilder sb6 = new StringBuilder();
            sb6.append("cameraNum : ");
            int[] iArr3 = c.f298815a;
            sb6.append(c.f298816b);
            sb6.append(" hasFrontCamera:");
            sb6.append(c.f298817c);
            sb6.append(" hasBackCamera:");
            sb6.append(c.f298818d);
            m2.j("MicroMsg.CameraHelper", sb6.toString(), null);
        } catch (Exception unused) {
            m2.j("MicroMsg.CameraHelper", "happen sth. error", null);
        }
    }
}
