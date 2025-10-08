package a95;

import com.tencent.mm.plugin.xlabeffect.XEffectConfig;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import wm4.k4;

/* loaded from: classes13.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f1881d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar) {
        super(0);
        this.f1881d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        b95.i0 i0Var = new b95.i0(true);
        boolean zA = nd4.b0.f310384a.a();
        boolean z16 = nd4.b0.h() == 2;
        m2.j("MicroMsg.WevisionRenderLogic", "init() called with: enableFaceBeauty = " + zA + ", newBeauty = " + z16, null);
        if (zA) {
            i0Var.f13603i = new k4(1, false, i0Var.f13597c, true, i0Var.f13598d, true, lc0.u.f297410e, null, false, 386, null);
            i0Var.c();
            if (z16) {
                XEffectConfig xEffectConfig = i0Var.f13606l;
                m2.j("MicroMsg.WevisionRenderLogic", "initNewFaceBeauty: ".concat(xEffectConfig.a()), null);
                k4 k4Var = i0Var.f13603i;
                if (k4Var != null) {
                    k4Var.G(xEffectConfig);
                }
                k4 k4Var2 = i0Var.f13603i;
                if (k4Var2 != null) {
                    k4Var2.r();
                }
            } else {
                m2.j("MicroMsg.WevisionRenderLogic", "initFaceBeauty: ", null);
                int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.wevis_android_voip_lut_color_weight, 0);
                int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.wevis_android_voip_skin_smooth_weight, -1);
                int iSa3 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.wevis_android_voip_skin_bright_weight, -1);
                int iSa4 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.wevis_android_voip_eye_bigger_weight, -1);
                int iSa5 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.wevis_android_voip_eye_bright_weight, -1);
                int iSa6 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.wevis_android_voip_face_thin_weight, -1);
                m2.j("MicroMsg.WevisionRenderLogic", "Face beauty config: lutWeight: %d, skinSmooth: %d, skinBright: %d, eyeMorph: %d, eyeBright: %d, faceMorph: %d", Integer.valueOf(iSa), Integer.valueOf(iSa2), Integer.valueOf(iSa3), Integer.valueOf(iSa4), Integer.valueOf(iSa5), Integer.valueOf(iSa6));
                k4 k4Var3 = i0Var.f13603i;
                if (k4Var3 != null) {
                    k4Var3.B(iSa2, iSa4, iSa6, iSa3, iSa5);
                }
                Boolean bool = Boolean.TRUE;
                Boolean bool2 = Boolean.FALSE;
                m2.j("MicroMsg.WevisionRenderLogic", "initial, needSkin:%s, needShape:%s, needFilter:%s", bool, bool2, bool2);
                k4 k4Var4 = i0Var.f13603i;
                if (k4Var4 != null) {
                    k4Var4.L(true);
                }
                k4 k4Var5 = i0Var.f13603i;
                if (k4Var5 != null) {
                    k4Var5.r();
                }
            }
        }
        m2.j("MicroMsg.WevisionRenderLogic", "init: success", null);
        r rVar = this.f1881d;
        i0Var.d(rVar.f1925d);
        rVar.f1926e = new WeakReference(i0Var);
        return i0Var;
    }
}
