package pd4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.hardware.Camera;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import rd5.t0;
import tn.q;
import tq4.lf;
import vn.v1;

/* loaded from: classes13.dex */
public abstract class e {

    /* renamed from: a */
    public static qd4.c f326674a = null;

    /* renamed from: b */
    public static int f326675b = -1;

    /* renamed from: c */
    public static int f326676c = -1;

    /* renamed from: d */
    public static int f326677d = 0;

    /* renamed from: e */
    public static int f326678e = 0;

    /* renamed from: f */
    public static int f326679f = 0;

    /* renamed from: g */
    public static boolean f326680g = true;

    /* renamed from: h */
    public static boolean f326681h;

    /* renamed from: i */
    public static int f326682i;

    public static boolean a() {
        if (!f326681h) {
            try {
            } catch (Exception e16) {
                m2.e("MicroMsg.CameraUtil", "find getNumberOfCameras failed: " + e16.getMessage(), null);
            }
            boolean z16 = Class.forName("android.hardware.Camera").getDeclaredMethod("getNumberOfCameras", null) != null;
            f326680g = z16;
            f326682i = q.f365960a.d();
            f326681h = true;
        }
        return f326680g;
    }

    public static void b(Context context) {
        if (f326674a != null) {
            return;
        }
        f326674a = new qd4.c("*", 15, 1, false, true, 0, 0, null, null);
        if (a() && !v1.f384934b.f384769b) {
            c();
        } else if (a() && v1.f384934b.f384769b) {
            c();
            d(context);
        } else {
            d(context);
        }
        vn.e eVar = v1.f384934b;
        if (eVar.f384775h) {
            f326679f = eVar.f384774g;
        }
        m2.j("MicroMsg.CameraUtil", "gCameraNum:" + f326674a.f335694b + "\ngIsHasFrontCamera:" + f326674a.f335695c + "\ngIsHasBackCamera:" + f326674a.f335696d + "\ngFrontCameraId:" + f326675b + "\ngBackCameraId:" + f326676c + "\ngBackOrientation:" + f326674a.f335698f + "\ngFrontOrientation:" + f326674a.f335697e + "\ngBestFps:" + f326674a.f335693a + "\ngFacePreviewSize:" + f326674a.f335699g + "\ngNonFacePreviewSize:" + f326674a.f335700h + "\ngFaceCameraIsRotate180:" + f326677d + "\ngMainCameraIsRotate180:" + f326678e + "\ngCameraFormat:" + f326679f + "\ngFaceNotRotate:SDK:" + Build.VERSION.SDK_INT + "\n", null);
    }

