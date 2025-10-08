package com.tencent.mm.ui;

/* loaded from: classes4.dex */
public abstract class vf {
    public static String a(String str) {
        String strC;
        if (str == null || str.length() <= 4) {
            return str;
        }
        String strConcat = "";
        if (str.startsWith("+") && (strC = com.tencent.mm.sdk.platformtools.g5.c((str = str.replace("+", "")))) != null) {
            str = str.substring(strC.length());
            strConcat = "+".concat(strC);
        }
        int length = str.length() - 2;
        int i16 = str.length() < 10 ? 1 : 2;
        StringBuilder sb6 = new StringBuilder();
        for (int i17 = 0; i17 < str.length(); i17++) {
            char cCharAt = str.charAt(i17);
            if (i17 <= i16 || i17 >= length) {
                sb6.append(cCharAt);
            } else {
                sb6.append('*');
            }
        }
        return strConcat + sb6.toString();
    }
}
