package com.tencent.mm.plugin.appbrand;

import android.content.Context;

/* loaded from: classes8.dex */
public class tf implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h21.b5 f84011d;

    /* renamed from: e */
    public final /* synthetic */ Context f84012e;

    /* renamed from: f */
    public final /* synthetic */ int f84013f;

    /* renamed from: g */
    public final /* synthetic */ boolean f84014g;

    public tf(uf ufVar, h21.b5 b5Var, Context context, int i16, boolean z16) {
        this.f84011d = b5Var;
        this.f84012e = context;
        this.f84013f = i16;
        this.f84014g = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iH = rg0.j1.b().h();
        h21.b5 b5Var = this.f84011d;
        k9.a(this.f84012e, new j9(iH, new String[]{b5Var.field_roundedSquareIconURL, b5Var.field_brandIconURL, b5Var.field_bigHeadURL}, b5Var.field_nickname, b5Var.field_appId, b5Var.field_username), this.f84013f, this.f84014g);
    }
}
