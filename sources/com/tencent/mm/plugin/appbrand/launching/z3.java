package com.tencent.mm.plugin.appbrand.launching;

import wq4.l53;
import wq4.u20;

/* loaded from: classes8.dex */
public final class z3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l53[] f80560a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x6 f80561b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q4 f80562c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f80563d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f4 f80564e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k11.c[] f80565f;

    public z3(l53[] l53VarArr, x6 x6Var, q4 q4Var, int i16, f4 f4Var, k11.c[] cVarArr) {
        this.f80560a = l53VarArr;
        this.f80561b = x6Var;
        this.f80562c = q4Var;
        this.f80563d = i16;
        this.f80564e = f4Var;
        this.f80565f = cVarArr;
    }

    @Override // a65.a
    public Object call(Object obj) {
        l53[] l53VarArr = this.f80560a;
        kotlin.jvm.internal.o.g(l53VarArr, "<this>");
        l53 l53Var = l53VarArr[1];
        String str = l53Var != null ? l53Var.f403751e : null;
        if (!(str == null || str.length() == 0)) {
            kotlin.jvm.internal.o.d(l53Var);
            e65.b bVarC = e65.u.c();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.CommonPkgFetcher", "Downloader.tryZstd with " + this.f80561b, null);
            k11.b[] bVarArr = new k11.b[1];
            String str2 = l53Var.f403751e;
            String string = this.f80562c.f80196j.toString();
            int i16 = this.f80563d;
            int i17 = this.f80561b.f80503g;
            q4 q4Var = this.f80562c;
            u20 u20Var = q4Var.f80190d;
            y3 y3Var = new y3(q4Var, this.f80564e, this.f80565f, l53Var, bVarC, bVarArr);
            int i18 = com.tencent.mm.plugin.appbrand.appcache.pb.f71328a;
            com.tencent.mm.plugin.appbrand.appcache.ob obVar = new com.tencent.mm.plugin.appbrand.appcache.ob(str2, string, i16, i17, y3Var);
            obVar.f285566o = u20Var;
            if (!com.tencent.mm.plugin.appbrand.appcache.da.ya(obVar, y3Var)) {
                obVar = null;
            }
            bVarArr[0] = obVar;
            if (obVar == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.CommonPkgFetcher", "Downloader.tryZstd failed with " + this.f80561b, null);
                bVarC.resume();
            } else {
                obVar.f71314r = l53Var.f403759p;
                this.f80562c.f80200n.add(obVar);
            }
        }
        return oh5.f0.f319900a;
    }
}
