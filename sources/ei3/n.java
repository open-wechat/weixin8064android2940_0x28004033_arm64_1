package ei3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import iw1.c0;
import iw1.d0;
import iw1.e0;
import rd5.t0;
import v55.c1;
import v55.y;
import vn.g1;
import vn.v1;
import xv.w;

/* loaded from: classes6.dex */
public final class n {

    /* renamed from: a */
    public static final n f221646a = new n();

    /* renamed from: b */
    public static String f221647b = "";

    static {
        ((t0) t0.f344539d).g(m.f221645d);
    }

    public final boolean a(boolean z16, int i16) {
        if (!((wv.a) ((w) n0.c(w.class))).Ca()) {
            m2.j("MicroMsg.HevcEncodeChecker", "captureEnableHevc: hevc not support", null);
            return false;
        }
        y yVar = y.RepairerConfig_Media_CaptureHevc_Int;
        g1 g1Var = v1.f384941i;
        boolean zB = b(z16, yVar, g1Var.D, g1Var.E, d0.clicfg_capture_enable_hevc_hard, d0.clicfg_capture_enable_hevc_hard_gpu_rating_limit, d0.clicfg_capture_enable_hevc_soft, d0.clicfg_capture_enable_hevc_soft_gpu_rating_limit, i16);
        m2.j("MicroMsg.HevcEncodeChecker", "captureEnableHevc result:" + zB + ", isSoft:" + z16, null);
        return zB;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(boolean r24, v55.y r25, int r26, int r27, iw1.d0 r28, iw1.d0 r29, iw1.d0 r30, iw1.d0 r31, int r32) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ei3.n.b(boolean, v55.y, int, int, iw1.d0, iw1.d0, iw1.d0, iw1.d0, int):boolean");
    }

    public final boolean c(boolean z16) {
        boolean z17;
        boolean z18 = false;
        if (!((wv.a) ((w) n0.c(w.class))).Ca() || !z.f182626k) {
            m2.j("MicroMsg.HevcEncodeChecker", "remuxEnableHevc: hevc not support", null);
            return false;
        }
        int i16 = c1.f378898a.i(y.RepairerConfig_Media_RemuxHevc_Int, 0);
        int iF = um0.n.f374270d.f();
        if (z16) {
            boolean z19 = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_sns_live_photo_remux_hevc_config, 0) == 2;
            if (z19) {
                int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_remux_enable_hevc_soft_gpu_rating_limit, -1);
                m2.j("MicroMsg.HevcEncodeChecker", "checkHevcEnableImpl software encode gpu rating limit:" + iSa + ", gpuRating:" + iF, null);
                if (iSa > 0 && iF >= iSa) {
                    z18 = true;
                }
                z19 = z18;
            }
            m2.j("MicroMsg.HevcEncodeChecker", "checkHevcEnableImpl software encode enable:" + z19 + ", gpuRating:" + iF, null);
            z17 = i16 != 1 ? z19 : true;
            m2.j("MicroMsg.HevcEncodeChecker", "checkHevcEnableImpl software encode enable:" + z17 + ", repairerConfig:" + i16, null);
        } else {
            boolean z26 = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_sns_live_photo_remux_hevc_config, 0) == 1;
            if (z26) {
                int iSa2 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_remux_enable_hevc_hard_gpu_rating_limit, -1);
                m2.j("MicroMsg.HevcEncodeChecker", "checkHevcEnableImpl hardware encode gpu rating limit:" + iSa2 + ", gpuRating:" + iF, null);
                if (iSa2 > 0 && iF >= iSa2) {
                    z18 = true;
                }
                z26 = z18;
            }
            z17 = i16 != 2 ? z26 : true;
            m2.j("MicroMsg.HevcEncodeChecker", "checkHevcEnableImpl hardware encode enable:" + z17 + ", repairerConfig:" + i16, null);
        }
        return z17;
    }

    public final boolean d(boolean z16, int i16) {
        if (!((wv.a) ((w) n0.c(w.class))).Ca()) {
            m2.j("MicroMsg.HevcEncodeChecker", "remuxEnableHevc: hevc not support", null);
            return false;
        }
        y yVar = y.RepairerConfig_Media_RemuxHevc_Int;
        g1 g1Var = v1.f384941i;
        boolean zB = b(z16, yVar, g1Var.F, g1Var.G, d0.clicfg_remux_enable_hevc_hard, d0.clicfg_remux_enable_hevc_hard_gpu_rating_limit, d0.clicfg_remux_enable_hevc_soft, d0.clicfg_remux_enable_hevc_soft_gpu_rating_limit, i16);
        m2.j("MicroMsg.HevcEncodeChecker", "remuxEnableHevc result:" + zB + ", isSoft:" + z16, null);
        return zB;
    }
}
