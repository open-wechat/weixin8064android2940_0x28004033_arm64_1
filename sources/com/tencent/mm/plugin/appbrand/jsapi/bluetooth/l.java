package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mars.smc.IDKey;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public abstract class l {
    public static void a(int i16) {
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(762L, i16, 1L, false);
    }

    public static void b(int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        IDKey iDKey = new IDKey();
        iDKey.SetID(762);
        iDKey.SetKey(i16);
        iDKey.SetValue(1L);
        arrayList.add(iDKey);
        IDKey iDKey2 = new IDKey();
        iDKey2.SetID(762);
        iDKey2.SetKey(i17);
        iDKey2.SetValue(1L);
        arrayList.add(iDKey2);
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList, true, false);
    }
}
