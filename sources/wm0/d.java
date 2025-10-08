package wm0;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import ph5.c0;
import v55.c1;
import v55.y;

/* loaded from: classes10.dex */
public final class d {

    /* renamed from: a */
    public static final d f393530a = new d();

    /* renamed from: b */
    public static int f393531b;

    public final boolean a() {
        if (!c0.i(1, 2).contains(Integer.valueOf(f393531b))) {
            return false;
        }
        Object objD = c1.f378898a.d(y.RepairerConfig_Media_CaptureCropCameraTexture_Int, 0);
        m2.j("MicroMsg.CameraTextureRenderConfig", "isEnableCropCameraTexture, repairerConfig:" + objD + ", cpuCrop:" + c.f393529i, null);
        if (kotlin.jvm.internal.o.b(objD, 0)) {
            int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_capture_crop_camera_texture, 0);
            m2.j("MicroMsg.CameraTextureRenderConfig", "isEnableCropCameraTexture, exptConfig:" + iSa, null);
            if (iSa == 1 && !c.f393529i) {
                return true;
            }
        } else if (kotlin.jvm.internal.o.b(objD, 1) && !c.f393529i) {
            return true;
        }
        return false;
    }
}
