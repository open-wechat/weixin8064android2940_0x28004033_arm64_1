package aw0;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.Map;

/* loaded from: classes7.dex */
public final class g3 {
    public g3(kotlin.jvm.internal.i iVar) {
    }

    public final String a(Map map, String str) {
        String str2;
        if (map != null) {
            str2 = (String) map.get(".msg.videomsg.$" + str);
        } else {
            str2 = null;
        }
        boolean z16 = x8.f182599a;
        return str2 == null ? "" : str2;
    }

    public final int b(i8 i8Var) {
        qn4.f fVarO;
        if (i8Var == null) {
            return 0;
        }
        ao4.d dVar = new ao4.d();
        String strJ = i8Var.j();
        kotlin.jvm.internal.o.f(strJ, "getContent(...)");
        dVar.fromXml(strJ);
        qn4.d dVarK = dVar.k();
        return (dVarK == null || (fVarO = dVarK.o()) == null) ? i8Var.R : fVarO.k();
    }

    public final String c(i8 i8Var) {
        sn4.a aVarM;
        String strK;
        if (i8Var == null) {
            return "";
        }
        boolean z16 = false;
        if (i8Var.j() != null) {
            String strJ = i8Var.j();
            kotlin.jvm.internal.o.f(strJ, "getContent(...)");
            if (strJ.length() > 0) {
                z16 = true;
            }
        }
        if (!z16) {
            i8Var = null;
        }
        if (i8Var == null) {
            return "";
        }
        ao4.d dVar = new ao4.d();
        String strJ2 = i8Var.j();
        kotlin.jvm.internal.o.f(strJ2, "getContent(...)");
        dVar.fromXml(strJ2);
        qn4.d dVarK = dVar.k();
        return (dVarK == null || (aVarM = dVarK.m()) == null || (strK = aVarM.k()) == null) ? i8Var.Q : strK;
    }

    public final h3 d(String str) {
        String strSubstring;
        if (x8.K0(str)) {
            return null;
        }
        kotlin.jvm.internal.o.d(str);
        int iH = wk5.n0.H(str, '<', 0, false, 6, null);
        if (iH > 0) {
            strSubstring = str.substring(iH);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        } else {
            strSubstring = str;
        }
        int iHashCode = "parse_".concat(str).hashCode();
        h3 h3Var = (h3) ((on0.f) h3.f9768i).get(Integer.valueOf(iHashCode));
        if (h3Var != null) {
            return h3Var;
        }
        h3 h3Var2 = new h3();
        Map mapC = da.c(strSubstring, "msg", null);
        try {
            g3 g3Var = h3.f9767h;
            h3Var2.f9770a = x8.U(g3Var.a(mapC, "overwritenewmsgid"), 0L);
            g3Var.a(mapC, "fileuploadtoken");
            h3Var2.f9772c = g3Var.a(mapC, "rawmd5");
            h3Var2.f9773d = g3Var.a(mapC, "cdnrawvideourl");
            h3Var2.f9775f = g3Var.a(mapC, "cdnrawvideoaeskey");
            h3Var2.f9776g = x8.O(g3Var.a(mapC, "rawlength"), 0);
            h3Var2.f9771b = x8.O(g3Var.a(mapC, "isplaceholder"), 0) == 1;
            h3Var2.f9774e = g3Var.a(mapC, "cdnvideourl");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoParseInfo", "parsing video msg xml failed", e16);
        }
        ((on0.f) h3.f9768i).put(Integer.valueOf(iHashCode), h3Var2);
        long j16 = h3Var2.f9770a;
        if (j16 != 0) {
            ((on0.f) h3.f9769j).put(Long.valueOf(j16), h3Var2);
        }
        return h3Var2;
    }

    public final void e(i8 i8Var, int i16) {
        if (!sn0.g0.U0.h() && i8Var != null) {
            i8Var.R = i16;
            i8Var.f253154r = true;
        }
        StringBuilder sb6 = new StringBuilder("talker: ");
        sb6.append(i8Var != null ? i8Var.V0() : null);
        sb6.append(", msgId: ");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
        sb6.append(", downloadControlType: ");
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoParseInfo", sb6.toString(), null);
    }

    public final void f(i8 i8Var, String str) {
        if (!sn0.g0.U0.h() && i8Var != null) {
            i8Var.Q = str;
            i8Var.f253154r = true;
        }
        StringBuilder sb6 = new StringBuilder("talker: ");
        sb6.append(i8Var != null ? i8Var.V0() : null);
        sb6.append(", msgId: ");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
        sb6.append(", expIdStr: ");
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoParseInfo", sb6.toString(), null);
    }
}
