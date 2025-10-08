package com.tencent.mm.plugin.appbrand.media.record;

import com.tencent.mars.smc.IDKey;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public abstract class m0 {

    /* renamed from: a, reason: collision with root package name */
    public static l0 f80886a = new k0();

    public static void a(int i16) {
        f80886a.idkeyStat(689L, j0.a(i16), 1L, true);
    }

    public static void b(int i16) {
        ArrayList arrayList = new ArrayList();
        IDKey iDKey = new IDKey();
        iDKey.SetID(689);
        iDKey.SetKey(1);
        iDKey.SetValue(1L);
        IDKey iDKey2 = new IDKey();
        iDKey2.SetID(689);
        iDKey2.SetKey(j0.a(i16));
        iDKey2.SetValue(1L);
        arrayList.add(iDKey);
        arrayList.add(iDKey2);
        f80886a.b(arrayList, true);
    }

    public static void c() {
        f80886a.idkeyStat(689L, 0L, 1L, true);
    }
}
