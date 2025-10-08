package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public abstract class u1 {
    public static void a(String str) {
        String[] strArrSplit;
        if (x8.K0(str)) {
            return;
        }
        String strB = b();
        StringBuilder sb6 = new StringBuilder();
        if (!x8.K0(strB) && (strArrSplit = strB.split(",")) != null) {
            int i16 = 0;
            for (int i17 = 0; i17 < strArrSplit.length; i17++) {
                if (!str.equals(strArrSplit[i17])) {
                    sb6.append(strArrSplit[i17]);
                    sb6.append(",");
                    i16++;
                    if (i16 >= 4) {
                        break;
                    }
                }
            }
        }
        sb6.insert(0, ",");
        sb6.insert(0, str);
        sb6.deleteCharAt(sb6.length() - 1);
        rg0.j1.i();
        rg0.j1.u().d().w(327733, sb6.toString());
        rg0.j1.i();
        rg0.j1.u().d().i(true);
    }

    public static String b() {
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().l(327733, null);
        boolean z16 = x8.f182599a;
        return str == null ? "" : str;
    }
}
