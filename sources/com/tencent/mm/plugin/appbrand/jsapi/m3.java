package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import com.tencent.mm.ipcinvoker.type.IPCInteger;

/* loaded from: classes4.dex */
public final class m3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n3 f76769d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f76770e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f76771f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f76772g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f76773h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f76774i;

    public m3(n3 n3Var, Activity activity, String str, String str2, l lVar, int i16) {
        this.f76769d = n3Var;
        this.f76770e = activity;
        this.f76771f = str;
        this.f76772g = str2;
        this.f76773h = lVar;
        this.f76774i = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n3 n3Var = this.f76769d;
        n3Var.getClass();
        IPCInteger iPCInteger = (IPCInteger) df0.a.d(new JsApiAddVideoToFavorites$DoFavoriteParams(this.f76771f, this.f76772g), h3.f76489a);
        Integer numValueOf = iPCInteger != null ? Integer.valueOf(iPCInteger.f64404d) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddVideoToFavorites", "doFavoriteAnyProcess, result: " + numValueOf, null);
        int iIntValue = numValueOf != null ? numValueOf.intValue() : Integer.MIN_VALUE;
        ah0.v.V(new l3(iIntValue, this.f76770e));
        boolean z16 = iIntValue == 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddVideoToFavorites", "invoke, success: " + z16, null);
        this.f76773h.a(this.f76774i, n3Var.o(z16 ? "ok" : "fail"));
    }
}
