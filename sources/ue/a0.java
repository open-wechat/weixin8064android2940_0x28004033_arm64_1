package ue;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class a0 {
    public static String a(String str) {
        int iIndexOf;
        return (!TextUtils.isEmpty(str) && (iIndexOf = str.indexOf(63)) >= 0) ? str.substring(0, iIndexOf) : str;
    }

    public static String b(String str) {
        int iIndexOf;
        if (TextUtils.isEmpty(str) || (iIndexOf = str.indexOf(63)) < 0) {
            return "";
        }
        int i16 = iIndexOf + 1;
        int iLastIndexOf = str.lastIndexOf(38);
        int iLastIndexOf2 = str.lastIndexOf(35);
        if (iLastIndexOf2 >= 0 && iLastIndexOf2 > iLastIndexOf && i16 <= iLastIndexOf2) {
            return str.substring(i16, iLastIndexOf2);
        }
        return str.substring(i16, str.length());
    }

    public static Map c(String str) {
        HashMap map = new HashMap();
        String strB = b(str);
        if (TextUtils.isEmpty(strB)) {
            return map;
        }
        int length = strB.length();
        int i16 = 0;
        while (true) {
            int iIndexOf = strB.indexOf(38, i16);
            int i17 = iIndexOf != -1 ? iIndexOf : length;
            int iIndexOf2 = strB.indexOf(61, i16);
            if (iIndexOf2 > i17 || iIndexOf2 == -1) {
                iIndexOf2 = i17;
            }
            map.put(Uri.decode(strB.substring(i16, iIndexOf2)), iIndexOf2 == i17 ? "" : strB.substring(iIndexOf2 + 1, i17));
            if (iIndexOf == -1) {
                return map;
            }
            i16 = iIndexOf + 1;
        }
    }

    public static boolean d(String str, String str2) {
        return str != null && str2 != null && str.length() >= 0 && str2.length() >= 0 && str2.length() <= str.length() && str2.equalsIgnoreCase(str.substring(0, str2.length()));
    }
}
