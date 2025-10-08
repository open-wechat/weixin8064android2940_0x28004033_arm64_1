package com.tencent.mm.booter;

import com.tencent.mars.smc.IDKey;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public abstract class f2 {

    /* renamed from: a, reason: collision with root package name */
    public static long f60448a = -1;

    public static void a() {
        if (f60448a < 0) {
            f60448a = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("fix_wrong_mig_report", 0).getLong("last_report", -1L);
        }
        if (f60448a < 0 || System.currentTimeMillis() - f60448a > 86400000) {
            int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_C2C_OTHER_ACCOUNT_WRONG_MIGRANT_INT_SYNC, 0);
            ArrayList arrayList = new ArrayList();
            if (iR > 0) {
                arrayList.add(new IDKey(1912, 100, 1));
            }
            if (iR == 1) {
                arrayList.add(new IDKey(1912, 101, 1));
            } else if (iR == 2) {
                arrayList.add(new IDKey(1912, 102, 1));
            } else if (iR == 3) {
                arrayList.add(new IDKey(1912, 103, 1));
            }
            arrayList.add(new IDKey(1912, 105, 1));
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.b(arrayList, true);
            if (iR != 0 && iR != 2) {
                fVar.c(21388, "@WrongMigration-scanAndRescue", 0, Integer.valueOf(iR), "", 0, 0, 0, 0, 0, 0, 0, 0, com.tencent.mm.sdk.platformtools.z.f182620e);
            }
            f60448a = System.currentTimeMillis();
            com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("fix_wrong_mig_report", 0).edit().putLong("last_report", f60448a).commit();
        }
    }
}
