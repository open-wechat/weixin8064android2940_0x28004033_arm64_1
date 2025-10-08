package i61;

import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class i implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267216d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f267217e;

    public i(s sVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        this.f267217e = sVar;
        this.f267216d = c0Var;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2 o2Var = o2.INSTANCE;
        Boolean boolValueOf = Boolean.valueOf(o2Var.T);
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "hy: is1V1:%b, isIsVoIPTalking:%b", boolValueOf, Boolean.valueOf(o2Var.S));
        if (bVar == r11.b.DESTROYED && this.f267217e.f267273v.equals(str)) {
            m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "hy: appbrand change to destroy", null);
            ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
            o2Var.j(new h(this), vw.g.ReasonWeappEnterBackground);
            if (this.f267216d.I0() != null && this.f267216d.I0().M != null) {
                this.f267216d.I0().M.c(this.f267217e.f267270s);
            }
            m1.a(str);
            return;
        }
        if (bVar == r11.b.BACKGROUND && this.f267217e.f267273v.equals(str)) {
            ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
            boolean z16 = o2Var.N1;
            m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "hy: isInterrupted:%b", Boolean.valueOf(z16));
            s sVar = this.f267217e;
            if (sVar.f267276y && !z16) {
                m1.c(sVar.f267273v);
            }
            this.f267217e.f267276y = false;
        }
    }
}
