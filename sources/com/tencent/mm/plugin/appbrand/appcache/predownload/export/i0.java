package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.IPkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.appcache.z9;
import com.tencent.mm.plugin.appbrand.launching.m6;
import com.tencent.mm.plugin.appbrand.launching.n6;
import com.tencent.mm.plugin.appbrand.service.g5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f71405d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f71406e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m6 f71407f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g5 f71408g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(String str, int i16, m6 m6Var, g5 g5Var) {
        super(1);
        this.f71405d = str;
        this.f71406e = i16;
        this.f71407f = m6Var;
        this.f71408g = g5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        n6 response = (n6) obj;
        kotlin.jvm.internal.o.g(response, "response");
        z9 z9VarGa = h9.ga();
        IPkgInfo iPkgInfo = response.f79930a;
        w8 w8VarC = z9VarGa.C(this.f71405d, iPkgInfo.pkgVersion(), this.f71406e, new String[0]);
        m2.j("MicroMsg.WxaPkgDownloaderExportServiceImpl", "startDownloadPkg, onSuccess, request:" + this.f71407f + ", respsonse:" + response, null);
        g5 g5Var = this.f71408g;
        if (g5Var != null) {
            kotlin.jvm.internal.o.d(w8VarC);
            String strPkgPath = iPkgInfo.pkgPath();
            kotlin.jvm.internal.o.d(strPkgPath);
            g5Var.a(w8VarC, strPkgPath);
        }
        return oh5.f0.f319900a;
    }
}
