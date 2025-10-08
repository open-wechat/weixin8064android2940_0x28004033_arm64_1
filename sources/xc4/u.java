package xc4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;

/* loaded from: classes.dex */
public abstract class u {
    public static String a(String str, boolean z16) {
        String str2;
        String str3 = z2.f184811a;
        m2.j("MicroMsg.VoicePrintLogic", "dbCachePath " + str3, null);
        if (str3.endsWith("/")) {
            str2 = str3 + str;
        } else {
            str2 = str3 + "/" + str;
        }
        m2.j("MicroMsg.VoicePrintLogic", "genpath " + str2, null);
        if (x8.K0(str2)) {
            return null;
        }
        if (z16) {
            return str2;
        }
        z7 z7VarA = z7.a(str2);
        String str4 = z7VarA.f199965f;
        if (str4 != null) {
            String strK = e8.k(str4, false, false);
            if (!str4.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            z2VarO.f199952a.B(z2VarO.f199953b);
        }
        return str2;
    }
}
