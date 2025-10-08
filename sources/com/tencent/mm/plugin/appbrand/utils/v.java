package com.tencent.mm.plugin.appbrand.utils;

import java.util.Arrays;

/* loaded from: classes8.dex */
public final class v implements s3.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f85329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f85330e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f85331f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x3 f85332g;

    public v(int i16, String str, String str2, x3 x3Var) {
        this.f85329d = i16;
        this.f85330e = str;
        this.f85331f = str2;
        this.f85332g = x3Var;
    }

    @Override // s3.f
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        StringBuilder sb6 = new StringBuilder("onRequestPermissionsResult, requestCode: ");
        sb6.append(i16);
        sb6.append(", permissions: ");
        String string = Arrays.toString(permissions);
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        sb6.append(", grantResults: ");
        String string2 = Arrays.toString(grantResults);
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        sb6.append(string2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEnvExt", sb6.toString(), null);
        if (i16 != this.f85329d) {
            return;
        }
        ib1.e1.b(this.f85330e, this);
        boolean zB = kotlin.jvm.internal.o.b(this.f85331f, ph5.z.Q(permissions, 0));
        x3 x3Var = this.f85332g;
        if (zB) {
            Integer numP = ph5.z.P(grantResults, 0);
            x3Var.a((numP != null ? numP.intValue() : -1) == 0 ? h4.f85215e : h4.f85216f);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandEnvExt", "onRequestPermissionsResult, permission not found", null);
            x3Var.a(h4.f85216f);
        }
    }
}
