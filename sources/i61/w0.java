package i61;

import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class w0 implements r11.f {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267286d;

    /* renamed from: e */
    public final /* synthetic */ x0 f267287e;

    public w0(x0 x0Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        this.f267287e = x0Var;
        this.f267286d = c0Var;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        Integer numValueOf = Integer.valueOf(bVar.ordinal());
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2 o2Var = o2.INSTANCE;
        m2.j("MicroMsg.OpenVoice.JsApiWaitVoIPChat", "onRunningStateChanged state:%d, isIsVoIPTalking:%b", numValueOf, Boolean.valueOf(o2Var.S));
        if (bVar == r11.b.DESTROYED && this.f267287e.f267288g.equals(str)) {
            m2.j("MicroMsg.OpenVoice.JsApiWaitVoIPChat", "appbrand change to destroy", null);
            if (this.f267286d.I0() != null && this.f267286d.I0().M != null) {
                this.f267286d.I0().M.c(this.f267287e.f267289h);
            }
            m1.a(str);
            ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).da(false);
            if (!this.f267287e.f267291m || this.f267286d.I0() == null) {
                return;
            }
            this.f267286d.I0().F(this.f267287e.f267290i);
            this.f267287e.f267291m = false;
            return;
        }
        if (bVar == r11.b.BACKGROUND && this.f267287e.f267288g.equals(str)) {
            ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
            boolean z16 = o2Var.N1;
            boolean zAa = ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).aa();
            m2.j("MicroMsg.OpenVoice.JsApiWaitVoIPChat", "isInterrupted:%b, isWait:%b", Boolean.valueOf(z16), Boolean.valueOf(zAa));
            if (!zAa || z16) {
                return;
            }
            m1.c(this.f267287e.f267288g);
        }
    }
}
