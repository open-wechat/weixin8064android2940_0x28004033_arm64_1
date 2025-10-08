package ud4;

import com.tencent.mm.autogen.mmdata.rpt.WeVisionBaseDataStruct;
import com.tencent.mm.plugin.xlabeffect.XEffectConfig;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import lc0.u;
import nd4.b0;
import nt0.w1;
import wm4.k4;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public sd4.d f372495a;

    /* renamed from: b, reason: collision with root package name */
    public final int f372496b = b0.h();

    public final boolean a(int i16, lm0.c outputTexture, boolean z16) {
        boolean zC;
        o.g(outputTexture, "outputTexture");
        if (this.f372495a == null) {
            sd4.d dVar = new sd4.d();
            this.f372495a = dVar;
            int i17 = this.f372496b;
            if (!z16) {
                boolean z17 = i17 == 2;
                try {
                    m2.j("MicroMsg.VoipFilterProcessTex", "initialVirtualBg %s, %d, beauytParams:%s, runWithGPU:%b", dVar, Long.valueOf(Thread.currentThread().getId()), 1, Boolean.valueOf(dVar.f354951g));
                    if (dVar.f354949e != null) {
                        m2.s("MicroMsg.VoipFilterProcessTex", "initial xLabEffect: again", null);
                        k4 k4Var = dVar.f354949e;
                        o.d(k4Var);
                        k4Var.o();
                    }
                    dVar.f354949e = z17 ? new k4(1, false, true, true, dVar.f354951g, true, u.f297414i, null, false, 386, null) : new k4(1, false, true, true, dVar.f354951g, true, u.f297410e, null, false, 386, null);
                } catch (Exception e16) {
                    m2.n("MicroMsg.VoipFilterProcessTex", e16, "initial error", new Object[0]);
                }
                if (!r5.s()) {
                    m2.e("MicroMsg.VoipFilterProcessTex", "init x3dHandle failed and stop render", null);
                    dVar.a();
                    zC = false;
                } else {
                    k4 k4Var2 = dVar.f354949e;
                    o.d(k4Var2);
                    k4Var2.I(false);
                    k4 k4Var3 = dVar.f354949e;
                    o.d(k4Var3);
                    k4Var3.F.f60017d = 4;
                    dVar.f354945a = i16;
                    dVar.f354946b = outputTexture;
                    dVar.f354950f = false;
                    zC = true;
                }
            } else if (i17 == 2) {
                boolean z18 = w1.h().I == 2;
                try {
                    Object[] objArr = new Object[3];
                    objArr[0] = dVar;
                    objArr[1] = Long.valueOf(Thread.currentThread().getId());
                    objArr[2] = Integer.valueOf(z18 ? 2 : 1);
                    m2.j("MicroMsg.VoipFilterProcessTex", "initial %s, %d, beauytParams:%s", objArr);
                    if (dVar.f354949e != null) {
                        m2.s("MicroMsg.VoipFilterProcessTex", "initial xLabEffect: again", null);
                        k4 k4Var4 = dVar.f354949e;
                        o.d(k4Var4);
                        k4Var4.o();
                    }
                    dVar.f354949e = new k4(1, false, true, true, dVar.f354951g, true, u.f297414i, null, false, 386, null);
                } catch (Exception e17) {
                    m2.n("MicroMsg.VoipFilterProcessTex", e17, "initial error", new Object[0]);
                }
                if (!r7.s()) {
                    m2.e("MicroMsg.VoipFilterProcessTex", "init x3dHandle failed and stop render", null);
                    dVar.a();
                    zC = false;
                } else {
                    k4 k4Var5 = dVar.f354949e;
                    if (k4Var5 != null) {
                        k4Var5.I(false);
                    }
                    k4 k4Var6 = dVar.f354949e;
                    WeVisionBaseDataStruct weVisionBaseDataStruct = k4Var6 != null ? k4Var6.F : null;
                    if (weVisionBaseDataStruct != null) {
                        weVisionBaseDataStruct.f60017d = 4;
                    }
                    XEffectConfig xEffectConfig = dVar.f354952h;
                    if (k4Var6 != null) {
                        k4Var6.G(xEffectConfig);
                    }
                    m2.j("MicroMsg.VoipFilterProcessTex", "set beauty config ".concat(xEffectConfig.a()), null);
                    k4 k4Var7 = dVar.f354949e;
                    if (k4Var7 != null) {
                        k4Var7.r();
                    }
                    dVar.f354945a = i16;
                    dVar.f354946b = outputTexture;
                    dVar.f354950f = true;
                    zC = true;
                }
            } else {
                zC = dVar.c(i16, outputTexture, true);
            }
            if (!zC) {
                sd4.d dVar2 = this.f372495a;
                if (dVar2 != null) {
                    dVar2.a();
                }
                this.f372495a = null;
                return false;
            }
        }
        return true;
    }
}
