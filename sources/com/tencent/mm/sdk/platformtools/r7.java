package com.tencent.mm.sdk.platformtools;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class r7 {
    public static Map a(String str) {
        if (str == null || !str.startsWith("~SEMI_XML~")) {
            return null;
        }
        String strSubstring = str.substring(10);
        HashMap map = new HashMap();
        int length = strSubstring.length() - 4;
        int iCharAt = 0;
        while (iCharAt < length) {
            int i16 = iCharAt + 1;
            try {
                int i17 = i16 + 1;
                int iCharAt2 = (strSubstring.charAt(iCharAt) << 16) + strSubstring.charAt(i16) + i17;
                String strSubstring2 = strSubstring.substring(i17, iCharAt2);
                int i18 = iCharAt2 + 1;
                int i19 = i18 + 1;
                iCharAt = (strSubstring.charAt(iCharAt2) << 16) + strSubstring.charAt(i18) + i19;
                map.put(strSubstring2, strSubstring.substring(i19, iCharAt));
            } catch (Exception e16) {
                m2.n("MicroMsg.SemiXml", e16, "", new Object[0]);
            }
        }
        return map;
    }

    public static String b(Map map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder("~SEMI_XML~");
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str2 != null) {
                int length = str.length();
                int length2 = str2.length();
                sb6.append((char) (length >> 16));
                sb6.append((char) length);
                sb6.append(str);
                sb6.append((char) (length2 >> 16));
                sb6.append((char) length2);
                sb6.append(str2);
            }
        }
        return sb6.toString();
    }
}
