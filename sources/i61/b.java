package i61;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class b implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f267189a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f267190b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267191c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f267192d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f267193e;

    public b(c cVar, long j16, String str, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f267193e = cVar;
        this.f267189a = j16;
        this.f267190b = str;
        this.f267191c = c0Var;
        this.f267192d = i16;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String str, Object obj) {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f267189a;
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceExitVoIPChat", "hy: exit conference result %d, %d, %s, %s, using %d ms", Integer.valueOf(i16), Integer.valueOf(i17), str, (String) obj, Long.valueOf(jElapsedRealtime));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Integer numValueOf = Integer.valueOf(i17);
        Long lValueOf = Long.valueOf(jElapsedRealtime);
        String str2 = this.f267190b;
        g0Var.c(16093, str2, numValueOf, lValueOf);
        c cVar = this.f267193e;
        int i18 = this.f267192d;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f267191c;
        if (i16 == 0 && i17 == 0) {
            g0Var.B(935L, 2L, 1L);
            c0Var.a(i18, cVar.o("ok"));
        } else {
            g0Var.B(935L, 3L, 1L);
            c0Var.a(i18, cVar.o("fail: " + str));
        }
        if (((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).aa()) {
            m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceExitVoIPChat", "close wait voip chat", null);
            m1.a(str2);
            ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).da(false);
        }
    }
}
