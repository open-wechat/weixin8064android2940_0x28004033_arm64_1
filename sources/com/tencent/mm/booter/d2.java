package com.tencent.mm.booter;

import com.tencent.mars.smc.IDKey;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public abstract class d2 {

    /* renamed from: a, reason: collision with root package name */
    public static long f60414a = -1;

    public static void a() {
        if (f60414a < 0) {
            f60414a = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("c2c_migration_report", 0).getLong("last_report", -1L);
        }
        if (f60414a < 0 || System.currentTimeMillis() - f60414a > 86400000) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new IDKey(1944, 0, 1));
            arrayList.add(new IDKey(1944, 1, 1));
            ql3.f.INSTANCE.b(arrayList, true);
            f60414a = System.currentTimeMillis();
            com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("c2c_migration_report", 0).edit().putLong("last_report", f60414a).commit();
        }
    }
}
