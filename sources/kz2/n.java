package kz2;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import rd5.t0;

/* loaded from: classes.dex */
public abstract class n {
    public static void a(long j16, long j17, long j18, long j19, long j26) {
        ((t0) t0.f344539d).g(new m(j16, j17, j18, j19, j26));
    }

    public static String b(String str, String str2) {
        if (x8.K0(str2)) {
            return str;
        }
        if (x8.K0(str)) {
            return str2 + "\u0000";
        }
        if (str.endsWith("\u0000")) {
            str = str.replace("\u0000", "");
        }
        ArrayList arrayListP1 = x8.P1(str.split(","));
        if (arrayListP1 != null && arrayListP1.contains(str2)) {
            return str.concat("\u0000");
        }
        return str + "," + str2 + "\u0000";
    }

    public static String c(String str, String str2) {
        if (x8.K0(str2)) {
            return str;
        }
        if (x8.K0(str)) {
            return "";
        }
        if (str.endsWith("\u0000")) {
            str = str.replace("\u0000", "");
        }
        ArrayList arrayListP1 = x8.P1(str.split(","));
        if (!arrayListP1.contains(str2)) {
            return str;
        }
        arrayListP1.remove(str2);
        return d(arrayListP1);
    }

    public static String d(List list) {
        StringBuilder sb6 = new StringBuilder();
        if (list != null && list.size() > 0) {
            int size = list.size();
            for (int i16 = 0; i16 < size; i16++) {
                sb6.append((String) list.get(i16));
                if (i16 < size - 1) {
                    sb6.append(",");
                }
            }
            sb6.append("\u0000");
        }
        return sb6.toString();
    }
}
