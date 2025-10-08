package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import com.tencent.mm.ipcinvoker.type.IPCInteger;

/* loaded from: classes4.dex */
public final class h2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i2 f76482d;

    /* renamed from: e */
    public final /* synthetic */ Activity f76483e;

    /* renamed from: f */
    public final /* synthetic */ String f76484f;

    /* renamed from: g */
    public final /* synthetic */ String f76485g;

    /* renamed from: h */
    public final /* synthetic */ String f76486h;

    /* renamed from: i */
    public final /* synthetic */ l f76487i;

    /* renamed from: m */
    public final /* synthetic */ int f76488m;

    public h2(i2 i2Var, Activity activity, String str, String str2, String str3, l lVar, int i16) {
        this.f76482d = i2Var;
        this.f76483e = activity;
        this.f76484f = str;
        this.f76485g = str2;
        this.f76486h = str3;
        this.f76487i = lVar;
        this.f76488m = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i2 i2Var = this.f76482d;
        i2Var.getClass();
        IPCInteger iPCInteger = (IPCInteger) df0.a.d(new JsApiAddFileToFavorites$DoFavoriteParams(this.f76484f, this.f76485g, this.f76486h), c2.f75643a);
        Integer numValueOf = iPCInteger != null ? Integer.valueOf(iPCInteger.f64404d) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddFileToFavorites", "doFavoriteAnyProcess, result: " + numValueOf, null);
        int iIntValue = numValueOf != null ? numValueOf.intValue() : Integer.MIN_VALUE;
        ah0.v.V(new g2(iIntValue, this.f76483e));
        boolean z16 = iIntValue == 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddFileToFavorites", "invoke, success: " + z16, null);
        this.f76487i.a(this.f76488m, i2Var.o(z16 ? "ok" : "fail"));
    }
}
