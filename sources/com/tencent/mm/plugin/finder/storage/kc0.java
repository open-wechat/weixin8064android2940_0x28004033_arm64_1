package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class kc0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final kc0 f119922d = new kc0();

    public kc0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(1, "\u7ea2\u70b9\u662f\u5426\u9650\u9891", null);
        aVar.a("USERINFO_FINDER_TEST_RED_DOT_FACTOR_INT_SYNC", ph5.c0.i(1, 1000000000), ph5.c0.i("\u9ed8\u8ba4", "\u65e0\u9650\u5236"));
        aVar.f316321p = "\u5e38\u7528";
        ArrayList arrayList = aVar.f316317i;
        if (arrayList == null || arrayList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderFakeConfig", "applyChosenDebugConfigFromAssist: please call bindDebugConfig first.", null);
        } else {
            com.tencent.mm.booter.s sVarB = com.tencent.mm.booter.s.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
            if (sVarB == null) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderFakeConfig", "Fail to get debugger, skip apply chosen item from assist key %s", ".com.tencent.mm.debug.finder.reddot.notimelimit");
            } else {
                Integer numC = sVarB.c(".com.tencent.mm.debug.finder.reddot.notimelimit");
                if (numC == null || numC.intValue() < 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderFakeConfig", "Assist does not specify value with key %s", ".com.tencent.mm.debug.finder.reddot.notimelimit");
                } else {
                    int iIntValue = numC.intValue();
                    ArrayList arrayList2 = aVar.f316317i;
                    kotlin.jvm.internal.o.d(arrayList2);
                    if (iIntValue >= arrayList2.size()) {
                        com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderFakeConfig", "Bad value %s from assist specified with key %s", numC, ".com.tencent.mm.debug.finder.reddot.notimelimit");
                    } else {
                        aVar.f316325e = numC.intValue();
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFakeConfig", "Chosen item of debug config %s was override by assist with key %s", aVar.f316316h, ".com.tencent.mm.debug.finder.reddot.notimelimit");
                    }
                }
            }
        }
        return aVar;
    }
}
