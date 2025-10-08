package com.tencent.mm.plugin.appbrand.jsapi.auth;

/* loaded from: classes8.dex */
public final class a implements o {

    /* renamed from: d, reason: collision with root package name */
    public final o f74936d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f74937e;

    public a(o oVar) {
        this.f74936d = oVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.o
    public void a() {
        if (this.f74937e) {
            return;
        }
        o oVar = this.f74936d;
        if (oVar != null) {
            oVar.a();
        }
        this.f74937e = true;
    }
}
