package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class gb extends db {

    /* renamed from: h, reason: collision with root package name */
    public final WxaAttributes$WxaVersionInfo f79756h;

    /* renamed from: i, reason: collision with root package name */
    public final String f79757i;

    /* renamed from: m, reason: collision with root package name */
    public final int f79758m;

    /* renamed from: n, reason: collision with root package name */
    public final int f79759n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f79760o;

    /* renamed from: p, reason: collision with root package name */
    public final int f79761p;

    /* renamed from: q, reason: collision with root package name */
    public final String f79762q;

    /* renamed from: r, reason: collision with root package name */
    public final QualitySession f79763r;

    /* renamed from: s, reason: collision with root package name */
    public final com.tencent.luggage.sdk.launching.p f79764s;

    /* renamed from: t, reason: collision with root package name */
    public List f79765t = new LinkedList();

    public gb(String str, int i16, int i17, boolean z16, WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo, int i18, String str2, QualitySession qualitySession, com.tencent.luggage.sdk.launching.p pVar) {
        this.f79757i = str;
        this.f79758m = i16;
        this.f79759n = com.tencent.mm.plugin.appbrand.appcache.g0.b(i16) ? i17 : 0;
        this.f79760o = z16;
        this.f79761p = i18;
        this.f79756h = wxaAttributes$WxaVersionInfo;
        this.f79762q = str2;
        this.f79763r = qualitySession;
        this.f79764s = pVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrepareStepCheckAppWxaJsApiPermissionInfo", "<init> hash:%d, appId:%s,versionType:%d,isGame:%b,enterScene:%d, wxaColdStartMode:%s", Integer.valueOf(hashCode()), str, Integer.valueOf(i16), Boolean.valueOf(z16), Integer.valueOf(i18), pVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fa  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call() {
        /*
            Method dump skipped, instructions count: 627
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.gb.call():java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.db
    public String f() {
        return "MicroMsg.AppBrand.PrepareStepCheckAppWxaJsApiPermissionInfo";
    }
}
