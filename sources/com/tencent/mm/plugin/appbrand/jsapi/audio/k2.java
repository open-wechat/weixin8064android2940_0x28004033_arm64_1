package com.tencent.mm.plugin.appbrand.jsapi.audio;

/* loaded from: classes8.dex */
public final class k2 implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f74782d;

    public k2(String str) {
        this.f74782d = str;
    }

    @Override // r11.f
    public final void a(String str, r11.b bVar) {
        nt0.i2 i2VarE;
        if (r11.b.DESTROYED != bVar || (i2VarE = nt0.k2.d().e(this.f74782d)) == null) {
            return;
        }
        i2VarE.h();
    }
}
