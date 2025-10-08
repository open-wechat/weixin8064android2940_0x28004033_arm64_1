package i61;

import android.os.SystemClock;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class g0 implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {

    /* renamed from: a */
    public final /* synthetic */ no1.b f267206a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267207b;

    /* renamed from: c */
    public final /* synthetic */ int f267208c;

    /* renamed from: d */
    public final /* synthetic */ n0 f267209d;

    public g0(n0 n0Var, no1.b bVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f267209d = n0Var;
        this.f267206a = bVar;
        this.f267207b = c0Var;
        this.f267208c = i16;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String str, Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        long j16 = this.f267209d.f267274w;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        m2.j("MicroMsg.OpenVoice.JsApiJoin1v1VoIPChat", "hy: join result result %d, %d, %s, %s, using %d ms", Integer.valueOf(i16), Integer.valueOf(i17), str, arrayList, Long.valueOf(jElapsedRealtime));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(16092, this.f267209d.f267273v, Integer.valueOf(i17), Long.valueOf(jElapsedRealtime));
        if (i16 != 0 || i17 != 0) {
            g0Var.B(935L, 1L, 1L);
            HashMap map = new HashMap();
            n0 n0Var = this.f267209d;
            n0Var.C(map, n0Var.D(i16, i17));
            com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f267207b;
            int i18 = this.f267208c;
            n0 n0Var2 = this.f267209d;
            Integer numValueOf = Integer.valueOf(i16);
            Integer numValueOf2 = Integer.valueOf(i17);
            ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
            c0Var.a(i18, n0Var2.r(String.format("fail: %d, %d, %s, %d", numValueOf, numValueOf2, str, Long.valueOf(o2.INSTANCE.X)), map));
            this.f267209d.f267276y = false;
            return;
        }
        this.f267209d.f267274w = SystemClock.elapsedRealtime();
        j1.b().d(!this.f267206a.f312977k.f312964a);
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2 o2Var = o2.INSTANCE;
        o2Var.q(this.f267206a.f312977k.f312965b, null);
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2Var.r(this.f267206a.f312977k.f312964a, null);
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2Var.p(this.f267206a.f312977k.f312966c, null);
        g0Var.B(935L, 0L, 1L);
        Map mapH = this.f267209d.H(arrayList);
        n0 n0Var3 = this.f267209d;
        n0Var3.C(mapH, n0Var3.D(i16, i17));
        this.f267207b.a(this.f267208c, this.f267209d.r("ok", mapH));
        if (!this.f267209d.f267272u) {
            this.f267209d.f267272u = true;
            this.f267207b.o(this.f267209d.f267271t);
        }
        this.f267209d.f267276y = true;
    }
}
