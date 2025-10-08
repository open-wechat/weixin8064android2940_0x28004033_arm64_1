package nt0;

import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class q1 {
    public static boolean a(String str) {
        ArrayList arrayListP1;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1(str.split(","))) == null) {
            return false;
        }
        Iterator it = arrayListP1.iterator();
        while (it.hasNext()) {
            if (!com.tencent.mm.storage.d3.B4((String) it.next())) {
                return false;
            }
        }
        return true;
    }

    public static String b(com.tencent.mm.storage.d3 d3Var) {
        String strA;
        boolean z16 = false;
        if (d3Var != null && com.tencent.mm.storage.d3.d4(d3Var.h1()) && !com.tencent.mm.sdk.platformtools.x8.K0(d3Var.V0()) && "3552365301".equals(d3Var.V0())) {
            z16 = true;
        }
        if (z16 && (strA = vx0.g.a(d3Var)) != null) {
            return d3Var.l2() + strA;
        }
        return d3Var.l2();
    }

    public static void c(String str, List list, String str2, boolean z16, String str3) {
        d(str, list, str2, z16, str3, 2);
    }

    public static void d(String str, List list, String str2, boolean z16, String str3, int i16) {
        com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
        i8Var.G1(str);
        i8Var.setType(10000);
        i8Var.h1(System.currentTimeMillis());
        i8Var.C1(4);
        i8Var.p1(i16);
        StringBuffer stringBuffer = new StringBuffer();
        if (list != null) {
            String strS = w1.s();
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.b08);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str4 = (String) it.next();
                if (!str4.equals(strS)) {
                    com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str4, true);
                    if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
                        if (z16) {
                            stringBuffer.append("<a href=\"" + str3 + str4 + "\">" + str4 + "</a>" + string);
                        } else {
                            stringBuffer.append(str4 + string);
                        }
                    } else if (z16) {
                        stringBuffer.append("<a href=\"" + str3 + str4 + "\">" + b(d3VarN) + "</a>" + string);
                    } else {
                        stringBuffer.append(b(d3VarN) + string);
                    }
                }
            }
            if (stringBuffer.length() > 0) {
                stringBuffer.deleteCharAt(stringBuffer.lastIndexOf(string));
            }
        }
        i8Var.g1(str2.replace("%s", stringBuffer));
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List e(java.util.List r18) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nt0.q1.e(java.util.List):java.util.List");
    }
}
