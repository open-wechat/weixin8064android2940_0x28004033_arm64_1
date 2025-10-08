package com.tencent.mm.plugin.appbrand.jsapi.channels;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class i implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75710d;

    /* renamed from: e */
    public final /* synthetic */ int f75711e;

    /* renamed from: f */
    public final /* synthetic */ j f75712f;

    public i(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, j jVar) {
        this.f75710d = lVar;
        this.f75711e = i16;
        this.f75712f = jVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        JsApiEcdSaSign$SignResult jsApiEcdSaSign$SignResult = (JsApiEcdSaSign$SignResult) obj;
        this.f75710d.a(this.f75711e, this.f75712f.p(null, !x8.K0(jsApiEcdSaSign$SignResult.f75679d) ? f51.f.f225946a : f51.f.f225949d, ph5.c1.h(new oh5.l("signature", jsApiEcdSaSign$SignResult.f75679d), new oh5.l("suffix", jsApiEcdSaSign$SignResult.f75680e))));
    }
}
