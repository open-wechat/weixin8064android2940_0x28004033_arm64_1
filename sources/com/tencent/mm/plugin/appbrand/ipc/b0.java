package com.tencent.mm.plugin.appbrand.ipc;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class b0 implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f73983a;

    public b0(c0 c0Var) {
        this.f73983a = c0Var;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        AppBrandTaskProxyUI appBrandTaskProxyUI = this.f73983a.f73985a;
        co.a.makeText(appBrandTaskProxyUI, appBrandTaskProxyUI.getString(R.string.jzm, mt4.c.c(str2)), 1).show();
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        AppBrandTaskProxyUI appBrandTaskProxyUI = this.f73983a.f73985a;
        co.a.makeText(appBrandTaskProxyUI, appBrandTaskProxyUI.getString(R.string.jzl), 1).show();
    }
}
