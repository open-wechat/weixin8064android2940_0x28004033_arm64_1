package com.tencent.mm.plugin.appbrand.utils;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public abstract class w2 {

    /* renamed from: a */
    public static final String[][] f85349a = {new String[]{"\\", "\\\\"}, new String[]{"'", "\\'"}, new String[]{"\"", "\\\""}, new String[]{"\n", "\\n"}, new String[]{"\t", "\\t"}, new String[]{"\b", "\\b"}, new String[]{"\f", "\\f"}, new String[]{"\r", "\\r"}, new String[]{"\u2028", "\\u2028"}, new String[]{"\u2029", "\\u2029"}};

    public static String a(String str) {
        if (x8.K0(str)) {
            return str;
        }
        String[][] strArr = f85349a;
        for (int i16 = 0; i16 < 10; i16++) {
            String[] strArr2 = strArr[i16];
            str = str.replace(strArr2[0], strArr2[1]);
        }
        return str;
    }
}
