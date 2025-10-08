package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class e0 {

    /* renamed from: a */
    public int f166383a = 0;

    /* renamed from: b */
    public int f166384b = 0;

    public static String a(Map map) {
        StringBuilder sb6 = new StringBuilder();
        if (map != null) {
            try {
                if (map.size() > 0) {
                    sb6.append("<voiptenmin>");
                    for (Map.Entry entry : map.entrySet()) {
                        Object key = entry.getKey();
                        e0 e0Var = (e0) entry.getValue();
                        sb6.append("<" + key);
                        sb6.append(" hitcount = \"");
                        sb6.append(e0Var.f166383a);
                        sb6.append("\"");
                        sb6.append(" sendcount = \"");
                        sb6.append(e0Var.f166384b);
                        sb6.append("\"");
                        sb6.append("/>");
                    }
                    sb6.append("</voiptenmin>");
                }
            } catch (Exception e16) {
                boolean z16 = x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("PostTaskTenMinutesLogicState", "exception:%s", c4.c(e16));
                return null;
            }
        }
        return sb6.toString();
    }

    public static Map b(String str) {
        HashMap map = null;
        if (str == null) {
            return null;
        }
        try {
            Map mapC = da.c(str, "voiptenmin", null);
            if (mapC == null || mapC.size() <= 0) {
                return null;
            }
            HashMap map2 = new HashMap();
            try {
                for (Map.Entry entry : mapC.entrySet()) {
                    String str2 = (String) entry.getKey();
                    if (str2 == null) {
                        break;
                    }
                    String[] strArrSplit = str2.split("\\.");
                    int length = strArrSplit.length;
                    if (strArrSplit.length >= 4) {
                        e0 e0Var = map2.containsKey(strArrSplit[2]) ? (e0) map2.get(strArrSplit[2]) : new e0();
                        if (str2.contains("hitcount")) {
                            e0Var.f166383a = x8.O((String) entry.getValue(), 0);
                        } else if (str2.contains("sendcount")) {
                            e0Var.f166384b = x8.O((String) entry.getValue(), 0);
                        }
                        e0Var.getClass();
                        map2.put(strArrSplit[2], e0Var);
                    }
                }
                return map2;
            } catch (Exception e16) {
                e = e16;
                map = map2;
                boolean z16 = x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("PostTaskTenMinutesLogicState", "exception:%s", c4.c(e));
                return map;
            }
        } catch (Exception e17) {
            e = e17;
        }
    }
}
