package com.tencent.mm.plugin.appbrand.jsapi.storage;

import com.tencent.mm.plugin.appbrand.appstorage.n1;
import com.tencent.mm.plugin.appbrand.appstorage.p1;
import com.tencent.mm.plugin.appbrand.appstorage.x1;
import com.tencent.mm.plugin.appbrand.appstorage.z1;
import h21.o0;

/* loaded from: classes8.dex */
public class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f78506d;

    /* renamed from: e */
    public final /* synthetic */ o0 f78507e;

    /* renamed from: f */
    public final /* synthetic */ int f78508f;

    /* renamed from: g */
    public final /* synthetic */ String f78509g;

    /* renamed from: h */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f78510h;

    /* renamed from: i */
    public final /* synthetic */ int f78511i;

    /* renamed from: m */
    public final /* synthetic */ long f78512m;

    /* renamed from: n */
    public final /* synthetic */ p f78513n;

    public n(p pVar, String str, o0 o0Var, int i16, String str2, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i17, long j16) {
        this.f78513n = pVar;
        this.f78506d = str;
        this.f78507e = o0Var;
        this.f78508f = i16;
        this.f78509g = str2;
        this.f78510h = lVar;
        this.f78511i = i17;
        this.f78512m = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        vd.a aVar = (vd.a) uc.f.a(vd.a.class);
        o0 o0Var = this.f78507e;
        int i16 = o0Var.f258278s;
        String str = o0Var.f258280u;
        String str2 = this.f78506d;
        p1 p1VarB = ((com.tencent.mm.plugin.appbrand.luggage.customize.b) aVar).b(str2, i16, str);
        int i17 = this.f78508f;
        String str3 = this.f78509g;
        Object[] objArrN = p1VarB.n(i17, str2, str3);
        n1 n1Var = (n1) objArrN[0];
        n1 n1Var2 = n1.NONE;
        String str4 = n1Var == n1Var2 ? (String) objArrN[1] : null;
        p.C(this.f78513n, str4 == null ? "fail:data not found" : "ok", str4, n1Var == n1Var2 ? (String) objArrN[2] : null, this.f78510h, this.f78511i);
        int iB = z1.b(str3, str4);
        o0 o0Var2 = this.f78507e;
        this.f78513n.getClass();
        x1.a(2, 2, iB, 1, System.currentTimeMillis() - this.f78512m, o0Var2);
    }
}
