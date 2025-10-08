package com.tencent.mm.vfs;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class l1 {
    public static Map a(Map map) {
        HashMap map2 = new HashMap(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null || (value instanceof String)) {
                map2.put(str, value);
            } else if (value instanceof String[]) {
                String[] strArr = (String[]) value;
                int length = strArr.length;
                if (length == 0) {
                    map2.put(str, null);
                } else if (length != 1) {
                    map2.put(str, value);
                } else {
                    map2.put(str, strArr[0]);
                }
            }
        }
        return map2;
    }
}
