package com.tencent.mm.booter;

import android.os.SystemClock;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes11.dex */
public class d extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public long f60406b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f60407c = new Runnable() { // from class: com.tencent.mm.booter.d$$a
        @Override // java.lang.Runnable
        public final void run() {
            d dVar = this.f60410d;
            dVar.getClass();
            dVar.c(AppExplicitBackgroundOwner.INSTANCE.isBackground());
        }
    };

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q3 f60408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CoreService f60409e;

    public d(CoreService coreService, q3 q3Var) {
        this.f60409e = coreService;
        this.f60408d = q3Var;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "bg", null);
        nl.k kVar = nl.k.W;
        kVar.getClass();
        long jL = nl.k.l(kVar, null, 1, null);
        if (jL > 0) {
            this.f60408d.postDelayed(this.f60407c, jL * 60000);
        }
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "fg", null);
        this.f60408d.removeCallbacks(this.f60407c);
        c(false);
    }

    public final void c(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "LightPush ".concat(z16 ? "on" : "off"), null);
        boolean z17 = com.tencent.mm.sdk.platformtools.a3.f181967h;
        co4.q qVar = (co4.q) bv4.n0.c(co4.q.class);
        String str = z9.f182649a;
        boolean zSa = ((ti1.q0) qVar).sa(str);
        if (!z17 && zSa) {
            co4.q qVar2 = (co4.q) bv4.n0.c(co4.q.class);
            long jCurrentTimeMillis = System.currentTimeMillis();
            e eVar = new e(this, z16);
            ((ti1.q0) qVar2).getClass();
            com.tencent.mm.ipcinvoker.d0.d(str, new IPCLong(jCurrentTimeMillis), ti1.f0.class, new ti1.j0(eVar));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "on Success: standby=" + z17 + ", alive=" + zSa, null);
        d(z16);
    }

    public final void d(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "LightPush, switchingImp ".concat(z16 ? "on" : "off"), null);
        this.f60409e.f60331g = z16;
        r4 r4VarG = r4.G();
        StringBuilder sb6 = new StringBuilder("notify_power_light_push_");
        sb6.append(z16 ? "on" : "off");
        sb6.append("_ms");
        r4VarG.putLong(sb6.toString(), System.currentTimeMillis());
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (z16) {
            this.f60406b = jUptimeMillis;
            return;
        }
        long j16 = this.f60406b;
        if (j16 > 0 && j16 < jUptimeMillis) {
            long j17 = jUptimeMillis - j16;
            boolean z17 = nl.w.f312609a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyPowerInspector", "noteLightPushTime: " + j17, null);
            nl.w.f312628t.accept(Long.valueOf(j17));
        }
        this.f60406b = 0L;
    }
}
