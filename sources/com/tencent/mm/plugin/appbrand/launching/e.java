package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public final class e implements f {

    /* renamed from: a, reason: collision with root package name */
    public final String f79688a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f79689b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f79690c;

    /* renamed from: d, reason: collision with root package name */
    public final WxaPkgWrappingInfo f79691d;

    public e(String appId, boolean z16, boolean z17, WxaPkgWrappingInfo pkgWrappingInfo) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(pkgWrappingInfo, "pkgWrappingInfo");
        this.f79688a = appId;
        this.f79689b = z16;
        this.f79690c = z17;
        this.f79691d = pkgWrappingInfo;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.f
    public List a() {
        return this.f79691d.f71039g;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.f
    public String b(String fileEntryPath) {
        ModulePkgInfo modulePkgInfo;
        kotlin.jvm.internal.o.g(fileEntryPath, "fileEntryPath");
        LinkedList linkedList = this.f79691d.f71039g;
        if (linkedList == null || linkedList.isEmpty()) {
            modulePkgInfo = this.f79691d;
        } else {
            LinkedList moduleList = this.f79691d.f71039g;
            kotlin.jvm.internal.o.f(moduleList, "moduleList");
            modulePkgInfo = (ModulePkgInfo) da1.h0.a(moduleList, fileEntryPath, "AheadRequestConfigStringReader", true);
            if (modulePkgInfo == null) {
                modulePkgInfo = this.f79691d;
            }
        }
        String str = modulePkgInfo != null ? modulePkgInfo.pkgPath : null;
        if ((str == null || str.length() == 0) || !com.tencent.mm.vfs.w6.k(str)) {
            return null;
        }
        return com.tencent.mm.plugin.appbrand.appcache.h8.n(str, fileEntryPath);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.f
    public boolean c() {
        return this.f79690c;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.f
    public String getAppId() {
        return this.f79688a;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.f
    public boolean k() {
        return this.f79689b;
    }
}
