package b95;

import android.opengl.GLES20;
import android.util.Size;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.WeVisionBaseDataStruct;
import com.tencent.mm.plugin.xlabeffect.XEffectConfig;
import com.tencent.mm.sdk.platformtools.m2;
import wm4.k4;

/* loaded from: classes13.dex */
public final class i0 extends i95.i {

    /* renamed from: c */
    public final boolean f13597c;

    /* renamed from: f */
    public boolean f13600f;

    /* renamed from: g */
    public boolean f13601g;

    /* renamed from: h */
    public boolean f13602h;

    /* renamed from: i */
    public k4 f13603i;

    /* renamed from: j */
    public lm0.c f13604j;

    /* renamed from: k */
    public boolean f13605k;

    /* renamed from: d */
    public final boolean f13598d = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_virtual_background_use_gpu, false);

    /* renamed from: e */
    public final i95.i f13599e = new i95.i();

    /* renamed from: l */
    public final XEffectConfig f13606l = nd4.b0.k();

    public i0(boolean z16) {
        this.f13597c = z16;
    }

    @Override // i95.i
    public void a() {
        m2.j("MicroMsg.WevisionRenderLogic", "release() called " + this.f13600f, null);
        this.f13605k = false;
        lm0.c cVar = this.f13604j;
        if (cVar != null) {
            cVar.close();
        }
        this.f13599e.a();
        if (this.f13600f) {
            this.f13600f = false;
            k4 k4Var = this.f13603i;
            if (k4Var != null) {
                k4Var.o();
            }
        }
    }

    @Override // i95.i
    public Object b(i95.f params) {
        int i16;
        kotlin.jvm.internal.o.g(params, "params");
        if (this.f13603i == null && this.f13601g) {
            this.f13603i = new k4(1, false, this.f13597c, true, this.f13598d, true, lc0.u.f297410e, null, false, 386, null);
            c();
        }
        boolean z16 = this.f13605k;
        i95.i iVar = this.f13599e;
        if (!z16) {
            iVar.b(params);
            return null;
        }
        boolean z17 = this.f13602h;
        boolean z18 = this.f13601g;
        if (z17 != z18) {
            this.f13602h = z18;
            if (z18) {
                k4 k4Var = this.f13603i;
                if (k4Var != null) {
                    k4Var.J(z18, 1.0f, lc0.w.f297423e);
                }
            } else {
                k4 k4Var2 = this.f13603i;
                if (k4Var2 != null) {
                    k4Var2.J(z18, 1.0f, lc0.w.f297422d);
                }
            }
        }
        if (this.f13604j == null) {
            this.f13604j = lm0.b.b(true, 23L);
        }
        lm0.c cVar = this.f13604j;
        i95.e renderInfo = params.f268591c;
        if (cVar != null) {
            lm0.c.b(cVar, renderInfo.f268584a, renderInfo.f268585b, 0, null, 0, 0, 60, null);
        }
        k4 k4Var3 = this.f13603i;
        if (k4Var3 != null) {
            k4Var3.K(renderInfo.f268584a, renderInfo.f268585b);
        }
        k4 k4Var4 = this.f13603i;
        if (k4Var4 != null) {
            k4Var4.q(params.f268590b, false, renderInfo.f268586c, renderInfo.f268587d);
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glBindTexture(3553, 0);
        k4 k4Var5 = this.f13603i;
        if (k4Var5 != null) {
            int i17 = params.f268590b;
            lm0.c cVar2 = this.f13604j;
            int i18 = cVar2 != null ? cVar2.f298746e : -1;
            int i19 = renderInfo.f268586c;
            k4Var5.w(i17, i18, 0L, 360 - i19, i19, true, false, renderInfo.f268587d, k4Var5.f393823h, k4Var5.f393822g);
            i16 = 36160;
        } else {
            i16 = 36160;
        }
        GLES20.glBindFramebuffer(i16, 0);
        GLES20.glBindTexture(3553, 0);
        lm0.c cVar3 = this.f13604j;
        if (cVar3 == null) {
            return null;
        }
        int i26 = cVar3.f298746e;
        kotlin.jvm.internal.o.g(renderInfo, "renderInfo");
        Size drawSize = params.f268592d;
        kotlin.jvm.internal.o.g(drawSize, "drawSize");
        iVar.b(new i95.f(false, i26, renderInfo, drawSize));
        return null;
    }

    public final void c() {
        k4 k4Var = this.f13603i;
        if (!(k4Var != null && k4Var.s())) {
            this.f13605k = false;
            m2.s("MicroMsg.WevisionRenderLogic", "init: wevision init fail, skip render", null);
            return;
        }
        k4 k4Var2 = this.f13603i;
        if (k4Var2 != null) {
            k4Var2.I(false);
        }
        k4 k4Var3 = this.f13603i;
        WeVisionBaseDataStruct weVisionBaseDataStruct = k4Var3 != null ? k4Var3.F : null;
        if (weVisionBaseDataStruct != null) {
            weVisionBaseDataStruct.f60017d = 4;
        }
        this.f13600f = true;
        this.f13605k = true;
    }

    public final void d(boolean z16) {
        m2.j("MicroMsg.WevisionRenderLogic", "switchVirtualBackground() called with: enable = " + z16 + ", nowVbEnable = " + this.f13601g + ", nowAppliedVBEnable = " + this.f13602h, null);
        this.f13601g = z16;
    }
}
