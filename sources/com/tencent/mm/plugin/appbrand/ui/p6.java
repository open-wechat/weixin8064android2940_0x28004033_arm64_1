package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes7.dex */
public class p6 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v6 f84689a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBrandProcessShareMessageProxyUI f84690b;

    public p6(AppBrandProcessShareMessageProxyUI appBrandProcessShareMessageProxyUI, v6 v6Var) {
        this.f84690b = appBrandProcessShareMessageProxyUI;
        this.f84689a = v6Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        this.f84690b.hideVKB();
        this.f84689a.b(z16, str, i16);
    }
}
