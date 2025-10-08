package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class j0 extends v0 {

    /* renamed from: d */
    public final /* synthetic */ String f77381d;

    /* renamed from: e */
    public final /* synthetic */ String f77382e;

    /* renamed from: f */
    public final /* synthetic */ String f77383f;

    /* renamed from: g */
    public final /* synthetic */ long f77384g;

    /* renamed from: h */
    public final /* synthetic */ AppBrandStatObject f77385h;

    public j0(String str, String str2, String str3, long j16, AppBrandStatObject appBrandStatObject) {
        this.f77381d = str;
        this.f77382e = str2;
        this.f77383f = str3;
        this.f77384g = j16;
        this.f77385h = appBrandStatObject;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        String str = this.f77381d;
        h(x0.d(str), str, this.f77382e, this.f77383f);
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(w0 w0Var) {
        h(w0Var, this.f77381d, this.f77382e, this.f77383f);
    }

    public final void h(w0 w0Var, String str, String str2, String str3) {
        int i16;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f77384g;
        int iOrdinal = w0Var.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            i16 = 1;
        } else {
            i16 = iOrdinal != 4 ? iOrdinal != 7 ? 0 : 3 : 2;
        }
        k0.b(i16, str, str2, str3, jCurrentTimeMillis);
        this.f77385h.f82717m = null;
        x0.e(str, this);
    }
}
