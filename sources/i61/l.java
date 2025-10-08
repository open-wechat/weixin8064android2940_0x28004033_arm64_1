package i61;

import android.os.SystemClock;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class l implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ no1.b f267232a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267233b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f267234c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f267235d;

    public l(s sVar, no1.b bVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f267235d = sVar;
        this.f267232a = bVar;
        this.f267233b = c0Var;
        this.f267234c = i16;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String str, Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        long j16 = this.f267235d.f267274w;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "hy: join result result %d, %d, %s, %s, using %d ms", Integer.valueOf(i16), Integer.valueOf(i17), str, arrayList, Long.valueOf(jElapsedRealtime));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(16092, this.f267235d.f267273v, Integer.valueOf(i17), Long.valueOf(jElapsedRealtime));
        if (i16 != 0 || i17 != 0) {
            g0Var.B(935L, 1L, 1L);
            HashMap map = new HashMap();
            s sVar = this.f267235d;
            sVar.C(map, sVar.D(i16, i17));
            com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f267233b;
            int i18 = this.f267234c;
            s sVar2 = this.f267235d;
            Integer numValueOf = Integer.valueOf(i16);
            Integer numValueOf2 = Integer.valueOf(i17);
            ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
            o2 o2Var = o2.INSTANCE;
            String str2 = String.format("fail: %d, %d, %s, %d", numValueOf, numValueOf2, str, Long.valueOf(o2Var.X));
            sVar2.getClass();
            if (str2 == null) {
                str2 = "fail:internal error";
            }
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 4);
            c0Var.a(i18, sVar2.t(str2, map));
            this.f267235d.f267276y = false;
            ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
            o2Var.n();
            return;
        }
        this.f267235d.f267274w = SystemClock.elapsedRealtime();
        j1.b().d(!this.f267232a.f312977k.f312964a);
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2 o2Var2 = o2.INSTANCE;
        o2Var2.r(this.f267232a.f312977k.f312964a, null);
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2Var2.q(this.f267232a.f312977k.f312965b, null);
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2Var2.p(this.f267232a.f312977k.f312966c, null);
        g0Var.B(935L, 0L, 1L);
        Map mapH = this.f267235d.H(arrayList);
        s sVar3 = this.f267235d;
        sVar3.C(mapH, sVar3.D(i16, i17));
        com.tencent.mm.plugin.appbrand.service.c0 c0Var2 = this.f267233b;
        int i19 = this.f267234c;
        s sVar4 = this.f267235d;
        sVar4.getClass();
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        ((HashMap) mapH).put("errno", 0);
        c0Var2.a(i19, sVar4.t("ok", mapH));
        s sVar5 = this.f267235d;
        sVar5.f267276y = true;
        if (sVar5.f267272u) {
            return;
        }
        this.f267235d.f267272u = true;
        this.f267233b.o(this.f267235d.f267271t);
    }
}
