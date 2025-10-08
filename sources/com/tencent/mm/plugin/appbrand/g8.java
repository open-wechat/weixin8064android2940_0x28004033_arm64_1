package com.tencent.mm.plugin.appbrand;

import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g8 extends e3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k6 f73756b;

    public g8(k6 k6Var, y6 y6Var) {
        this.f73756b = k6Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public String b() {
        return "MainPrepareProcess";
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public void c() throws JSONException {
        List list;
        if (this.f73756b.q0()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntimeWC", "main prepare process ignore, return", null);
            return;
        }
        j21.f.b(this.f73756b);
        k6 rt5 = this.f73756b;
        j21.j jVar = j21.j.f276192a;
        kotlin.jvm.internal.o.g(rt5, "rt");
        j21.j jVar2 = j21.j.f276192a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(365, 28);
        com.tencent.mm.sdk.platformtools.m2.g();
        this.f73756b.G2();
        k6.X1(this.f73756b);
        this.f73756b.v2();
        if (this.f73756b.L1()) {
            com.tencent.mm.plugin.appbrand.game.preload.i iVarI2 = this.f73756b.i2();
            if (iVarI2 != null && (list = this.f73756b.a0().f72875n2) != null) {
                ArrayList arrayList = (ArrayList) list;
                if (!arrayList.isEmpty()) {
                    iVarI2.f73775g.addAll(list);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        ia1.x0 x0Var = iVarI2.f73770b;
                        StringBuilder sb6 = new StringBuilder();
                        AtomicInteger atomicInteger = ia1.i.f268752b;
                        ia1.h.f268749a.getClass();
                        sb6.append(ia1.i.f268752b.incrementAndGet());
                        sb6.append("");
                        String string = sb6.toString();
                        x0Var.getClass();
                        JSONObject jSONObject = new JSONObject();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPreloadNetworkDownload", "doDownloadFileNoCheck taskId:%s url:%s", string, str);
                        try {
                            jSONObject.put("url", str);
                        } catch (JSONException unused) {
                        }
                        x0Var.b(jSONObject, CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL, new HashMap(), null, 50, new ia1.u0(x0Var, str), string, "test");
                    }
                }
            }
            if (h21.s0.a(this.f73756b.f70470m) || com.tencent.mm.sdk.platformtools.v9.f182560b || this.f73756b.N1()) {
                com.tencent.mm.plugin.appbrand.performance.m.d();
            }
        } else if (h21.s0.a(this.f73756b.f70470m)) {
            com.tencent.mm.plugin.appbrand.performance.m.d();
        }
        QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(this.f73756b.f70470m, true);
        if (qualitySessionRuntimeB != null) {
            com.tencent.mm.plugin.appbrand.report.quality.u1.f83278a.g(this.f73756b.f70470m, qualitySessionRuntimeB.f83042d);
            k6 k6Var = this.f73756b;
            com.tencent.mm.plugin.appbrand.report.quality.s.e(k6Var, false, com.tencent.mm.plugin.appbrand.utils.t.b(k6Var.a0().X1));
        }
        md.g gVarA = md.g.a(this.f73756b.f70470m);
        String str2 = this.f73756b.f70470m;
        boolean zL1 = this.f73756b.L1();
        gVarA.f303886d = str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MBNiReporter", "hy: appId:%s,isGame:%s", str2, Boolean.valueOf(zL1));
        if (zL1) {
            x0.a(str2, gVarA.f303893k);
        }
        new ArrayList();
        he3.a.a("onCreate", this.f73756b.f70470m, this.f73756b.a0().V);
        k6 rt6 = this.f73756b;
        kotlin.jvm.internal.o.g(rt6, "rt");
        new AppBrandRuntimeSuspendingWatchDog$watch$1(rt6, com.tencent.mm.app.b0.f50648d).alive();
        com.tencent.mm.plugin.appbrand.launching.d2.a(this.f73756b, new e8(this));
        this.f73756b.x2();
        Map map = com.tencent.mm.plugin.appbrand.media.record.h.f80873a;
        MMToClientEvent.A(this.f73756b.f70470m);
        k6 k6Var2 = this.f73756b;
        String str3 = k6Var2.f70470m;
        com.tencent.mm.plugin.appbrand.jsapi.h5_interact.a aVar = new com.tencent.mm.plugin.appbrand.jsapi.h5_interact.a();
        MMToClientEvent.x(str3, aVar);
        k6Var2.M.a(new com.tencent.mm.plugin.appbrand.jsapi.h5_interact.b(aVar));
        com.tencent.mm.plugin.appbrand.backgroundfetch.r0.x(this.f73756b);
        com.tencent.mm.plugin.appbrand.jsapi.fakenative.z.g(this.f73756b);
        k6 k6Var3 = this.f73756b;
        com.tencent.mm.plugin.appbrand.ipc.i0 i0Var = com.tencent.mm.plugin.appbrand.backgroundrunning.t.f72575a;
        if (k6Var3 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "startRuntimeStateMonitor", null);
            HashSet hashSet = (HashSet) com.tencent.mm.plugin.appbrand.backgroundrunning.t.f72578d;
            if (hashSet.add(k6Var3.f70470m)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "startListeningOperationReceivedIfNeed", null);
                if (com.tencent.mm.plugin.appbrand.backgroundrunning.t.f72576b == null) {
                    com.tencent.mm.plugin.appbrand.backgroundrunning.t.f72576b = new com.tencent.mm.plugin.appbrand.backgroundrunning.p();
                    if (bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.v0.class) != null) {
                        com.tencent.mm.plugin.appbrand.backgroundrunning.v0 v0Var = (com.tencent.mm.plugin.appbrand.backgroundrunning.v0) bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.v0.class);
                        com.tencent.mm.plugin.appbrand.backgroundrunning.t0 t0Var = com.tencent.mm.plugin.appbrand.backgroundrunning.t.f72576b;
                        com.tencent.mm.plugin.appbrand.backgroundrunning.k kVar = (com.tencent.mm.plugin.appbrand.backgroundrunning.k) v0Var;
                        if (t0Var == null) {
                            kVar.getClass();
                        } else {
                            synchronized (kVar.f72560e) {
                                kVar.f72560e.add(t0Var);
                            }
                        }
                    }
                }
                String str4 = k6Var3.f70470m;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "startListeningOperationEvent, appId:%s", str4);
                if (com.tencent.mm.plugin.appbrand.backgroundrunning.t.f72575a == null) {
                    com.tencent.mm.plugin.appbrand.backgroundrunning.t.f72575a = new com.tencent.mm.plugin.appbrand.backgroundrunning.q();
                }
                MMToClientEvent.x(str4, com.tencent.mm.plugin.appbrand.backgroundrunning.t.f72575a);
                if (1 == hashSet.size()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "startRuntimeStateMonitor, first start, alive listener", null);
                    com.tencent.mm.plugin.appbrand.backgroundrunning.t.f72577c.alive();
                }
                k6Var3.M.a(new com.tencent.mm.plugin.appbrand.backgroundrunning.o());
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "startRuntimeStateMonitor, already start, return", null);
            }
        }
        this.f73756b.f79155c2 = new com.tencent.mm.plugin.appbrand.report.model.l0();
        com.tencent.mm.plugin.appbrand.report.model.l0 l0Var = this.f73756b.f79155c2;
        l0Var.getClass();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        l0Var.f82953a = SystemClock.elapsedRealtime();
        k6 k6Var4 = this.f73756b;
        com.tencent.mm.plugin.appbrand.report.model.t0 t0Var2 = new com.tencent.mm.plugin.appbrand.report.model.t0();
        k6Var4.B2 = t0Var2;
        if (qualitySessionRuntimeB != null) {
            String instanceId = qualitySessionRuntimeB.f83042d;
            String appId = k6Var4.f70470m;
            long j16 = this.f73756b.a0().f28816z + 1000;
            kotlin.jvm.internal.o.g(instanceId, "instanceId");
            kotlin.jvm.internal.o.g(appId, "appId");
            t0Var2.f83018d = Long.valueOf(System.currentTimeMillis());
            t0Var2.f83017c = instanceId;
            t0Var2.f83016b = appId;
            t0Var2.f83015a = Long.valueOf(j16);
        }
        com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.k0.a(this.f73756b.f70470m, this.f73756b.X(), this.f73756b.H1());
        k6 k6Var5 = this.f73756b;
        k6Var5.f79158f2 = k6Var5.H1().f82713f == 1099;
        if (this.f73756b.w2()) {
            k6 k6Var6 = this.f73756b;
            ((LinkedList) k6Var6.f79159g2).add(new sb(k6Var6.a0()));
        }
        k6 k6Var7 = this.f73756b;
        ((LinkedList) k6Var7.f79159g2).add(new tc(k6Var7.a0(), this.f73756b));
        this.f73756b.M.a(new f8(this));
        k6 k6Var8 = this.f73756b;
        if (k6Var8.f70464e != null) {
            k6Var8.t2();
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntimeWC", "onCreate appId:%s, skip initFloatBallHelper(), maybe under preRender mode", k6Var8.f70470m);
        }
        k6 k6Var9 = this.f73756b;
        if (k6Var9.f70464e != null) {
            k6Var9.u2();
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntimeWC", "onCreate appId:%s, skip initMultiTaskHelper(), maybe under preRender mode", k6Var9.f70470m);
        }
        if (qualitySessionRuntimeB != null) {
            qualitySessionRuntimeB.f83048m = System.currentTimeMillis();
        }
        if (com.tencent.mm.plugin.appbrand.appcache.g0.b(this.f73756b.f70472o.f72851g)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandCheckDemoIPCTask", "invoke appId:%s", this.f73756b.f70470m);
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (!this.f73756b.w2()) {
            com.tencent.mm.plugin.appbrand.task.c.a(this.f73756b.f70470m);
        }
        com.tencent.mm.sdk.platformtools.r4.H("" + this.f73756b.f70470m + "_wxa_voip").putBoolean("isCameraStart", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "reset appId:%s isCameraStart false", this.f73756b.f70470m);
        k6 k6Var10 = this.f73756b;
        k6Var10.F2 = new com.tencent.mm.plugin.appbrand.report.quality.f1(k6Var10);
        k6 k6Var11 = this.f73756b;
        k6Var11.e1(new com.tencent.mm.plugin.appbrand.jsapi.msgchannel.e(k6Var11));
        k6 k6Var12 = this.f73756b;
        k6Var12.L2 = k6Var12.a0().L1;
        d();
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public boolean e() {
        return false;
    }
}
