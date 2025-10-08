package ib;

import android.text.TextUtils;
import android.util.Patterns;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class h {
    static {
        Pattern.compile("^(([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.){3}([01]?\\d\\d?|2[0-4]\\d|25[0-5])$");
    }

    public static String a(String str, String str2) throws NumberFormatException {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        if (Patterns.IP_ADDRESS.matcher(str).matches()) {
            return str + ":" + str2;
        }
        boolean zContains = str.contains("::");
        boolean z16 = false;
        if ((!zContains || str.indexOf("::") == str.lastIndexOf("::")) && ((!str.startsWith(":") || str.startsWith("::")) && (!str.endsWith(":") || str.endsWith("::")))) {
            String[] strArrSplit = str.split(":");
            if (zContains) {
                ArrayList arrayList = new ArrayList(Arrays.asList(strArrSplit));
                if (str.endsWith("::")) {
                    arrayList.add("");
                } else if (str.startsWith("::") && !arrayList.isEmpty()) {
                    arrayList.remove(0);
                }
                strArrSplit = (String[]) arrayList.toArray(new String[arrayList.size()]);
            }
            if (strArrSplit.length <= 8) {
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                while (true) {
                    if (i16 < strArrSplit.length) {
                        String str3 = strArrSplit[i16];
                        if (str3.length() == 0) {
                            i18++;
                            if (i18 > 1) {
                                break;
                            }
                            i17++;
                        } else if (i16 == strArrSplit.length - 1 && str3.contains(".")) {
                            if (!Patterns.IP_ADDRESS.matcher(str3).matches()) {
                                break;
                            }
                            i17 += 2;
                            i18 = 0;
                        } else {
                            if (str3.length() > 4) {
                                break;
                            }
                            try {
                                int i19 = Integer.parseInt(str3, 16);
                                if (i19 < 0 || i19 > 65535) {
                                    break;
                                }
                                i18 = 0;
                                i17++;
                            } catch (NumberFormatException unused) {
                            }
                        }
                        i16++;
                    } else if (i17 <= 8 && (i17 >= 8 || zContains)) {
                        z16 = true;
                    }
                }
            }
        }
        if (!z16) {
            return str;
        }
        return "[" + str + "]:" + str2;
    }
}
