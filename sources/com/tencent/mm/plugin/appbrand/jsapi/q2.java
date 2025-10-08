package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes4.dex */
public final class q2 implements com.tencent.mm.plugin.appbrand.utils.q2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f77958a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f77959b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r2 f77960c;

    public q2(l lVar, int i16, r2 r2Var) {
        this.f77958a = lVar;
        this.f77959b = i16;
        this.f77960c = r2Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.q2
    public void a(String str, boolean z16) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddImageToFavorites", "invoke, url is illegal", null);
            this.f77958a.a(this.f77959b, this.f77960c.o("fail:url is illegal"));
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.y1.f(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddImageToFavorites", "invoke, " + str + " is not image", null);
            com.tencent.mm.vfs.w6.h(str);
            this.f77958a.a(this.f77959b, this.f77960c.o("fail:url is illegal"));
            return;
        }
        Context context = this.f77958a.getContext();
        if (context instanceof Activity) {
            ((rd5.t0) rd5.t0.f344539d).g(new p2(this.f77960c, (Activity) context, str, this.f77958a, this.f77959b));
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddImageToFavorites", "invoke, activity is null", null);
            this.f77958a.a(this.f77959b, this.f77960c.o("fail:activity is null"));
        }
    }
}
