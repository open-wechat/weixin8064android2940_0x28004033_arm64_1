package com.tencent.mm.plugin.webview.permission;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class r implements a {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f173401a;

    public r(WeakReference weakAuthCallback) {
        kotlin.jvm.internal.o.g(weakAuthCallback, "weakAuthCallback");
        this.f173401a = weakAuthCallback;
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void b(int i16, String str, String str2) {
        ah0.v.V(new n(this, i16, str, str2));
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void c(int i16, String reqUrl, int i17, int i18, String errMsg) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        ah0.v.V(new o(this, i16, reqUrl, i17, i18, errMsg));
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void d(int i16, String reqUrl) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        ah0.v.V(new m(this, i16, reqUrl));
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void e(int i16, String reqUrl, String fullUrl, Object obj) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(fullUrl, "fullUrl");
        ah0.v.V(new p(this, i16, reqUrl, fullUrl, obj));
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void f(int i16, String reqUrl) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        ah0.v.V(new l(this, i16, reqUrl));
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public boolean g(int i16, String reqUrl, Object obj) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        a aVar = (a) this.f173401a.get();
        return aVar != null && aVar.g(i16, reqUrl, obj);
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void h(int i16, boolean z16, String reqUrl, String fullUrl, Object obj) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(fullUrl, "fullUrl");
        ah0.v.V(new q(this, i16, z16, reqUrl, fullUrl, obj));
    }
}