    public static void c() {
        boolean z16;
        int i16;
        int i17;
        f326674a.f335694b = f326682i;
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        if (r4.G().i("clicfg_voip_camera_info_use_cache_new", true) || lf.f366630k) {
            z16 = true;
        } else {
            String str = z.f182616a;
            z16 = false;
        }
        m2.j("MicroMsg.CameraUtil", "mCameraNumber = %d, useCache = %b", Integer.valueOf(f326682i), Boolean.valueOf(z16));
        final int i18 = 0;
        while (true) {
            try {
                if (i18 >= f326674a.f335694b) {
                    break;
                }
                if (z16) {
                    cameraInfo = q.f365960a.c(i18);
                    i16 = cameraInfo.facing;
                    i17 = cameraInfo.orientation;
                    ((t0) t0.f344539d).h(new Runnable() { // from class: pd4.e$$a
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i19 = i18;
                            try {
                                Camera.CameraInfo cameraInfo2 = new Camera.CameraInfo();
                                Camera.getCameraInfo(i19, cameraInfo2);
                                q.f365960a.g(i19, cameraInfo2);
                            } catch (Exception unused) {
                                m2.e("MicroMsg.CameraUtil", "error in get camera info", null);
                            }
                        }
                    }, "initDeviceFromAPI-checkCache");
                } else {
                    Camera.getCameraInfo(i18, cameraInfo);
                    i16 = cameraInfo.facing;
                    i17 = cameraInfo.orientation;
                }
                if (i16 != 1) {
                    if (i16 != 0) {
                        continue;
                    } else {
                        if (f326676c != -1) {
                            m2.j("MicroMsg.CameraUtil", "device has other camera id %s in back", Integer.valueOf(i18));
                            break;
                        }
                        f326676c = i18;
                        qd4.c cVar = f326674a;
                        cVar.f335698f = i17;
                        cVar.f335696d = true;
                    }
                    i18++;
                } else {
                    if (f326675b != -1) {
                        m2.j("MicroMsg.CameraUtil", "device has other camera id %s in front", Integer.valueOf(i18));
                        break;
                    }
                    f326675b = i18;
                    qd4.c cVar2 = f326674a;
                    cVar2.f335697e = i17;
                    cVar2.f335695c = true;
                    i18++;
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.CameraUtil", "get camera info error: %s", e16.getMessage());
            }
        }
        String property = System.getProperty("ro.media.enc.camera.platform", null);
        boolean zEqualsIgnoreCase = property == null ? false : property.equalsIgnoreCase("Mediatek");
        qd4.c cVar3 = f326674a;
        int i19 = cVar3.f335697e;
        if (i19 == 270 || (zEqualsIgnoreCase && i19 == 0)) {
            f326677d = 1;
        } else {
            f326677d = 0;
        }
        int i26 = cVar3.f335698f;
        if (i26 == 270 || (zEqualsIgnoreCase && i26 == 0)) {
            f326678e = 1;
        } else {
            f326678e = 0;
        }
    }

    public static void d(Context context) {
        int i16;
        int i17;
        int i18;
        int i19;
        m2.j("MicroMsg.CameraUtil", "initDeviceFromServerConf", null);
        vn.e eVar = v1.f384934b;
        if (eVar.f384769b) {
            m2.j("MicroMsg.CameraUtil", "initDeviceFromServerConf setCameraNum %d", Integer.valueOf(eVar.f384768a));
            f326674a.f335694b = eVar.f384768a;
        }
        boolean z16 = eVar.f384779l;
        if (z16) {
            if (eVar.f384778k.f384755a != 0) {
                f326674a.f335696d = true;
            } else {
                f326674a.f335696d = false;
            }
        }
        boolean z17 = eVar.f384777j;
        if (z17) {
            if (eVar.f384776i.f384755a != 0) {
                f326674a.f335695c = true;
            } else {
                f326674a.f335695c = false;
            }
        }
        if (z17 && (i19 = eVar.f384776i.f384757c) >= 0) {
            f326674a.f335697e = i19;
            f326677d = i19;
        }
        if (z16 && (i18 = eVar.f384778k.f384757c) >= 0) {
            f326674a.f335698f = i18;
            f326678e = i18;
        }
        if (z17) {
            qd4.c cVar = f326674a;
            if (cVar.f335699g == null) {
                cVar.f335699g = new Point(0, 0);
            }
            qd4.c cVar2 = f326674a;
            vn.d dVar = eVar.f384776i;
            cVar2.f335699g = new Point(dVar.f384760f, dVar.f384761g);
        }
        if (eVar.f384779l) {
            qd4.c cVar3 = f326674a;
            if (cVar3.f335700h == null) {
                cVar3.f335700h = new Point(0, 0);
            }
            qd4.c cVar4 = f326674a;
            vn.d dVar2 = eVar.f384778k;
            cVar4.f335700h = new Point(dVar2.f384760f, dVar2.f384761g);
        }
        if (eVar.f384779l && (i17 = eVar.f384778k.f384756b) != 0) {
            f326674a.f335693a = i17;
        }
        if (eVar.f384777j && (i16 = eVar.f384776i.f384756b) != 0) {
            f326674a.f335693a = i16;
        }
        PackageManager packageManager = context.getPackageManager();
        if (eVar.f384769b || packageManager.hasSystemFeature("android.hardware.camera")) {
            return;
        }
        qd4.c cVar5 = f326674a;
        cVar5.f335694b = 0;
        cVar5.f335695c = false;
        cVar5.f335696d = false;
    }
}
