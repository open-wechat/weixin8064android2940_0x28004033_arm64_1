package com.tencent.mm.plugin.appbrand.report.model;

import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Set;

/* loaded from: classes8.dex */
public final class g0 {
    public static final g0 C = new g0(true, null);
    public String A;
    public long B;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f82861a;

    /* renamed from: b, reason: collision with root package name */
    public final y f82862b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f82863c = false;

    /* renamed from: d, reason: collision with root package name */
    public int f82864d;

    /* renamed from: e, reason: collision with root package name */
    public String f82865e;

    /* renamed from: f, reason: collision with root package name */
    public String f82866f;

    /* renamed from: g, reason: collision with root package name */
    public String f82867g;

    /* renamed from: h, reason: collision with root package name */
    public AppBrandRuntime f82868h;

    /* renamed from: i, reason: collision with root package name */
    public int f82869i;

    /* renamed from: j, reason: collision with root package name */
    public int f82870j;

    /* renamed from: k, reason: collision with root package name */
    public int f82871k;

    /* renamed from: l, reason: collision with root package name */
    public String f82872l;

    /* renamed from: m, reason: collision with root package name */
    public String f82873m;

    /* renamed from: n, reason: collision with root package name */
    public long f82874n;

    /* renamed from: o, reason: collision with root package name */
    public long f82875o;

    /* renamed from: p, reason: collision with root package name */
    public String f82876p;

    /* renamed from: q, reason: collision with root package name */
    public int f82877q;

    /* renamed from: r, reason: collision with root package name */
    public String f82878r;

    /* renamed from: s, reason: collision with root package name */
    public long f82879s;

    /* renamed from: t, reason: collision with root package name */
    public int f82880t;

    /* renamed from: u, reason: collision with root package name */
    public int f82881u;

    /* renamed from: v, reason: collision with root package name */
    public String f82882v;

    /* renamed from: w, reason: collision with root package name */
    public int f82883w;

    /* renamed from: x, reason: collision with root package name */
    public String f82884x;

    /* renamed from: y, reason: collision with root package name */
    public int f82885y;

    /* renamed from: z, reason: collision with root package name */
    public int f82886z;

