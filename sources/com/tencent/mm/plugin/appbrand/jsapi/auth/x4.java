package com.tencent.mm.plugin.appbrand.jsapi.auth;

/* loaded from: classes8.dex */
public final class x4 implements r11.f, com.tencent.mm.plugin.appbrand.jsapi.w {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j5 f75321d;

    public x4(j5 j5Var) {
        this.f75321d = j5Var;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        if (r11.b.DESTROYED == bVar) {
            this.f75321d.g(false);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        this.f75321d.g(false);
    }
}
