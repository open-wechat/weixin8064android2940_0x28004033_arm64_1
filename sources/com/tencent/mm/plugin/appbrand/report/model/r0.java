package com.tencent.mm.plugin.appbrand.report.model;

import c81.r1;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.Set;

/* loaded from: classes8.dex */
public final class r0 {
    public static final r0 A = new r0(true);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f82977a;

    /* renamed from: e, reason: collision with root package name */
    public int f82981e;

    /* renamed from: f, reason: collision with root package name */
    public String f82982f;

    /* renamed from: g, reason: collision with root package name */
    public String f82983g;

    /* renamed from: h, reason: collision with root package name */
    public String f82984h;

    /* renamed from: i, reason: collision with root package name */
    public ge.n f82985i;

    /* renamed from: j, reason: collision with root package name */
    public int f82986j;

    /* renamed from: k, reason: collision with root package name */
    public int f82987k;

    /* renamed from: l, reason: collision with root package name */
    public int f82988l;

    /* renamed from: m, reason: collision with root package name */
    public String f82989m;

    /* renamed from: n, reason: collision with root package name */
    public String f82990n;

    /* renamed from: o, reason: collision with root package name */
    public String f82991o;

    /* renamed from: p, reason: collision with root package name */
    public String f82992p;

    /* renamed from: q, reason: collision with root package name */
    public int f82993q;

    /* renamed from: r, reason: collision with root package name */
    public String f82994r;

    /* renamed from: s, reason: collision with root package name */
    public long f82995s;

    /* renamed from: t, reason: collision with root package name */
    public int f82996t;

    /* renamed from: u, reason: collision with root package name */
    public int f82997u;

    /* renamed from: v, reason: collision with root package name */
    public String f82998v;

    /* renamed from: w, reason: collision with root package name */
    public int f82999w;

    /* renamed from: x, reason: collision with root package name */
    public String f83000x;

    /* renamed from: y, reason: collision with root package name */
    public int f83001y;

    /* renamed from: b, reason: collision with root package name */
    public String f82978b = "";

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f82979c = new LinkedList();

    /* renamed from: d, reason: collision with root package name */
    public boolean f82980d = false;

    /* renamed from: z, reason: collision with root package name */
    public boolean f83002z = true;

    public r0(boolean z16) {
        this.f82977a = z16;
    }

    public void a(com.tencent.luggage.sdk.jsapi.component.b bVar, boolean z16) {
        this.f82993q = z16 ? 1 : 7;
        String str = (String) this.f82979c.pollFirst();
        this.f82994r = str;
        this.f82992p = str;
        if (!z16) {
            this.f82994r = this.f82978b;
        }
        b(bVar);
    }

    public final void b(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        r1 r1VarF2 = ((h7) bVar).f2();
        if (r1VarF2 == null) {
            return;
        }
        AppBrandSysConfigLU appBrandSysConfigLUI0 = bVar.T1().i0();
        if (appBrandSysConfigLUI0 != null) {
            this.f82986j = appBrandSysConfigLUI0.f258277r.pkgVersion;
        }
        ICommLibReader iCommLibReaderZ = bVar.z();
        if (iCommLibReaderZ != null) {
            this.f82996t = iCommLibReaderZ.i();
        }
        this.f82995s = System.currentTimeMillis();
        String url = r1VarF2.getUrl();
        if (url == null) {
            url = "";
        }
        this.f82990n = eo.r0.a(url);
        this.f82989m = bVar.e1();
        this.f83000x = bVar.f1();
        this.f82991o = n2.b(a3.f181960a);
        this.f82999w = this.f83002z ? 1 : 0;
        this.f83002z = false;
        ge.n nVarT1 = bVar.T1();
        AppBrandInitConfigLU appBrandInitConfigLUA0 = nVarT1 == null ? null : nVarT1.a0();
        if (appBrandInitConfigLUA0 != null) {
            this.f83001y = appBrandInitConfigLUA0.f28816z;
        } else {
            int iB = com.tencent.mm.plugin.appbrand.report.t0.b(this.f82984h, -1);
            this.f83001y = iB;
            m2.j("MicroMsg.AppBrand.Report.kv_14992", "prepareCommonFields null = initConfig! apptype:%s", Integer.valueOf(iB));
        }
        this.f83001y += 1000;
        if (this.f82977a) {
            return;
        }
        m2.j("MicroMsg.AppBrand.Report.kv_14992", "report " + toString(), null);
        q0 q0Var = new q0(this, new Object[]{Integer.valueOf(this.f82981e), this.f82982f, this.f82983g, this.f82984h, Integer.valueOf(this.f82986j), Integer.valueOf(this.f82987k), Integer.valueOf(this.f82988l), this.f82989m, this.f82990n, this.f82991o, this.f82992p, Integer.valueOf(this.f82993q), this.f82994r, Long.valueOf(this.f82995s), Integer.valueOf(this.f82996t), Integer.valueOf(this.f82997u), this.f82998v, Integer.valueOf(this.f82999w), this.f83000x, Integer.valueOf(this.f83001y)});
        if (this.f82980d) {
            q0Var.run();
        } else {
            Set set = com.tencent.mm.plugin.appbrand.utils.s0.f85295a;
            zc1.k0.a().postToWorker(q0Var);
        }
    }

    public String toString() {
        return "kv_14992{scene=" + this.f82981e + ", sceneNote='" + this.f82982f + "', sessionId='" + this.f82983g + "', appId='" + this.f82984h + "', appVersion=" + this.f82986j + ", appState=" + this.f82987k + ", usedState=" + this.f82988l + ", pagePath='" + this.f82989m + "', currentUrl='" + this.f82990n + "', networkType='" + this.f82991o + "', referPagePath='" + this.f82992p + "', targetAction=" + this.f82993q + ", targetPagePath='" + this.f82994r + "', clickTimestamp=" + this.f82995s + ", publicLibVersion=" + this.f82996t + ", preScene=" + this.f82997u + ", preSceneNote='" + this.f82998v + "', isEntrance=" + this.f82999w + ", apptype=" + this.f83001y + '}';
    }
}
