package gg5;

import android.text.TextUtils;
import java.util.Calendar;

/* loaded from: classes6.dex */
public abstract class b0 {
    public static double a() {
        Calendar calendar = Calendar.getInstance();
        return calendar.get(11) + (calendar.get(12) / 60.0d);
    }

    public static double b(String str) {
        String[] strArrSplit;
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(":")) != null && strArrSplit.length != 0) {
            a0 a0VarD = d(strArrSplit[0]);
            if (!a0VarD.f246893a) {
                return -1.0d;
            }
            double dA = a0VarD.a();
            if (strArrSplit.length == 2) {
                int iB = e(strArrSplit[1]).b();
                if (iB < 0 || iB >= 60) {
                    return -1.0d;
                }
                dA += (iB * 1.0d) / 60.0d;
            }
            if (dA >= 0.0d && dA <= 24.0d) {
                return dA;
            }
        }
        return -1.0d;
    }

    public static long c() {
        Calendar calendar = Calendar.getInstance();
        return ((24 - calendar.get(11)) * 3600000) - (calendar.get(12) * 60000);
    }

    public static a0 d(String str) {
        a0 a0Var = new a0();
        try {
            a0Var.f246894b = Double.valueOf(Double.parseDouble(str));
            a0Var.f246893a = true;
        } catch (Throwable th6) {
            w3.d("NumberUtil", "safeParseDouble error", th6);
        }
        return a0Var;
    }

    public static a0 e(String str) {
        a0 a0Var = new a0();
        if (str == null) {
            return a0Var;
        }
        try {
            String strTrim = str.trim();
            while (strTrim.startsWith("0") && strTrim.length() > 1) {
                strTrim = strTrim.substring(1);
            }
            a0Var.f246894b = Integer.valueOf(Integer.parseInt(strTrim));
            a0Var.f246893a = true;
        } catch (Throwable th6) {
            w3.d("NumberUtil", "safeParseInt error", th6);
        }
        return a0Var;
    }
}
