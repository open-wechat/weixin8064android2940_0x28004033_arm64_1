package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class c implements q9 {

    /* renamed from: c */
    public fk.q0 f72595c;

    /* renamed from: d */
    public String f72596d;

    /* renamed from: f */
    public t8 f72598f;

    /* renamed from: i */
    public sf f72601i;

    /* renamed from: a */
    public final List f72593a = new ArrayList();

    /* renamed from: b */
    public final byte[] f72594b = {0};

    /* renamed from: e */
    public oh5.l f72597e = new oh5.l(-1L, -1L);

    /* renamed from: g */
    public long f72599g = -1;

    /* renamed from: h */
    public long f72600h = -1;

    public final void a(AppBrandRuntime runtime) {
        n9 n9VarS0;
        kotlin.jvm.internal.o.g(runtime, "runtime");
        fk.q0 q0Var = this.f72595c;
        if (q0Var != null) {
            q0Var.c();
        }
        this.f72595c = null;
        ((ArrayList) this.f72593a).clear();
        this.f72597e = new oh5.l(-1L, -1L);
        this.f72596d = null;
        t8 t8VarG0 = runtime.g0();
        if (t8VarG0 == null || (n9VarS0 = t8VarG0.s0()) == null) {
            return;
        }
        synchronized (n9VarS0.f81076g) {
            n9VarS0.f81076g.remove(this);
        }
    }

    public boolean b() {
        StringBuilder sb6 = new StringBuilder("wokrerCreateInterruptor == null:  ");
        sb6.append(this.f72601i == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdWorkerHolder", sb6.toString(), null);
        sf sfVar = this.f72601i;
        if (sfVar == null) {
            return false;
        }
        n7 n7Var = (n7) sfVar;
        QualitySessionRuntime qualitySessionRuntimeA = com.tencent.mm.plugin.appbrand.report.quality.c.a(n7Var.f81068a.f81200a);
        if (qualitySessionRuntimeA == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "[createWXLibWorker]mAdWorkerHolder.WorkerCreateInterruptor.isInterrupt, qualitySession not open for appId:%s, return", n7Var.f81068a.f81200a.f70470m);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "[createWXLibWorker]mAdWorkerHolder.WorkerCreateInterruptor.isInterrupt, appId:%s serviceInitType:%s", n7Var.f81068a.f81200a.f70470m, qualitySessionRuntimeA.D);
            if (qualitySessionRuntimeA.D != com.tencent.mm.plugin.appbrand.report.quality.m0.PreloadOnProcessCreated) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "[createWXLibWorker]  not in preloading", null);
                k6 k6Var = n7Var.f81068a.f81200a;
                Map map = g11.j.f235055a;
                if (!(k6Var == null ? false : g11.j.a(k6Var.a0()))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "[createWXLibWorker]  not adcontact", null);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean c(fc fcVar) {
        synchronized (this.f72594b) {
            fk.q0 q0Var = this.f72595c;
            if (q0Var == null && this.f72596d == null) {
                return false;
            }
            b bVar = null;
            if (q0Var == null) {
                String str = this.f72596d;
                if (!(str == null || str.length() == 0)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdWorkerHolder", "[obtainWorkerAsync]  workerEngine had created, but fail for[" + this.f72596d + "], trigger listener", null);
                    fcVar.a(null, new oh5.l(-1L, -1L), this.f72596d);
                }
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdWorkerHolder", "[obtainWorkerAsync]  workerEngine had created,trigger listener", null);
            synchronized (this.f72594b) {
                fk.q0 q0Var2 = this.f72595c;
                if (q0Var2 != null) {
                    bVar = new b(q0Var2);
                }
            }
            fcVar.a(bVar, this.f72597e, "");
            return true;
        }
    }

    public final boolean d(fc listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        if (c(listener)) {
            return true;
        }
        synchronized (this.f72593a) {
            ((ArrayList) this.f72593a).add(listener);
        }
        return false;
    }

    public void e(ve1.b adWorkerInfo) {
        kotlin.jvm.internal.o.g(adWorkerInfo, "adWorkerInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdWorkerHolder", "AdWorker created. store to holder, " + adWorkerInfo, null);
        String strT = com.tencent.mm.sdk.platformtools.r4.H("paramsCache").t("paramsCache", null);
        t8 t8Var = adWorkerInfo.f381228g;
        kotlin.jvm.internal.o.d(t8Var);
        ICommLibReader iCommLibReaderZ = t8Var.z();
        kotlin.jvm.internal.o.d(iCommLibReaderZ);
        String strValueOf = String.valueOf(iCommLibReaderZ.i());
        if (strT == null || !wk5.i0.w(strT, strValueOf, false)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(strValueOf);
            sb6.append("#@#");
            sb6.append(adWorkerInfo.f381229h);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdWorkerHolder", "[createWXLibWorker]  params=" + adWorkerInfo + ".params", null);
            com.tencent.mm.sdk.platformtools.r4.H("paramsCache").clear();
            com.tencent.mm.sdk.platformtools.r4.H("paramsCache").A("paramsCache", sb6.toString());
        }
        f(adWorkerInfo);
    }

    public final void f(ve1.b adWorkerInfo) {
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(adWorkerInfo, "adWorkerInfo");
        synchronized (this.f72594b) {
            if (this.f72595c != null) {
                return;
            }
            this.f72595c = adWorkerInfo.f381223b;
            this.f72597e = adWorkerInfo.f381224c;
            this.f72596d = adWorkerInfo.f381225d;
            this.f72600h = adWorkerInfo.f381226e;
            this.f72599g = adWorkerInfo.f381227f;
            this.f72598f = adWorkerInfo.f381228g;
            synchronized (this.f72593a) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdWorkerHolder", "[storeWorker]  CreatedListeners size=" + ((ArrayList) this.f72593a).size(), null);
                linkedList = new LinkedList(this.f72593a);
                ((ArrayList) this.f72593a).clear();
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                fc fcVar = (fc) it.next();
                kotlin.jvm.internal.o.d(fcVar);
                c(fcVar);
            }
        }
    }
}
