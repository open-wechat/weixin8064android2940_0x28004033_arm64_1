package com.tencent.mm.sdk.platformtools;

/* loaded from: classes.dex */
public abstract class h1 {
    public static String a(String str, String str2, String str3, String str4, String str5, int i16, boolean z16) {
        String str6 = str + str3 + str4 + str5;
        String strD = d(str2, str3, str4, str5, i16, z16);
        if (x8.K0(str6) || x8.K0(strD)) {
            return null;
        }
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(strD);
        String str7 = z7VarA.f199965f;
        if (str7 != null) {
            String strK = com.tencent.mm.vfs.e8.k(str7, false, false);
            if (!str7.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z7 z7VarA2 = com.tencent.mm.vfs.z7.a(str6);
        String str8 = z7VarA2.f199965f;
        if (str8 != null) {
            String strK2 = com.tencent.mm.vfs.e8.k(str8, false, false);
            if (!str8.equals(strK2)) {
                z7VarA2 = new com.tencent.mm.vfs.z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
            return strD;
        }
        com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
        if (!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b)) {
            k1.a(str6, strD, false);
        }
        return strD;
    }

    public static String b(String str) {
        if (x8.K0(str) || str.length() <= 4) {
            return null;
        }
        return str.substring(0, 2) + "/" + str.substring(2, 4) + "/";
    }

    public static String c(String str, String str2, String str3, String str4, int i16) {
        return d(str, str2, str3, str4, i16, true);
    }

    public static String d(String str, String str2, String str3, String str4, int i16, boolean z16) {
        if (x8.K0(str) || !str.endsWith("/")) {
            return null;
        }
        String strB = i16 == 1 ? b(str3) : i16 == 2 ? x8.K0(str3) ? null : b(rj.k.g(str3.getBytes())) : "";
        if (x8.K0(strB)) {
            return null;
        }
        String str5 = str + strB;
        if (z16) {
            com.tencent.mm.vfs.w6.v(str5);
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str5);
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        sb6.append(str3);
        if (str4 == null) {
            str4 = "";
        }
        sb6.append(str4);
        return sb6.toString();
    }
}