    public g0(boolean z16, y yVar) {
        this.f82861a = z16;
        this.f82862b = yVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(AppBrandRuntime appBrandRuntime, com.tencent.luggage.sdk.jsapi.component.b bVar) {
        w wVar;
        x xVar;
        h21.o0 o0VarI0 = appBrandRuntime.i0();
        if (o0VarI0 != null) {
            this.f82869i = o0VarI0.f258277r.pkgVersion;
        }
        ICommLibReader iCommLibReaderZ = bVar.z();
        if (iCommLibReaderZ != null) {
            this.f82880t = iCommLibReaderZ.i();
        }
        this.f82879s = bVar.B1.f82891e;
        this.f82874n = Math.max(0L, bVar.B1.f82892f);
        this.f82875o = bVar.B1.a();
        h hVar = bVar.B1;
        if (hVar instanceof r) {
            r rVar = (r) hVar;
            com.tencent.mm.plugin.appbrand.report.q0 q0Var = (com.tencent.mm.plugin.appbrand.report.q0) rVar;
            this.B = q0Var.f83037i ? q0Var.f82887a.f83316e - q0Var.f83036h : 0L;
            com.tencent.mm.plugin.appbrand.report.q0 q0Var2 = (com.tencent.mm.plugin.appbrand.report.q0) rVar;
            this.f82872l = q0Var2.f83038j == null ? bVar.e1() : q0Var2.f83038j;
        } else {
            this.f82872l = bVar.e1();
        }
        this.f82884x = bVar.f1();
        this.f82873m = n2.b(a3.f181960a);
        AppBrandStatObject appBrandStatObjectH1 = ((ge.n) appBrandRuntime).H1();
        this.f82871k = appBrandStatObjectH1 != null ? appBrandStatObjectH1.f82715h : 0;
        v vVarO = this.f82862b.o(bVar);
        if (vVarO != null) {
            x xVar2 = vVarO.f83021c;
            wVar = vVarO.f83022d;
            xVar = xVar2;
        } else if (appBrandRuntime.R) {
            w0 w0VarD = x0.d(bVar.getAppId());
            m2.j("MicroMsg.AppBrand.Report.kv_13536", "visitNode (%s) not found, runtime.isFinishing=TRUE, pauseType=%s, maybe closed by user in LoadingSplash", bVar.f1(), w0VarD);
            int iOrdinal = w0VarD.ordinal();
            xVar = iOrdinal != 0 ? iOrdinal != 1 ? null : new x(5, null) : new x(4, null);
            wVar = null;
        } else {
            m2.e("MicroMsg.AppBrand.Report.kv_13536", "visitNode (%s) not found, maybe page switching to quickly", bVar.f1());
            xVar = null;
            wVar = null;
        }
        this.f82877q = xVar != null ? xVar.f83024a : 0;
        this.f82878r = xVar == null ? null : xVar.f83025b;
        this.f82876p = wVar != null ? wVar.f83023a : null;
        this.f82883w = this.f82862b.c(this.f82884x) ? 1 : 0;
        AppBrandInitConfigLU appBrandInitConfigLU = (AppBrandInitConfigLU) appBrandRuntime.a0();
        if (appBrandInitConfigLU != null) {
            this.f82885y = appBrandInitConfigLU.f28816z;
            this.f82886z = appBrandInitConfigLU.f28804u;
        } else {
            int iB = com.tencent.mm.plugin.appbrand.report.t0.b(this.f82867g, -1);
            this.f82885y = iB;
            m2.j("MicroMsg.AppBrand.Report.kv_13536", "prepareCommonFields null = initConfig! apptype:%s", Integer.valueOf(iB));
        }
        this.f82885y += 1000;
        String str = i6.b(bVar.getAppId()).f73913i;
        if (x8.K0(str)) {
            return;
        }
        this.A = str;
    }

    public final void b() {
        if (this.f82861a) {
            return;
        }
        f0 f0Var = new f0(this, new Object[]{Integer.valueOf(this.f82864d), this.f82865e, this.f82866f, this.f82867g, Integer.valueOf(this.f82869i), Integer.valueOf(this.f82870j), Integer.valueOf(this.f82871k), this.f82872l, this.f82873m, Long.valueOf(this.f82874n), Long.valueOf(this.f82875o), this.f82876p, Integer.valueOf(this.f82877q), this.f82878r, Long.valueOf(this.f82879s), Integer.valueOf(this.f82880t), Integer.valueOf(this.f82881u), this.f82882v, Integer.valueOf(this.f82883w), this.f82884x, Integer.valueOf(this.f82885y), Integer.valueOf(this.f82886z), this.A, null, Long.valueOf(this.B)});
        if (this.f82863c) {
            f0Var.run();
        } else {
            Set set = com.tencent.mm.plugin.appbrand.utils.s0.f85295a;
            zc1.k0.a().postToWorker(f0Var);
        }
    }

    public String toString() {
        return "kv_13536{scene=" + this.f82864d + ", sceneNote='" + this.f82865e + "', sessionId='" + this.f82866f + "', appId='" + this.f82867g + "', appVersion=" + this.f82869i + ", appState=" + this.f82870j + ", usedState=" + this.f82871k + ", pagePath='" + this.f82872l + "', networkType='" + this.f82873m + "', costTime=" + this.f82874n + ", stayTime=" + this.f82875o + ", referPagePath='" + this.f82876p + "', targetAction=" + this.f82877q + ", targetPagePath='" + this.f82878r + "', clickTimestamp=" + this.f82879s + ", publicLibVersion=" + this.f82880t + ", preScene=" + this.f82881u + ", preSceneNote='" + this.f82882v + "', isEntrance=" + this.f82883w + ", apptype=" + this.f82885y + ", systemRecentsReason=" + this.f82886z + ", referAction=" + this.A + ", manufacturerAppId=null, stayTimeFuncPageStart=" + this.B + '}';
    }
}
