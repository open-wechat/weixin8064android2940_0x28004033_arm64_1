package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes4.dex */
public final class p2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r2 f77613d;

    /* renamed from: e */
    public final /* synthetic */ Activity f77614e;

    /* renamed from: f */
    public final /* synthetic */ String f77615f;

    /* renamed from: g */
    public final /* synthetic */ l f77616g;

    /* renamed from: h */
    public final /* synthetic */ int f77617h;

    public p2(r2 r2Var, Activity activity, String str, l lVar, int i16) {
        this.f77613d = r2Var;
        this.f77614e = activity;
        this.f77615f = str;
        this.f77616g = lVar;
        this.f77617h = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r2 r2Var = this.f77613d;
        r2Var.getClass();
        IPCInteger iPCInteger = (IPCInteger) df0.a.d(new IPCString(this.f77615f), k2.f76556a);
        Integer numValueOf = iPCInteger != null ? Integer.valueOf(iPCInteger.f64404d) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddImageToFavorites", "doFavoriteAnyProcess, result: " + numValueOf, null);
        int iIntValue = numValueOf != null ? numValueOf.intValue() : Integer.MIN_VALUE;
        ah0.v.V(new o2(iIntValue, this.f77614e));
        boolean z16 = iIntValue == 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddImageToFavorites", "invoke, success: " + z16, null);
        this.f77616g.a(this.f77617h, r2Var.o(z16 ? "ok" : "fail"));
    }
}
