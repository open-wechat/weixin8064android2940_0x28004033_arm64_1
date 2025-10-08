package com.tencent.mm.plugin.appbrand.utils;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.wa;

/* loaded from: classes8.dex */
public class f3 implements wa {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f85198a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WxaPkgWrappingInfo f85199b;

    public f3(String str, WxaPkgWrappingInfo wxaPkgWrappingInfo) {
        this.f85198a = str;
        this.f85199b = wxaPkgWrappingInfo;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.wa
    public boolean a() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.wa
    public void b(h21.n0 n0Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.wa
    public WxaPkgWrappingInfo c() {
        return this.f85199b;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.wa
    public String getAppId() {
        return this.f85198a;
    }
}
