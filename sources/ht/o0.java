package ht;

import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import dw0.w0;
import dw0.x0;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import jt.c1;
import jt.d1;

@cv4.b
/* loaded from: classes7.dex */
public final class o0 extends bv4.w implements c1, d1 {

    /* renamed from: d */
    public final String f264746d = "MicroMsg.VoiceLogicService";

    public String aa(v55.p pVar, String str, String str2, boolean z16, boolean z17, PString pOldVoicePath) throws NoSuchAlgorithmException {
        String str3;
        w0 w0VarJ;
        v55.p pVarE = pVar;
        kotlin.jvm.internal.o.g(pOldVoicePath, "pOldVoicePath");
        String strGa = str2 == null ? ga(pVarE, str, z16) : str2;
        pOldVoicePath.value = strGa;
        if (str == null || (!(pVarE == null || x8.K0(pVarE.f378950a) || (pVarE.f378951b <= 0 && pVarE.f378952c == 0)) || (w0VarJ = x0.j(str)) == null || x8.K0(w0VarJ.f216756x))) {
            str3 = strGa;
        } else {
            long j16 = w0VarJ.f216737e;
            if (j16 <= 0) {
                long j17 = w0VarJ.f216745m;
                if (j17 > 0) {
                    pVarE = v55.p.f378948i.e(w0VarJ.f216756x, w0VarJ.f216745m, sn0.g0.U0.q(w0VarJ.f216756x, j17), pVarE != null ? pVarE.f378953d : 0L, pVarE != null ? pVarE.f378954e : null, v55.m.f378942o, v55.w.f378993u);
                    str3 = strGa;
                }
            }
            v55.o oVar = v55.p.f378948i;
            String str4 = w0VarJ.f216756x;
            long j18 = w0VarJ.f216745m;
            str3 = strGa;
            pVarE = oVar.e(str4, j18, j16, pVarE != null ? pVarE.f378953d : 0L, pVarE != null ? pVarE.f378954e : null, v55.m.f378942o, v55.w.f378993u);
        }
        if (pVarE == null || x8.K0(pVarE.f378950a) || (pVarE.f378951b <= 0 && pVarE.f378952c == 0)) {
            StringBuilder sb6 = new StringBuilder("getC2CAudioPath, error for msgInfo, id:");
            sb6.append(pVarE != null ? Long.valueOf(pVarE.f378951b) : null);
            sb6.append(", svrId: ");
            sb6.append(pVarE != null ? Long.valueOf(pVarE.f378952c) : null);
            sb6.append(" talker:");
            sb6.append(pVarE != null ? pVarE.f378950a : null);
            m2.e(this.f264746d, sb6.toString(), null);
            return str3;
        }
        if (!sn0.g0.U0.j()) {
            if (!z17) {
                String strF = v55.q.f(pVarE, null, null, false, 7, null);
                z7 z7VarA = z7.a(strF);
                String str5 = z7VarA.f199965f;
                if (str5 != null) {
                    String strK = e8.k(str5, false, false);
                    if (!str5.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
                    return strF;
                }
            }
            return str3;
        }
        if (z17 && v55.t.f378974a.b(pVarE) != 0) {
            return str3;
        }
        if (z17) {
            return v55.q.c(pVarE, null, true, 1, null);
        }
        String strF2 = v55.q.f(pVarE, null, null, false, 7, null);
        z7 z7VarA2 = z7.a(strF2);
        String str6 = z7VarA2.f199965f;
        if (str6 != null) {
            String strK2 = e8.k(str6, false, false);
            if (!str6.equals(strK2)) {
                z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        z2 z2VarO2 = a3.f199467a.o(z7VarA2, null);
        if (!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b)) {
            return strF2;
        }
        z7 z7VarA3 = z7.a(str3);
        String str7 = z7VarA3.f199965f;
        if (str7 != null) {
            String strK3 = e8.k(str7, false, false);
            if (!str7.equals(strK3)) {
                z7VarA3 = new z7(z7VarA3.f199963d, z7VarA3.f199964e, strK3, z7VarA3.f199966g, z7VarA3.f199967h);
            }
        }
        z2 z2VarO3 = a3.f199467a.o(z7VarA3, null);
        return z2VarO3.a() ? z2VarO3.f199952a.B(z2VarO3.f199953b) : false ? str3 : v55.q.c(pVarE, null, z16, 1, null);
    }

    public String da(i8 i8Var) {
        if (i8Var == null) {
            return "";
        }
        String strI0 = i8Var.I0();
        kotlin.jvm.internal.o.f(strI0, "getImgPath(...)");
        return strI0;
    }

    public dw0.j fa(i8 i8Var, String str) {
        dw0.j jVarH = x0.h(i8Var, str);
        kotlin.jvm.internal.o.f(jVarH, "getFileOp(...)");
        return jVarH;
    }

    public final String ga(v55.p pVar, String str, boolean z16) {
        if (x8.K0(str)) {
            if (pVar == null) {
                return "";
            }
            w0 w0VarX0 = dw0.r0.ga().x0(pVar.f378952c);
            if (w0VarX0 == null) {
                w0VarX0 = dw0.r0.ga().G0(pVar.f378950a, pVar.f378951b);
            }
            String str2 = w0VarX0 != null ? w0VarX0.f216734b : null;
            return str2 == null ? "" : str2;
        }
        if (str == null) {
            return "";
        }
        eo.j jVar = new eo.j();
        HashMap map = x0.f216760a;
        String strD = h1.d(q7.b("voice2") + "/", "msg_", str, ".amr", 2, z16);
        String str3 = "getAmrFullPath cost: " + jVar.a() + ' ' + strD + "beCreate: " + z16;
        String str4 = this.f264746d;
        m2.j(str4, str3, null);
        if (x8.K0(strD)) {
            return "";
        }
        if (z16) {
            kotlin.jvm.internal.o.d(strD);
        } else {
            z7 z7VarA = z7.a(strD);
            String str5 = z7VarA.f199965f;
            if (str5 != null) {
                String strK = e8.k(str5, false, false);
                if (!str5.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                Iterator it = q7.c().iterator();
                while (true) {
                    if (it.hasNext()) {
                        String strD2 = h1.d(vj0.b.D() + ((String) it.next()) + "/voice2/", "msg_", str, ".amr", 2, false);
                        if (w6.k(strD2)) {
                            w6.x(strD2, strD);
                            com.tencent.mm.vfs.c1.f(1);
                            m2.s(str4, "Found wrong moving file: " + strD2, null);
                            break;
                        }
                    } else {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(q7.b("voice") + "/");
                        sb6.append(str);
                        String string = sb6.toString();
                        z7 z7VarA2 = z7.a(string + ".amr");
                        String str6 = z7VarA2.f199965f;
                        if (str6 != null) {
                            String strK2 = e8.k(str6, false, false);
                            if (!str6.equals(strK2)) {
                                z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                            }
                        }
                        b3 b3Var = a3.f199467a;
                        z2 z2VarO2 = b3Var.o(z7VarA2, null);
                        if (!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b)) {
                            w6.x(string + ".amr", strD);
                        } else {
                            z7 z7VarA3 = z7.a(string);
                            String str7 = z7VarA3.f199965f;
                            if (str7 != null) {
                                String strK3 = e8.k(str7, false, false);
                                if (!str7.equals(strK3)) {
                                    z7VarA3 = new z7(z7VarA3.f199963d, z7VarA3.f199964e, strK3, z7VarA3.f199966g, z7VarA3.f199967h);
                                }
                            }
                            z2 z2VarO3 = b3Var.o(z7VarA3, null);
                            if (z2VarO3.a() ? z2VarO3.f199952a.B(z2VarO3.f199953b) : false) {
                                w6.x(string, strD);
                            }
                        }
                    }
                }
            }
        }
        return strD;
    }
}
