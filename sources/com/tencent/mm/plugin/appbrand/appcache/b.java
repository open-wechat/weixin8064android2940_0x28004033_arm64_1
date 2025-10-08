package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes8.dex */
public abstract class b {
    /* JADX WARN: Removed duplicated region for block: B:30:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a() {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.b.a():void");
    }

    public static final void b() {
        String[] strArr = {"2.24.7-skyline", "2.24.7", "2.23.7"};
        oh5.l[] lVarArr = {new oh5.l("2.24.7", "999.999.999"), new oh5.l("2.23.7", "2.24.6"), new oh5.l("2.23.7", "999.999.999")};
        for (int i16 = 0; i16 < 3; i16++) {
            String str = strArr[i16];
            for (int i17 = 0; i17 < 3; i17++) {
                oh5.l lVar = lVarArr[i17];
                String start = (String) lVar.f319907d;
                Object obj = lVar.f319908e;
                String end = (String) obj;
                kotlin.jvm.internal.o.g(start, "start");
                kotlin.jvm.internal.o.g(end, "end");
                ne.b2 b2Var = ne.c2.f310530e;
                com.tencent.mm.sdk.platformtools.m2.j("SEMVERTestLogic", "testCompareAlgo version(" + str + ") in range[" + ((String) lVar.f319907d) + ", " + ((String) obj) + "] == " + new ne.d2(b2Var.a(end), b2Var.a(start), null).e(b2Var.a(str)), null);
            }
        }
    }
}
