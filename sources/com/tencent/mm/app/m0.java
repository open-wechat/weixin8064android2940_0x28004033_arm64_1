package com.tencent.mm.app;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class m0 {
    public static String a(String str) {
        String[] strArrSplit = str.split("\n");
        StringBuilder sb6 = new StringBuilder();
        for (int i16 = 0; i16 < Math.min(strArrSplit.length, 30); i16++) {
            if (strArrSplit[i16].trim().replaceAll("\t", "").startsWith("at ")) {
                sb6.append(strArrSplit[i16].replaceAll("at ", "").trim());
            }
        }
        String strA = com.tencent.mm.sdk.platformtools.z2.a(sb6.toString().trim().replaceAll("\\([^\\(\\)]+\\)", ""));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CrashMD5Helper", "calculate hash md5: %s", strA);
        return strA;
    }

    public static List b() {
        List listB = com.tencent.mm.sdk.platformtools.f2.b(com.tencent.mm.sdk.platformtools.r4.H("MMKVName_CrashMD5Helper").getString("MMKVKey_CrashMD5", "").split(","));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CrashMD5Helper", "getRecentCrashMd5 md5: %s", com.tencent.mm.sdk.platformtools.f2.a(listB, ","));
        return listB;
    }

    public static void c(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CrashMD5Helper", "recordCrashMd5 md5: %s", str);
        ArrayList arrayList = (ArrayList) b();
        arrayList.remove(str);
        arrayList.add(0, str);
        List listSubList = arrayList.subList(0, Math.min(arrayList.size(), 3));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CrashMD5Helper", "writeMd5String md5s: %s", com.tencent.mm.sdk.platformtools.f2.a(listSubList, ","));
        com.tencent.mm.sdk.platformtools.r4.H("MMKVName_CrashMD5Helper").putString("MMKVKey_CrashMD5", com.tencent.mm.sdk.platformtools.f2.a(listSubList, ","));
    }
}
