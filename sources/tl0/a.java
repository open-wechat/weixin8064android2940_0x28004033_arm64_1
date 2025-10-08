package tl0;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.o;
import oy1.e;
import v55.c1;
import v55.y;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: b */
    public static boolean f365395b = true;

    /* renamed from: a */
    public static final a f365394a = new a();

    /* renamed from: c */
    public static final boolean f365396c = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_camerakit_report, false);

    public final int a() {
        int i16;
        boolean z16 = false;
        Object objD = c1.f378898a.d(y.RepairerConfig_Camerax_Picture_Int, 0);
        o.e(objD, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objD).intValue();
        if (iIntValue == 0) {
            i16 = 1;
            int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_camerakit_picture, 1);
            if (1 <= iSa && iSa < 3) {
                z16 = true;
            }
            if (z16) {
                i16 = iSa;
            }
        } else {
            i16 = iIntValue;
        }
        m2.j("MicroMsg.Camera.CameraKitConfig", "chooseCameraxPictureType local:" + iIntValue + " value:" + i16, null);
        return i16;
    }

    public final int b() {
        int i16 = 1;
        if (!ql0.a.f337915a.a()) {
            m2.j("MicroMsg.Camera.CameraKitConfig", "getCameraInstance value:CAMERA_INSTANCE_1", null);
            return 1;
        }
        boolean z16 = false;
        Object objD = c1.f378898a.d(y.RepairerConfig_Camera_Instance_Int, 0);
        o.e(objD, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objD).intValue();
        if (iIntValue == 0) {
            int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_camerakit_instance_new, 1);
            if (1 <= iSa && iSa < 4) {
                z16 = true;
            }
            if (z16) {
                i16 = iSa;
            }
        } else {
            i16 = iIntValue;
        }
        m2.j("MicroMsg.Camera.CameraKitConfig", "getCameraInstance value:" + i16 + " local:" + iIntValue, null);
        return i16;
    }

    public final boolean c() {
        boolean zNa = false;
        Object objD = c1.f378898a.d(y.RepairerConfig_Camera_Performance_Int, 0);
        o.e(objD, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objD).intValue();
        if (iIntValue == 0) {
            zNa = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_camerakit_performance, false);
        } else if (iIntValue != 1) {
            zNa = true;
        }
        m2.j("MicroMsg.Camera.CameraKitConfig", "performanceMode:" + zNa, null);
        return zNa;
    }

    public final boolean d(boolean z16) {
        if (z16) {
            return true;
        }
        int i16 = 0;
        Object objD = c1.f378898a.d(y.RepairerConfig_Camera1_Preview_Int, 0);
        o.e(objD, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objD).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_camerakit_preview, 0);
                z = iSa != 1 ? iSa != 2 ? f365395b : false : true;
                i16 = iSa;
            } else {
                z = false;
            }
        }
        m2.j("MicroMsg.Camera.CameraKitConfig", "choose texturePreview local:" + iIntValue + " choose:" + i16 + " texturePreview:" + f365395b + " value:" + z, null);
        return z;
    }
}
