package gg5;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public abstract class q0 {
    public static String a(String str) {
        String[] strArrSplit;
        p0 p0VarB;
        double dA = b0.a();
        for (String str2 : TextUtils.split(str, "]")) {
            if (!TextUtils.isEmpty(str2)) {
                String strTrim = str2.trim();
                boolean z16 = true;
                if (strTrim.startsWith(";")) {
                    strTrim = strTrim.substring(1);
                }
                int iIndexOf = strTrim.indexOf(91);
                String strSubstring = strTrim.substring(0, iIndexOf);
                String strSubstring2 = strTrim.substring(iIndexOf + 1);
                ArrayList arrayList = new ArrayList();
                if (!TextUtils.isEmpty(strSubstring2) && (strArrSplit = strSubstring2.split(";")) != null && strArrSplit.length != 0) {
                    for (String str3 : strArrSplit) {
                        if (!TextUtils.isEmpty(str3) && (p0VarB = p0.b(str3)) != null) {
                            arrayList.add(p0VarB);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    p0 p0Var = (p0) it.next();
                    if (p0Var.f247051a <= dA && p0Var.f247052b >= dA) {
                        if (u3.c() >= p0Var.a(dA) * 10000.0d) {
                            break;
                        }
                    }
                }
                z16 = false;
                if (z16) {
                    return strSubstring;
                }
            }
        }
        return "";
    }
}
