package o85;

import android.opengl.GLES20;
import android.util.Size;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.WeVisionBaseDataStruct;
import com.tencent.mm.plugin.xlabeffect.XEffectConfig;
import com.tencent.mm.sdk.platformtools.m2;
import f85.f;
import f85.g;
import f85.j;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.o;
import lc0.u;
import lc0.w;
import lm0.c;
import nd4.b0;
import oy1.e;
import wm4.k4;

/* loaded from: classes13.dex */
public final class b extends j {

    /* renamed from: c, reason: collision with root package name */
    public final boolean f317339c;

    /* renamed from: f, reason: collision with root package name */
    public boolean f317342f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f317343g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f317344h;

    /* renamed from: i, reason: collision with root package name */
    public k4 f317345i;

    /* renamed from: j, reason: collision with root package name */
    public c f317346j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f317347k;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f317340d = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_voip_virtual_background_use_gpu, false);

    /* renamed from: e, reason: collision with root package name */
    public final j f317341e = new j();

    /* renamed from: l, reason: collision with root package name */
    public final XEffectConfig f317348l = b0.k();

    public b(boolean z16) {
        this.f317339c = z16;
    }

    @Override // f85.j
    public void a() {
        m2.j("MicroMsg.WevisionRenderLogic", "release() called " + this.f317342f, null);
        this.f317347k = false;
        c cVar = this.f317346j;
        if (cVar != null) {
            cVar.close();
        }
        this.f317341e.a();
        if (this.f317342f) {
            this.f317342f = false;
            k4 k4Var = this.f317345i;
            if (k4Var != null) {
                k4Var.o();
            }
        }
    }

    @Override // f85.j
    public Object b(g params) {
        int i16;
        o.g(params, "params");
        if (this.f317345i == null && this.f317343g) {
            this.f317345i = new k4(1, false, this.f317339c, true, this.f317340d, true, u.f297410e, null, false, 386, null);
            d();
        }
        boolean z16 = this.f317347k;
        j jVar = this.f317341e;
        if (!z16) {
            jVar.b(params);
            return null;
        }
        boolean z17 = this.f317344h;
        boolean z18 = this.f317343g;
        if (z17 != z18) {
            this.f317344h = z18;
            if (z18) {
                k4 k4Var = this.f317345i;
                if (k4Var != null) {
                    k4Var.J(z18, 1.0f, w.f297423e);
                }
            } else {
                k4 k4Var2 = this.f317345i;
                if (k4Var2 != null) {
                    k4Var2.J(z18, 1.0f, w.f297422d);
                }
            }
        }
        if (this.f317346j == null) {
            this.f317346j = lm0.b.b(true, 23L);
        }
        c cVar = this.f317346j;
        f renderInfo = params.f227383c;
        if (cVar != null) {
            c.b(cVar, renderInfo.f227376a, renderInfo.f227377b, 0, null, 0, 0, 60, null);
        }
        k4 k4Var3 = this.f317345i;
        if (k4Var3 != null) {
            k4Var3.K(renderInfo.f227376a, renderInfo.f227377b);
        }
        k4 k4Var4 = this.f317345i;
        if (k4Var4 != null) {
            k4Var4.q(params.f227382b, false, renderInfo.f227378c, renderInfo.f227379d);
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glBindTexture(3553, 0);
        k4 k4Var5 = this.f317345i;
        if (k4Var5 != null) {
            int i17 = params.f227382b;
            c cVar2 = this.f317346j;
            int i18 = cVar2 != null ? cVar2.f298746e : -1;
            int i19 = renderInfo.f227378c;
            k4Var5.w(i17, i18, 0L, 360 - i19, i19, true, false, renderInfo.f227379d, k4Var5.f393823h, k4Var5.f393822g);
            i16 = 36160;
        } else {
            i16 = 36160;
        }
        GLES20.glBindFramebuffer(i16, 0);
        GLES20.glBindTexture(3553, 0);
        c cVar3 = this.f317346j;
        if (cVar3 == null) {
            return null;
        }
        int i26 = cVar3.f298746e;
        o.g(renderInfo, "renderInfo");
        Size drawSize = params.f227384d;
        o.g(drawSize, "drawSize");
        jVar.b(new g(false, i26, renderInfo, drawSize));
        return null;
    }

    public final void c(boolean z16, boolean z17) {
        m2.j("MicroMsg.WevisionRenderLogic", "init() called with: enableFaceBeauty = " + z16 + ", newBeauty = " + z17, null);
        if (z16) {
            this.f317345i = new k4(1, false, this.f317339c, true, this.f317340d, true, u.f297410e, null, false, 386, null);
            d();
            if (z17) {
                XEffectConfig xEffectConfig = this.f317348l;
                m2.j("MicroMsg.WevisionRenderLogic", "initNewFaceBeauty: ".concat(xEffectConfig.a()), null);
                k4 k4Var = this.f317345i;
                if (k4Var != null) {
                    k4Var.G(xEffectConfig);
                }
                k4 k4Var2 = this.f317345i;
                if (k4Var2 != null) {
                    k4Var2.r();
                }
            } else {
                m2.j("MicroMsg.WevisionRenderLogic", "initFaceBeauty: ", null);
                int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.wevis_android_voip_lut_color_weight, 0);
                int iSa2 = ((e) ((e0) n0.c(e0.class))).sa(d0.wevis_android_voip_skin_smooth_weight, -1);
                int iSa3 = ((e) ((e0) n0.c(e0.class))).sa(d0.wevis_android_voip_skin_bright_weight, -1);
                int iSa4 = ((e) ((e0) n0.c(e0.class))).sa(d0.wevis_android_voip_eye_bigger_weight, -1);
                int iSa5 = ((e) ((e0) n0.c(e0.class))).sa(d0.wevis_android_voip_eye_bright_weight, -1);
                int iSa6 = ((e) ((e0) n0.c(e0.class))).sa(d0.wevis_android_voip_face_thin_weight, -1);
                m2.j("MicroMsg.WevisionRenderLogic", "Face beauty config: lutWeight: %d, skinSmooth: %d, skinBright: %d, eyeMorph: %d, eyeBright: %d, faceMorph: %d", Integer.valueOf(iSa), Integer.valueOf(iSa2), Integer.valueOf(iSa3), Integer.valueOf(iSa4), Integer.valueOf(iSa5), Integer.valueOf(iSa6));
                k4 k4Var3 = this.f317345i;
                if (k4Var3 != null) {
                    k4Var3.B(iSa2, iSa4, iSa6, iSa3, iSa5);
                }
                Boolean bool = Boolean.TRUE;
                Boolean bool2 = Boolean.FALSE;
                m2.j("MicroMsg.WevisionRenderLogic", "initial, needSkin:%s, needShape:%s, needFilter:%s", bool, bool2, bool2);
                k4 k4Var4 = this.f317345i;
                if (k4Var4 != null) {
                    k4Var4.L(true);
                }
                k4 k4Var5 = this.f317345i;
                if (k4Var5 != null) {
                    k4Var5.r();
                }
            }
        }
        m2.j("MicroMsg.WevisionRenderLogic", "init: success", null);
    }

    public final void d() {
        k4 k4Var = this.f317345i;
        if (!(k4Var != null && k4Var.s())) {
            this.f317347k = false;
            m2.s("MicroMsg.WevisionRenderLogic", "init: wevision init fail, skip render", null);
            return;
        }
        k4 k4Var2 = this.f317345i;
        if (k4Var2 != null) {
            k4Var2.I(false);
        }
        k4 k4Var3 = this.f317345i;
        WeVisionBaseDataStruct weVisionBaseDataStruct = k4Var3 != null ? k4Var3.F : null;
        if (weVisionBaseDataStruct != null) {
            weVisionBaseDataStruct.f60017d = 4;
        }
        this.f317342f = true;
        this.f317347k = true;
    }

    public final void e(boolean z16) {
        m2.j("MicroMsg.WevisionRenderLogic", "switchVirtualBackground() called with: enable = " + z16 + ", nowVbEnable = " + this.f317343g + ", nowAppliedVBEnable = " + this.f317344h, null);
        this.f317343g = z16;
    }
}
