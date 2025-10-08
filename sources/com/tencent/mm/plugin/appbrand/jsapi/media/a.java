package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes9.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d f76859d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar) {
        super(0);
        this.f76859d = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        ho4.k0 k0Var = (ho4.k0) bv4.n0.c(ho4.k0.class);
        if (k0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f76859d.f76911g, "audioFocusManager is null", null);
        }
        return k0Var;
    }
}
