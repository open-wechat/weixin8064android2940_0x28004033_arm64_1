package ku;

import android.util.Base64;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.q3;
import java.util.Map;
import kotlin.jvm.internal.o;
import nt0.x1;
import p53.u0;
import ql.a0;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class j {

    /* renamed from: a */
    public static final j f294044a = new j();

    public final String a(i8 msgInfo) {
        String str;
        String str2;
        String strB;
        o.g(msgInfo, "msgInfo");
        Map mapA = null;
        str = "";
        if (msgInfo.getType() == -1879048173) {
            Map mapC = da.c(msgInfo.j(), "msg", null);
            if (mapC == null) {
                return "";
            }
            u0 u0Var = (u0) n0.c(u0.class);
            String strV0 = msgInfo.V0();
            ((o53.a) u0Var).getClass();
            String strF = x1.f(strV0);
            try {
                String str3 = (String) mapC.get(".msg.brandecsmsg.version");
                String str4 = (String) mapC.get(".msg.brandecsmsg.digest");
                if (str3 != null) {
                    if (o.b(str3, "1") && str4 != null) {
                        try {
                            byte[] bArrDecode = Base64.decode(str4, 2);
                            o.f(bArrDecode, "decode(...)");
                            str4 = new String(bArrDecode, wk5.c.f393260a);
                        } catch (Exception unused) {
                        }
                    }
                }
                if (str4 != null) {
                    str = str4;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.BrandEcsMsgDigestLogic", e16, "BrandEcsMsgDigestLogic getFinalDigest failed", new Object[0]);
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(strF);
            sb6.append(':');
            boolean z16 = x8.f182599a;
            sb6.append(str);
            return sb6.toString();
        }
        if (msgInfo.Z2() || msgInfo.a3() || msgInfo.L2()) {
            i iVar = new i(msgInfo);
            if (msgInfo.a3() || msgInfo.L2()) {
                mapA = zu.c.f447437a.a(zu.b.f447434e, msgInfo);
                str2 = ".msgsource.notify_msg.";
            } else if (msgInfo.getType() == 318767153) {
                mapA = zu.c.f447437a.a(zu.b.f447433d, msgInfo);
                str2 = ".msg.appmsg.mmreader.notify_msg.";
            } else {
                str2 = "";
            }
            if (mapA == null || (strB = (String) mapA.get(str2.concat("box_digest"))) == null) {
                strB = "";
            }
            if (x8.K0(strB) && msgInfo.Z2()) {
                strB = (String) iVar.invoke();
            }
        } else {
            strB = "";
        }
        if (x8.K0(strB)) {
            strB = b(msgInfo);
        }
        u0 u0Var2 = (u0) n0.c(u0.class);
        String strV02 = msgInfo.V0();
        ((o53.a) u0Var2).getClass();
        String strF2 = x1.f(strV02);
        StringBuilder sb7 = new StringBuilder();
        sb7.append(strF2);
        sb7.append(':');
        sb7.append(strB != null ? strB : "");
        return sb7.toString();
    }

    public final String b(i8 msgInfo) {
        o.g(msgInfo, "msgInfo");
        q3 q3VarGa = ((u1) ((i3) j1.s(i3.class))).ga();
        if ((q3VarGa != null ? q3VarGa.w() : null) == null) {
            return "";
        }
        PString pString = new PString();
        PString pString2 = new PString();
        PInt pInt = new PInt();
        msgInfo.g1(msgInfo.V0() + ':' + msgInfo.j());
        a0.d(msgInfo, pString, pString2, pInt, true);
        String str = pString.value;
        if (str == null || str.length() == 0) {
            o.d(str);
            return str;
        }
        o.d(str);
        String strSubstring = str.substring(wk5.n0.I(str, ":", 0, false, 6, null) + 1);
        o.f(strSubstring, "substring(...)");
        return strSubstring;
    }
}
