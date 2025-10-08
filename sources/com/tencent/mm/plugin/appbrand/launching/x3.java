package com.tencent.mm.plugin.appbrand.launching;

import wq4.l53;
import wq4.u20;

/* loaded from: classes8.dex */
public final class x3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l53[] f80481a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x6 f80482b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q4 f80483c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f80484d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f4 f80485e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k11.c[] f80486f;

    public x3(l53[] l53VarArr, x6 x6Var, q4 q4Var, int i16, f4 f4Var, k11.c[] cVarArr) {
        this.f80481a = l53VarArr;
        this.f80482b = x6Var;
        this.f80483c = q4Var;
        this.f80484d = i16;
        this.f80485e = f4Var;
        this.f80486f = cVarArr;
    }

    @Override // a65.a
    public Object call(Object obj) {
        l53[] l53VarArr = this.f80481a;
        kotlin.jvm.internal.o.g(l53VarArr, "<this>");
        l53 l53Var = l53VarArr[2];
        String str = l53Var != null ? l53Var.f403751e : null;
        if (!(str == null || str.length() == 0)) {
            kotlin.jvm.internal.o.d(l53Var);
            e65.b bVarC = e65.u.c();
            StringBuilder sb6 = new StringBuilder("Downloader.tryPatch with ");
            x6 x6Var = this.f80482b;
            sb6.append(x6Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.CommonPkgFetcher", sb6.toString(), null);
            k11.b[] bVarArr = new k11.b[1];
            q4 q4Var = this.f80483c;
            String string = q4Var.f80196j.toString();
            int i16 = x6Var.f80507n;
            int i17 = this.f80484d;
            String str2 = l53Var.f403751e;
            u20 u20Var = q4Var.f80190d;
            w3 w3Var = new w3(q4Var, this.f80485e, this.f80486f, l53Var, bVarC, bVarArr);
            com.tencent.mm.plugin.appbrand.appcache.y7 y7Var = new com.tencent.mm.plugin.appbrand.appcache.y7(string, i16, i17, str2, w3Var);
            y7Var.f285566o = u20Var;
            if (!com.tencent.mm.plugin.appbrand.appcache.da.ya(y7Var, w3Var)) {
                y7Var = null;
            }
            bVarArr[0] = y7Var;
            if (y7Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.CommonPkgFetcher", "Downloader.tryPatch failed with " + x6Var, null);
                bVarC.resume();
            } else {
                q4Var.f80200n.add(y7Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
