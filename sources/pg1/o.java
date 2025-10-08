package pg1;

import com.tencent.mm.sdk.platformtools.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.f2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;

/* loaded from: classes7.dex */
public abstract class o {
    public static int a(String str) {
        if (str == null || str.length() <= 0) {
            return -1;
        }
        int iIndexOf = str.indexOf(58);
        if (iIndexOf == -1 || !str.substring(0, iIndexOf).contains("<")) {
            return iIndexOf;
        }
        return -1;
    }

    public static String b(String str) {
        n nVarH = k.g().h();
        if (nVarH.f327022o == 0) {
            throw new nt0.c();
        }
        String strC = h1.c(nVarH.f327023p + "voice2/", "msg_", str, ".amr", 2);
        if (x8.K0(strC)) {
            return null;
        }
        z7 z7VarA = z7.a(strC);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
            return strC;
        }
        StringBuilder sb6 = new StringBuilder();
        n nVarH2 = k.g().h();
        if (nVarH2.f327022o == 0) {
            throw new nt0.c();
        }
        sb6.append(nVarH2.f327023p + "voice/");
        sb6.append(str);
        String string = sb6.toString();
        z7 z7VarA2 = z7.a(string + ".amr");
        String str3 = z7VarA2.f199965f;
        if (str3 != null) {
            String strK2 = e8.k(str3, false, false);
            if (!str3.equals(strK2)) {
                z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        z2 z2VarO2 = a3.f199467a.o(z7VarA2, null);
        if (!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b)) {
            w6.x(string + ".amr", strC);
        } else {
            z7 z7VarA3 = z7.a(string);
            String str4 = z7VarA3.f199965f;
            if (str4 != null) {
                String strK3 = e8.k(str4, false, false);
                if (!str4.equals(strK3)) {
                    z7VarA3 = new z7(z7VarA3.f199963d, z7VarA3.f199964e, strK3, z7VarA3.f199966g, z7VarA3.f199967h);
                }
            }
            z2 z2VarO3 = a3.f199467a.o(z7VarA3, null);
            if (z2VarO3.a() ? z2VarO3.f199952a.B(z2VarO3.f199953b) : false) {
                w6.x(string, strC);
            }
        }
        return strC;
    }

    public static long c(i8 i8Var) {
        n nVarH = k.g().h();
        if (nVarH.f327022o == 0) {
            throw new nt0.c();
        }
        d3 d3VarN = ((o3) nVarH.f327009b).n(i8Var.V0(), true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
            if (!x8.K0(i8Var.V0())) {
                d dVarF = k.g().f();
                dVarF.f326986b.post(new a(dVarF, 2, i8Var.V0()));
                n nVarH2 = k.g().h();
                if (nVarH2.f327022o == 0) {
                    throw new nt0.c();
                }
                ((o3) nVarH2.f327009b).h0(new d3(i8Var.V0()));
            } else if (i8Var.V0().endsWith("@chatroom")) {
                n nVarH3 = k.g().h();
                if (nVarH3.f327022o == 0) {
                    throw new nt0.c();
                }
                if (((f2) nVarH3.f327016i).d1(i8Var.V0()) == null) {
                    d dVarF2 = k.g().f();
                    dVarF2.f326986b.post(new a(dVarF2, 2, i8Var.V0()));
                }
            }
        }
        long jKa = ((k8) k.g().h().g()).Ka(i8Var);
        if (jKa < 0) {
            m2.e("MicroMsg.BakOldTempStorageLogic", "insertMsgWithContact faile: type:%d, talker:%s", Integer.valueOf(i8Var.getType()), i8Var.V0());
        }
        return jKa;
    }

    public static boolean d(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return str.endsWith("@chatroom");
    }
}
