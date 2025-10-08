package com.tencent.mm.plugin.appbrand.page;

import android.view.View;

/* loaded from: classes6.dex */
public final class la implements db1.f {

    /* renamed from: d, reason: collision with root package name */
    public final db1.f f81741d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.jsapi.webview.o f81742e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f81743f;

    public la(db1.f originExtension) {
        kotlin.jvm.internal.o.g(originExtension, "originExtension");
        this.f81741d = originExtension;
    }

    @Override // db1.f
    public void V() {
        View androidView;
        boolean z16 = false;
        this.f81743f = false;
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.f81742e;
        if (oVar != null && (androidView = oVar.getAndroidView()) != null && androidView.getVisibility() == 0) {
            z16 = true;
        }
        if (!z16) {
            this.f81741d.V();
            return;
        }
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar2 = this.f81742e;
        kotlin.jvm.internal.o.d(oVar2);
        oVar2.V();
    }

    @Override // db1.f
    public void b0() {
        this.f81743f = true;
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.f81742e;
        if (oVar != null) {
            oVar.b0();
        }
        this.f81741d.b0();
    }

    public final void m(com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar) {
        if (kotlin.jvm.internal.o.b(this.f81742e, oVar)) {
            return;
        }
        this.f81742e = oVar;
        if (this.f81743f) {
            b0();
        } else {
            V();
            if (this.f81742e != null) {
                this.f81741d.b0();
            }
        }
        if (oVar != null) {
            oVar.Y(new ka(this));
        }
    }
}
