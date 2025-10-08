package vz1;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import wq4.a96;
import wq4.al0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class l2 implements p3 {

    /* renamed from: a */
    public boolean f387377a = true;

    /* renamed from: b */
    public boolean f387378b = true;

    /* JADX WARN: Removed duplicated region for block: B:114:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(vz1.d2 r9) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vz1.l2.a(vz1.d2):boolean");
    }

    public boolean b(zk0 zk0Var) {
        al0 al0Var;
        a96 a96Var;
        if (zk0Var == null) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSendFilter", "filter [FavDataItem] dataType = " + zk0Var.I, null);
        int i16 = zk0Var.I;
        if (i16 != 2) {
            if (i16 == 3) {
                return true;
            }
            if (i16 == 4) {
                z7 z7VarA = z7.a(o1.x(zk0Var));
                String str = z7VarA.f199965f;
                if (str != null) {
                    String strK = e8.k(str, false, false);
                    if (!str.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                    return false;
                }
                return x8.K0(zk0Var.A);
            }
            if (i16 != 7) {
                if (i16 != 8) {
                    if (i16 == 15) {
                        if (x8.D1(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SIGHTCannotTransmitForFav"), 0) != 0) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSendFilter", "can not retransmit short video", null);
                            return true;
                        }
                        z7 z7VarA2 = z7.a(o1.x(zk0Var));
                        String str2 = z7VarA2.f199965f;
                        if (str2 != null) {
                            String strK2 = e8.k(str2, false, false);
                            if (!str2.equals(strK2)) {
                                z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                            }
                        }
                        com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
                        return !(!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b));
                    }
                    if (i16 != 29 && i16 != 32) {
                        if (i16 != 33 || (al0Var = zk0Var.A1) == null || (a96Var = al0Var.G) == null) {
                            return false;
                        }
                        return x8.K0(a96Var.f394558e);
                    }
                }
            }
            return x8.K0(zk0Var.A) && x8.K0(zk0Var.C) && x8.K0(zk0Var.E);
        }
        z7 z7VarA3 = z7.a(o1.x(zk0Var));
        String str3 = z7VarA3.f199965f;
        if (str3 != null) {
            String strK3 = e8.k(str3, false, false);
            if (!str3.equals(strK3)) {
                z7VarA3 = new z7(z7VarA3.f199963d, z7VarA3.f199964e, strK3, z7VarA3.f199966g, z7VarA3.f199967h);
            }
        }
        StringBuilder sb6 = new StringBuilder("[filter Data] IMG & FILE, dataFile path = ");
        sb6.append(o1.x(zk0Var));
        sb6.append(", exists = ");
        com.tencent.mm.vfs.z2 z2VarO3 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA3, null);
        sb6.append(!z2VarO3.a() ? false : z2VarO3.f199952a.B(z2VarO3.f199953b));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSendFilter", sb6.toString(), null);
        return !(com.tencent.mm.vfs.a3.f199467a.o(z7VarA3, z2VarO3).a() ? r13.f199952a.B(r13.f199953b) : false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:425:0x00fd A[EXC_TOP_SPLITTER, PHI: r2 r4
  0x00fd: PHI (r2v64 java.io.InputStream) = (r2v63 java.io.InputStream), (r2v68 java.io.InputStream) binds: [B:283:0x010c, B:273:0x00fb] A[DONT_GENERATE, DONT_INLINE]
  0x00fd: PHI (r4v10 java.lang.String) = (r4v17 java.lang.String), (r4v14 java.lang.String) binds: [B:283:0x010c, B:273:0x00fb] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(zz.v r17) {
        /*
            Method dump skipped, instructions count: 862
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vz1.l2.c(zz.v):boolean");
    }
}
