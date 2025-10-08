package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes.dex */
public abstract class ff {
    public static final String a(String filePath, String str, String str2) {
        String str3;
        kotlin.jvm.internal.o.g(filePath, "filePath");
        if (str2 == null || str2.length() == 0) {
            StringBuilder sb6 = new StringBuilder();
            com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(filePath);
            String str4 = z7VarA.f199965f;
            if (str4 != null) {
                String strK = com.tencent.mm.vfs.e8.k(str4, false, false);
                if (!str4.equals(strK)) {
                    z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            String strSubstring = z7VarA.f199965f;
            int iLastIndexOf = strSubstring.lastIndexOf("/");
            if (iLastIndexOf >= 0) {
                strSubstring = strSubstring.substring(iLastIndexOf + 1);
            }
            sb6.append(strSubstring);
            if (str == null || str.length() == 0) {
                str3 = "";
            } else {
                str3 = "." + str;
            }
            sb6.append(str3);
            str2 = sb6.toString();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.SendVideoCommons", "parseFileName, fileName: " + str2, null);
        return str2;
    }
}
