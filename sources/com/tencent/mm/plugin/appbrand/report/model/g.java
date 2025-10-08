package com.tencent.mm.plugin.appbrand.report.model;

import android.app.Activity;
import android.content.Intent;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public final class g implements s {

    /* renamed from: b, reason: collision with root package name */
    public final String f82850b;

    /* renamed from: c, reason: collision with root package name */
    public final ge.n f82851c;

    /* renamed from: d, reason: collision with root package name */
    public Intent f82852d;

    /* renamed from: k, reason: collision with root package name */
    public final s0 f82859k;

    /* renamed from: e, reason: collision with root package name */
    public boolean f82853e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f82854f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f82855g = false;

    /* renamed from: h, reason: collision with root package name */
    public g0 f82856h = null;

    /* renamed from: i, reason: collision with root package name */
    public k0 f82857i = null;

    /* renamed from: j, reason: collision with root package name */
    public r0 f82858j = null;

    /* renamed from: l, reason: collision with root package name */
    public volatile y f82860l = null;

    public g(ge.n nVar) {
        this.f82859k = null;
        this.f82850b = nVar.f70470m;
        this.f82851c = nVar;
        s0 s0Var = new s0(false);
        s0Var.f83005b = nVar.f70470m;
        s0Var.f83006c = nVar;
        if (nVar.i0() == null) {
            s0Var.f83008e = nVar.f70472o.f72851g + 1;
            s0Var.f83007d = nVar.a0().L;
        } else {
            s0Var.f83008e = nVar.i0().f258277r.f71036d + 1;
            s0Var.f83007d = nVar.i0().f258277r.pkgVersion;
        }
        this.f82859k = s0Var;
        f();
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public void a(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        if (bVar == null || this.f82853e) {
            return;
        }
        j(bVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.t
    public void b(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        this.f82852d = null;
        if (this.f82854f) {
            this.f82854f = false;
        } else {
            this.f82860l.b(bVar);
            this.f82857i.a(bVar);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public void d(Intent intent) {
        this.f82852d = intent;
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.t
    public void e(com.tencent.luggage.sdk.jsapi.component.b bVar, com.tencent.luggage.sdk.jsapi.component.b bVar2, qd qdVar) {
        qd qdVar2 = qd.AUTO_RE_LAUNCH;
        if (qdVar2 == qdVar && this.f82855g) {
            this.f82855g = false;
            f();
        } else {
            this.f82855g = false;
        }
        boolean z16 = qdVar2 == qdVar || bVar2 == null || x8.K0(bVar2.f1()) || bVar2 == bVar;
        this.f82860l.e(bVar, z16 ? null : bVar2, qdVar);
        if (z16) {
            q(bVar, null);
        } else {
            bVar2.B1.c();
            q(bVar, bVar2);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public void f() {
        if (x8.K0(this.f82850b)) {
            m2.e("MicroMsg.AppBrandPageContainerReporter", "resetSession with dummy model, stack %s", c4.c(new Throwable()));
            this.f82860l = y.f83026a;
            this.f82857i = k0.f82917n;
            this.f82856h = g0.C;
            this.f82858j = r0.A;
            return;
        }
        String str = this.f82851c.a0().f28806v;
        String strE = j.e(this.f82851c.a0().D);
        this.f82860l = new i(strE, (this.f82860l == null || this.f82860l.peek() == null) ? this.f82851c.X() : this.f82860l.peek().f83020b);
        ge.n nVar = this.f82851c;
        g0 g0Var = new g0(false, this.f82860l);
        g0Var.f82866f = str;
        AppBrandStatObject appBrandStatObjectH1 = nVar.H1();
        g0Var.f82864d = appBrandStatObjectH1.f82713f;
        g0Var.f82865e = appBrandStatObjectH1.f82714g;
        g0Var.f82867g = nVar.f70470m;
        g0Var.f82868h = nVar;
        g0Var.f82870j = nVar.a0().f72851g + 1;
        g0Var.f82869i = nVar.a0().L;
        g0Var.f82871k = appBrandStatObjectH1.f82715h;
        g0Var.f82881u = appBrandStatObjectH1.f82711d;
        g0Var.f82882v = appBrandStatObjectH1.f82712e;
        this.f82856h = g0Var;
        LinkedList linkedList = new LinkedList();
        if (strE == null) {
            strE = "";
        }
        linkedList.push(strE);
        ge.n nVar2 = this.f82851c;
        r0 r0Var = new r0(false);
        r0Var.f82983g = str;
        AppBrandStatObject appBrandStatObjectH12 = nVar2.H1();
        r0Var.f82981e = appBrandStatObjectH12.f82713f;
        r0Var.f82982f = appBrandStatObjectH12.f82714g;
        r0Var.f82984h = nVar2.f70470m;
        r0Var.f82985i = nVar2;
        if (nVar2.i0() == null) {
            r0Var.f82987k = nVar2.f70472o.f72851g + 1;
            r0Var.f82986j = nVar2.a0().L;
        } else {
            r0Var.f82987k = nVar2.i0().f258277r.f71036d + 1;
            r0Var.f82986j = nVar2.i0().f258277r.pkgVersion;
        }
        r0Var.f82988l = appBrandStatObjectH12.f82715h;
        r0Var.f82997u = appBrandStatObjectH12.f82711d;
        r0Var.f82998v = appBrandStatObjectH12.f82712e;
        r0Var.f82979c.addAll(linkedList);
        this.f82858j = r0Var;
        ge.n nVar3 = this.f82851c;
        k0 k0Var = new k0(false, this.f82860l);
        try {
            k0Var.f82921d = str;
            k0Var.f82920c = nVar3.f70470m;
            AppBrandStatObject appBrandStatObjectH13 = nVar3.H1();
            k0Var.f82922e = appBrandStatObjectH13.f82713f;
            k0Var.f82923f = appBrandStatObjectH13.f82714g;
            k0Var.f82924g = appBrandStatObjectH13.f82711d;
            k0Var.f82925h = appBrandStatObjectH13.f82712e;
            k0Var.f82927j = appBrandStatObjectH13.f82715h;
            k0Var.f82928k = nVar3.a0().f72851g + 1;
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrand.Report.kv_14004", e16, "Kv_14004 protect the npe", new Object[0]);
        }
        this.f82857i = k0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public void g(long j16) {
        p(j16, 4);
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public y h() {
        return this.f82860l;
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public void i() {
        this.f82854f = true;
        this.f82855g = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.t
    public void j(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        String className;
        this.f82853e = true;
        this.f82860l.j(bVar);
        bVar.B1.c();
        g0 g0Var = this.f82856h;
        ge.n nVar = this.f82851c;
        g0Var.getClass();
        Activity activityA = mt4.a.a(bVar.getF139119d());
        if (activityA != null && activityA.isFinishing()) {
            g0Var.f82863c = true;
        }
        g0Var.a(nVar, bVar);
        g0Var.b();
        r0 r0Var = this.f82858j;
        LinkedList linkedList = r0Var.f82979c;
        r0Var.f82992p = (String) linkedList.peekFirst();
        r0Var.f82994r = null;
        int iOrdinal = x0.d(r0Var.f82984h).ordinal();
        if (iOrdinal == 0) {
            r0Var.f82993q = 3;
        } else if (iOrdinal == 3) {
            r0Var.f82993q = 6;
        } else if (iOrdinal != 7) {
            Intent intentL = r0Var.f82985i.d0().getReporter().l();
            if (intentL != null) {
                if (intentL.getComponent() == null) {
                    m2.e("MicroMsg.AppBrand.Report.kv_14992", "onBackground, intent %s, get null cmp name", intentL);
                    className = "";
                } else {
                    className = intentL.getComponent().getClassName();
                }
                r0Var.f82993q = 8;
                String strL = c2.l(intentL, "appbrand_report_key_target_activity");
                boolean z16 = x8.f182599a;
                if (strL != null) {
                    className = strL;
                }
                r0Var.f82994r = className;
                linkedList.pollFirst();
                linkedList.push(className != null ? className : "");
            } else {
                r0Var.f82993q = 7;
            }
        }
        Activity activityA2 = mt4.a.a(bVar.getF139119d());
        if (activityA2 != null && activityA2.isFinishing()) {
            r0Var.f82980d = true;
        }
        r0Var.b(bVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public s0 k() {
        return this.f82859k;
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public Intent l() {
        return this.f82852d;
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public void m(long j16, qd qdVar) {
        g gVar;
        int i16;
        int iOrdinal = qdVar.ordinal();
        int i17 = 2;
        if (iOrdinal == 0) {
            gVar = this;
            i16 = 1;
        } else if (iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 6) {
            gVar = this;
            i16 = 3;
        } else {
            gVar = this;
            i16 = 2;
        }
        gVar.p(j16, i16);
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(390L, 0L, 1L, false);
        switch (((int) j16) / 250) {
            case 0:
                i17 = 1;
                break;
            case 1:
                break;
            case 2:
                i17 = 3;
                break;
            case 3:
                i17 = 4;
                break;
            case 4:
            case 5:
                i17 = 5;
                break;
            case 6:
            case 7:
                i17 = 6;
                break;
            default:
                i17 = 7;
                break;
        }
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(390L, i17, 1L, false);
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public r0 n() {
        return this.f82858j;
    }

    public final void p(long j16, int i16) {
        AppBrandSysConfigLU appBrandSysConfigLUI0 = this.f82851c.i0();
        if (appBrandSysConfigLUI0 == null) {
            return;
        }
        int i17 = appBrandSysConfigLUI0.f258277r.pkgVersion;
        ((q91.d) ((com.tencent.mm.plugin.appbrand.profile.c) uc.f.d(com.tencent.mm.plugin.appbrand.profile.c.class, true))).c(13543, this.f82850b, Integer.valueOf(i17), Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(this.f82851c.a0().f28816z + 1000));
    }

    public final void q(com.tencent.luggage.sdk.jsapi.component.b bVar, com.tencent.luggage.sdk.jsapi.component.b bVar2) {
        if (bVar2 != null) {
            g0 g0Var = this.f82856h;
            bVar.f1();
            g0Var.a(this.f82851c, bVar2);
            g0Var.b();
            r0 r0Var = this.f82858j;
            String strF1 = bVar.f1();
            LinkedList linkedList = r0Var.f82979c;
            r0Var.f82992p = (String) linkedList.peekFirst();
            r0Var.f82993q = 2;
            r0Var.f82994r = strF1;
            linkedList.push(bVar2.e1());
            r0Var.f82978b = bVar2.e1();
            r0Var.b(bVar2);
        }
        this.f82857i.a(bVar);
    }
}
