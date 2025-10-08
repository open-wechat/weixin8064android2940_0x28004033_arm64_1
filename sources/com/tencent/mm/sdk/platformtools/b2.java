package com.tencent.mm.sdk.platformtools;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class b2 {
    public static Map a(String str) {
        String[] strArrSplit;
        if (str == null || str.length() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str2 : str.split("\n")) {
            if (str2 != null && str2.length() > 0 && (strArrSplit = str2.trim().split("=", 2)) != null && strArrSplit.length >= 2) {
                String str3 = strArrSplit[0];
                String str4 = strArrSplit[1];
                if (str3 != null && str3.length() > 0 && str3.matches("^[a-zA-Z0-9_.]*")) {
                    map.put(str3, str4);
                }
            }
        }
        return map;
    }
}
