package v55;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import java.util.HashMap;
import java.util.Map;
import nt0.g9;
import nt0.j7;
import nt0.w1;
import wq4.rt4;
import wq4.st4;

/* loaded from: classes7.dex */
public abstract class s0 {

    /* renamed from: a */
    public static final /* synthetic */ int f378973a = 0;

    static {
        new HashMap();
    }

    public static m a(int i16) {
        return b(i16, null);
    }

    public static m b(int i16, String str) {
        ((com.tencent.mm.pluginsdk.model.app.h0) ((j7) bv4.n0.c(j7.class))).getClass();
        switch (com.tencent.mm.pluginsdk.model.app.t0.c(i16)) {
            case 3:
            case 13:
            case 23:
            case 33:
            case 39:
                return m.f378936f;
            case 34:
                return m.f378942o;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
            case 62:
            case 486539313:
                return m.f378937g;
            case 47:
            case 1048625:
                return m.f378941n;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                sn0.g0.U0.getClass();
                ((com.tencent.mm.pluginsdk.model.app.h0) ((j7) bv4.n0.c(j7.class))).getClass();
                rn0.q qVarU = rn0.q.u(str);
                int i17 = qVarU != null ? qVarU.f347435i : 0;
                return i17 == 19 ? m.f378940m : i17 == 6 ? m.f378938h : m.f378939i;
            case 1090519089:
                return m.f378938h;
            default:
                return m.f378943p;
        }
    }

    public static String c(i8 i8Var) {
        if (i8Var == null) {
            return "";
        }
        if (i8Var.J0() == 1) {
            return w1.s();
        }
        String strV0 = i8Var.V0();
        if (d3.E4(strV0)) {
            String strS = g9.s(i8Var.j());
            if (strV0 != null && strS != null && strS.length() > 0) {
                return strS;
            }
        }
        return strV0;
    }

    public static boolean d(long j16, String str) {
        i8 i8VarCh = sn0.g0.ch(str, j16);
        return i8VarCh.S0() == 2 || i8VarCh.S0() == 3 || i8VarCh.S0() == 5;
    }

    public static rt4 e(String str) {
        return !x8.K0(str) ? !str.contains("appmsg") ? f("", da.c(str, "patMsg", null)) : f(".msg.appmsg", da.c(str, "msg", null)) : new rt4();
    }

    public static rt4 f(String str, Map map) {
        rt4 rt4Var = new rt4();
        if (map != null) {
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            String strConcat = str.concat(".patMsg");
            String str2 = (String) map.get(strConcat + ".chatUser");
            if (str2 == null) {
                str2 = "";
            }
            rt4Var.f409276d = str2;
            int iD1 = x8.D1((String) map.get(strConcat + ".records.recordNum"), 0);
            for (int i16 = 0; i16 < iD1; i16++) {
                st4 st4Var = new st4();
                String str3 = strConcat + ".records.record";
                if (i16 > 0) {
                    str3 = str3 + i16;
                }
                String str4 = (String) map.get(str3 + ".fromUser");
                if (str4 == null) {
                    str4 = "";
                }
                st4Var.f410153d = str4;
                String str5 = (String) map.get(str3 + ".pattedUser");
                if (str5 == null) {
                    str5 = "";
                }
                st4Var.f410154e = str5;
                String str6 = (String) map.get(str3 + ".template");
                if (str6 == null) {
                    str6 = "";
                }
                st4Var.f410155f = str6;
                if (x8.K0(str6)) {
                    String str7 = (String) map.get(str3 + ".templete");
                    if (str7 == null) {
                        str7 = "";
                    }
                    st4Var.f410155f = str7;
                }
                st4Var.f410156g = x8.E1((String) map.get(str3 + ".createTime"));
                st4Var.f410157h = x8.D1((String) map.get(str3 + ".readStatus"), 0);
                st4Var.f410158i = x8.E1((String) map.get(str3 + ".svrId"));
                st4Var.f410159m = x8.D1((String) map.get(str3 + ".showModifyTip"), 0);
                st4Var.f410160n = x8.D1((String) map.get(str3 + ".isNewPatMsg"), 0);
                rt4Var.f409277e.add(st4Var);
            }
        }
        return rt4Var;
    }
}
