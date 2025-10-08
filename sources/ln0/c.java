package ln0;

import android.hardware.Camera;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import eo.h;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.o;
import rd5.t0;
import vn.g1;
import vn.v1;

/* loaded from: classes13.dex */
public abstract class c {

    /* renamed from: a */
    public static final int[] f298815a;

    /* renamed from: b */
    public static int f298816b;

    /* renamed from: c */
    public static boolean f298817c;

    /* renamed from: d */
    public static boolean f298818d;

    static {
        int[] iArr;
        if (v1.f384941i.f384818t != 1) {
            String str = z.f182616a;
            iArr = new int[]{2, 1, 3, 8, 10, 12};
        } else {
            iArr = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};
        }
        f298815a = iArr;
        f298816b = 2;
        f298817c = true;
        f298818d = true;
        ((t0) t0.f344539d).g(b.f298814d);
    }

    public static final boolean a() {
        int i16 = f298816b;
        if (i16 <= 1) {
            return false;
        }
        boolean z16 = false;
        boolean z17 = false;
        for (int i17 = 0; i17 < i16; i17++) {
            try {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i17, cameraInfo);
                int i18 = cameraInfo.facing;
                if (i18 == 1) {
                    z16 = true;
                }
                if (i18 == 0) {
                    z17 = true;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.CameraHelper", e16, " error", new Object[0]);
                return true;
            }
        }
        return z16 && z17;
    }

    public static final boolean b() throws CameraAccessException {
        boolean z16;
        int i16;
        g1 g1Var = v1.f384941i;
        if (g1Var == null || (i16 = g1Var.f384816r) == -1) {
            z16 = false;
        } else {
            z16 = true;
            if (i16 != 3) {
                return i16 == 1;
            }
        }
        if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_camera_api_val, 2) != 2 || !z16 || h.a(21)) {
            return false;
        }
        if (eo.e0.f222295g == null) {
            eo.e0.f222295g = eo.e0.f222289a.contains("hmd global") ? Boolean.TRUE : Boolean.FALSE;
        }
        if (eo.e0.f222295g.booleanValue()) {
            return false;
        }
        if (eo.e0.f222296h == null) {
            eo.e0.f222296h = eo.e0.f222289a.contains("smartisan") ? Boolean.TRUE : Boolean.FALSE;
        }
        if (eo.e0.f222296h.booleanValue()) {
            return false;
        }
        Object systemService = a3.f181960a.getSystemService("camera");
        o.e(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        CameraManager cameraManager = (CameraManager) systemService;
        try {
            cameraManager.getCameraCharacteristics(cameraManager.getCameraIdList()[0]);
            Object obj = cameraManager.getCameraCharacteristics("0").get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            o.d(obj);
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue == 0 || iIntValue == 2) {
                return false;
            }
            return z16;
        } catch (AssertionError unused) {
            m2.e("MicroMsg.CameraHelper", "some device has some problem in LegecyCamera ", null);
            return false;
        } catch (Exception unused2) {
            m2.e("MicroMsg.CameraHelper", "a camera access exception happend", null);
            return false;
        }
    }

    public static final boolean c() {
        int i16;
        g1 g1Var = v1.f384941i;
        return (g1Var == null || (i16 = g1Var.f384820v) == -1) ? ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_camera2_test_image_switch, false) : i16 == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean d(java.lang.Integer r5) {
        /*
            v55.c1 r0 = v55.c1.f378898a
            v55.y r1 = v55.y.RepairerConfig_Global_UseCamera2_Int
            r2 = 0
            int r0 = r0.i(r1, r2)
            r1 = 1
            if (r0 != r1) goto Ld
            return r1
        Ld:
            if (r5 == 0) goto L4d
            int r5 = r5.intValue()
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.d0 r3 = iw1.d0.clicfg_camera_use_camera2_scene
            oy1.e r0 = (oy1.e) r0
            java.lang.String r4 = ""
            java.lang.String r0 = r0.Fa(r3, r4, r1)
            boolean r3 = kotlin.jvm.internal.o.b(r0, r4)
            if (r3 == 0) goto L32
            int[] r0 = ln0.c.f298815a
            boolean r1 = ph5.z.D(r0, r5)
            goto L47
        L32:
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r3 != 0) goto L46
            kotlin.jvm.internal.o.d(r0)
            java.lang.String r5 = java.lang.String.valueOf(r5)
            boolean r5 = wk5.n0.y(r0, r5, r2)
            if (r5 == 0) goto L46
            goto L47
        L46:
            r1 = r2
        L47:
            if (r1 == 0) goto L4d
            boolean r2 = b()
        L4d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ln0.c.d(java.lang.Integer):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean e(int r5) {
        /*
            vn.g1 r0 = vn.v1.f384941i
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L15
            int r3 = r0.f384817s
            r4 = -1
            if (r3 == r4) goto L15
            int r0 = r0.f384816r
            r3 = 3
            if (r0 != r3) goto L11
            goto L13
        L11:
            if (r0 != r1) goto L15
        L13:
            r0 = r1
            goto L16
        L15:
            r0 = r2
        L16:
            if (r0 == 0) goto L5a
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.d0 r3 = iw1.d0.clicfg_camera2_recordstream_support_scene
            oy1.e r0 = (oy1.e) r0
            java.lang.String r4 = ""
            java.lang.String r0 = r0.Fa(r3, r4, r1)
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r3 != 0) goto L58
            kotlin.jvm.internal.o.d(r0)
            java.lang.String r3 = java.lang.String.valueOf(r5)
            boolean r0 = wk5.n0.y(r0, r3, r2)
            if (r0 == 0) goto L58
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "the scene = "
            r0.<init>(r2)
            r0.append(r5)
            java.lang.String r5 = " is support record stream "
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r0 = 0
            java.lang.String r2 = "MicroMsg.CameraHelper"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r0)
            goto L59
        L58:
            r1 = r2
        L59:
            r2 = r1
        L5a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ln0.c.e(int):boolean");
    }
}
