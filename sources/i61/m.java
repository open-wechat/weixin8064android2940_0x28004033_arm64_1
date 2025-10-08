package i61;

import android.os.SystemClock;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class m implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267238a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ no1.b f267239b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f267240c;

    public m(s sVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var, no1.b bVar) {
        this.f267240c = sVar;
        this.f267238a = c0Var;
        this.f267239b = bVar;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String str, Object obj) {
        vw.g gVar = (vw.g) obj;
        long j16 = this.f267240c.f267274w;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "hy: on call interrupted! %d, %d, %s, %s, in room for %d ms", Integer.valueOf(i16), Integer.valueOf(i17), str, gVar, Long.valueOf(jElapsedRealtime));
        this.f267240c.f267276y = false;
        if (this.f267238a.I0() != null && this.f267238a.I0().M != null) {
            this.f267238a.I0().M.c(this.f267240c.f267270s);
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(16094, this.f267240c.f267273v, Integer.valueOf(gVar.f387017d), Long.valueOf(jElapsedRealtime), Integer.valueOf(this.f267240c.f267275x));
        m1.a(this.f267239b.f312968b);
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2.INSTANCE.n();
        j1.b().c();
        if (gVar == vw.g.ReasonManual) {
            m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "hy: manually exit, ignore", null);
            return;
        }
        if (gVar == vw.g.ReasonDevice) {
            g0Var.B(935L, 4L, 1L);
        }
        if (gVar == vw.g.ReasonSessionUpdateFailed) {
            g0Var.B(935L, 5L, 1L);
        }
        if (gVar == vw.g.ReasonUnknown) {
            g0Var.B(935L, 6L, 1L);
        }
        if (gVar == vw.g.ReasonInterrupted) {
            g0Var.B(935L, 7L, 1L);
        }
        c1 c1Var = this.f267240c.f267263i;
        c1Var.u(this.f267238a);
        c1Var.x(gVar);
    }
}
