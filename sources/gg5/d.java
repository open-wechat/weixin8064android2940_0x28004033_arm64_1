package gg5;

import com.tencent.xweb.util.BSpatch;

/* loaded from: classes6.dex */
public class d extends f0 {
    @Override // gg5.f0
    public int a(String str, String str2, String str3) {
        boolean z16;
        w3.f("BsPatchWrapper", "doBSPatch oldFile:" + str + ",patchFile:" + str2 + ",newFile:" + str3);
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.xweb.n1 n1Var = t0.f247072c;
        if (n1Var != null) {
            n1Var.b(577L, 14L, 1L);
        }
        if (str.equals(str3)) {
            str3 = str.concat(".temp");
            z16 = true;
        } else {
            z16 = false;
        }
        int iNativeDoPatch = new BSpatch().nativeDoPatch(str, str2, str3);
        if (iNativeDoPatch < 0) {
            w3.f("BsPatchWrapper", "doBSPatch failed, ret = " + iNativeDoPatch + ", isSamePath = " + z16 + ", newFile = " + str3);
            com.tencent.xweb.n1 n1Var2 = t0.f247072c;
            if (n1Var2 != null) {
                n1Var2.b(577L, 15L, 1L);
            }
            String strC = y.c(str);
            String strC2 = y.c(str2);
            String strC3 = y.c(str3);
            StringBuilder sb6 = new StringBuilder("doBSPatch failed, oldFileMD5 = ");
            if (strC == null) {
                strC = "";
            }
            sb6.append(strC);
            sb6.append(", patchFileMD5 = ");
            if (strC2 == null) {
                strC2 = "";
            }
            sb6.append(strC2);
            sb6.append(", newFileMD5 = ");
            if (strC3 == null) {
                strC3 = "";
            }
            sb6.append(strC3);
            w3.f("BsPatchWrapper", sb6.toString());
        } else {
            w3.f("BsPatchWrapper", "doBSPatch successful");
            if (z16) {
                if (!v.d(str3, str)) {
                    w3.c("BsPatchWrapper", "doBSPatch same path, copy failed");
                    return -1;
                }
                v.i(str3);
            }
            t0.f(System.currentTimeMillis() - jCurrentTimeMillis);
        }
        return iNativeDoPatch;
    }
}
