package v55;

import com.tencent.mm.vfs.w6;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes7.dex */
public abstract class q {
    public static final String a(p pVar, boolean z16) {
        kotlin.jvm.internal.o.g(pVar, "<this>");
        long j16 = pVar.f378952c;
        boolean z17 = j16 == 0;
        if (z17) {
            j16 = pVar.f378951b;
        }
        long j17 = j16;
        t tVar = t.f378974a;
        m mVar = pVar.f378955f;
        String str = pVar.f378950a;
        if (str == null) {
            str = "";
        }
        return tVar.f(mVar, str, j17, (16 & 8) != 0 ? false : z17, (16 & 16) != 0 ? false : false, (16 & 32) != 0 ? false : z16);
    }

    public static final String b(p pVar, String str, boolean z16) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(pVar, "<this>");
        t tVar = t.f378974a;
        m mVar = pVar.f378955f;
        w wVar = pVar.f378956g;
        String str2 = pVar.f378950a;
        String strM = tVar.m(mVar, wVar, str2 == null ? "" : str2, false, pVar.f378952c, str, true, z16);
        if (w6.k(strM)) {
            return strM;
        }
        long j16 = pVar.f378952c;
        if (j16 != 0) {
            return t.o(tVar, pVar.f378955f, pVar.f378956g, str2 == null ? "" : str2, false, j16, str, false, z16, 64, null);
        }
        return t.o(tVar, pVar.f378955f, pVar.f378956g, pVar.f378950a, true, pVar.f378951b, str, false, z16, 64, null);
    }

    public static /* synthetic */ String c(p pVar, String str, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = null;
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        return b(pVar, str, z16);
    }

    public static final String d(p pVar, boolean z16) {
        kotlin.jvm.internal.o.g(pVar, "<this>");
        t tVar = t.f378974a;
        m mVar = pVar.f378955f;
        String str = pVar.f378950a;
        if (str == null) {
            str = "";
        }
        return tVar.f(mVar, str, pVar.f378951b, (16 & 8) != 0 ? false : true, (16 & 16) != 0 ? false : false, (16 & 32) != 0 ? false : z16);
    }

    public static String e(p pVar, Boolean bool, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            bool = Boolean.TRUE;
        }
        Boolean bool2 = bool;
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        boolean z17 = z16;
        kotlin.jvm.internal.o.g(pVar, "<this>");
        String strF = f(pVar, null, bool2, z17, 1, null);
        if (w6.k(strF)) {
            return strF;
        }
        m mVar = m.f378936f;
        m mVar2 = pVar.f378955f;
        return mVar == mVar2 ? ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ma(pVar, null, null, z17, z17) : m.f378937g == mVar2 ? ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).hb(pVar, z17) : m.f378938h == mVar2 ? ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).sa(pVar) : m.f378939i != mVar2 ? m.f378940m == mVar2 ? f(pVar, null, null, false, 7, null) : m.f378941n == mVar2 ? ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).ma(pVar) : m.f378942o == mVar2 ? ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Db(pVar, pVar.f378954e, true, z17) : strF : strF;
    }

    public static String f(p pVar, String str, Boolean bool, boolean z16, int i16, Object obj) throws NoSuchAlgorithmException {
        String str2;
        String strO;
        String str3 = (i16 & 1) != 0 ? null : str;
        Boolean bool2 = (i16 & 2) != 0 ? Boolean.FALSE : bool;
        boolean z17 = (i16 & 4) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(pVar, "<this>");
        long j16 = pVar.f378952c;
        String str4 = pVar.f378950a;
        if (j16 != 0) {
            str2 = str4;
            strO = t.o(t.f378974a, pVar.f378955f, pVar.f378956g, str4 == null ? "" : str4, false, j16, str3, z17, false, 128, null);
        } else {
            str2 = str4;
            strO = "";
        }
        if (w6.k(strO)) {
            return strO;
        }
        if (kotlin.jvm.internal.o.b(bool2, Boolean.TRUE)) {
            long j17 = pVar.f378952c;
            if (j17 != 0) {
                String strM = t.f378974a.m(pVar.f378955f, pVar.f378956g, str2 == null ? "" : str2, false, j17, str3, true, z17);
                if (w6.k(strM)) {
                    return strM;
                }
            }
        }
        return t.o(t.f378974a, pVar.f378955f, pVar.f378956g, pVar.f378950a, true, pVar.f378951b, str3, false, z17, 64, null);
    }

    public static final String g(p pVar) {
        kotlin.jvm.internal.o.g(pVar, "<this>");
        return "c2c://" + pVar.f378955f.f378946d + '&' + pVar.f378956g.f378997d + '&' + pVar.f378950a + '&' + pVar.f378951b + '&' + pVar.f378952c + '&' + pVar.f378953d + '&' + pVar.f378954e;
    }
}
