package i61;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class v0 implements zh1.g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f267283a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267284b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x0 f267285c;

    public v0(x0 x0Var, boolean z16, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        this.f267285c = x0Var;
        this.f267283a = z16;
        this.f267284b = c0Var;
    }

    @Override // zh1.g0
    public void a(List list) {
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        boolean z16 = o2.INSTANCE.S;
        if (z16) {
            m2.j("MicroMsg.OpenVoice.JsApiWaitVoIPChat", "hasVoIPChat:%b, now is voip talking", Boolean.valueOf(z16));
            return;
        }
        if (list == null || list.size() == 0) {
            m2.j("MicroMsg.OpenVoice.JsApiWaitVoIPChat", "ballInfoList is empty, hasVoIPChat false!", null);
            if (!this.f267283a) {
                ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).da(false);
                return;
            }
            m2.j("MicroMsg.OpenVoice.JsApiWaitVoIPChat", "show the float ball window", null);
            ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).da(true);
            x0 x0Var = this.f267285c;
            com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f267284b;
            if (x0Var.f267289h == null) {
                x0Var.f267289h = new w0(x0Var, c0Var);
            }
            if (c0Var.I0() != null && c0Var.I0().M != null) {
                c0Var.I0().M.a(x0Var.f267289h);
            }
            if (this.f267285c.f267291m) {
                return;
            }
            this.f267285c.f267291m = true;
            this.f267284b.o(this.f267285c.f267290i);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int i16 = ((BallInfo) it.next()).f87634d;
            if (i16 == 17 || i16 == 19) {
                m2.j("MicroMsg.OpenVoice.JsApiWaitVoIPChat", "has appbrand doing voip", null);
                z16 = true;
                break;
            }
        }
        m2.j("MicroMsg.OpenVoice.JsApiWaitVoIPChat", "hasVoIPChat:%b", Boolean.valueOf(z16));
        if (z16) {
            m2.j("MicroMsg.OpenVoice.JsApiWaitVoIPChat", "hide the float ball window", null);
            if (this.f267283a || !((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).aa()) {
                return;
            }
            m2.j("MicroMsg.OpenVoice.JsApiWaitVoIPChat", "close wait voip chat", null);
            m1.a(this.f267285c.f267288g);
            ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).da(false);
        }
    }
}
