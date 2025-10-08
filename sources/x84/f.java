package x84;

import android.text.TextUtils;
import b94.l3;
import b94.n1;
import b94.n3;
import b94.p1;
import b94.u1;
import b94.w1;
import bv4.n0;
import bv4.w;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import f74.k8;
import gf5.bc0;
import gf5.j70;
import gf5.k70;
import gf5.l7;
import gf5.q70;
import gf5.r70;
import gf5.w0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import lq1.v;
import org.json.JSONException;
import org.json.JSONObject;
import urgen.ur_0025.UR_5769;
import urgen.ur_0025.UR_882D;
import vj.i9;
import vj.m8;
import ym5.l;

@cv4.b
/* loaded from: classes9.dex */
public class f extends w implements m8 {
    public static Map ma(String str) throws JSONException {
        HashMap map = new HashMap();
        if (l.e(str)) {
            return map;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objMa = jSONObject.get(next);
                if (objMa instanceof JSONObject) {
                    objMa = ma(objMa.toString());
                }
                map.put(next, objMa);
            }
        } catch (Exception unused) {
        }
        return map;
    }

    public l7 aa(int i16, Map map, Map map2, Map map3) {
        long j16;
        long j17;
        l7 l7Var = new l7();
        j70 j70Var = new j70();
        String strG = ((kq1.a) ((v) n0.c(v.class))).f293567m.g();
        if (strG == null) {
            strG = "";
        }
        String str = ((kq1.a) ((v) n0.c(v.class))).f293567m.f447001y;
        if (str == null) {
            str = "";
        }
        j70Var.f241245d = strG;
        boolean[] zArr = j70Var.f241247f;
        zArr[1] = true;
        j70Var.f241246e = str;
        zArr[2] = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i17 = i16 & 1;
        boolean[] zArr2 = l7Var.f241889i;
        if (i17 != 0) {
            gf5.c cVar = new gf5.c();
            cVar.f238717d = jCurrentTimeMillis;
            boolean[] zArr3 = cVar.C;
            zArr3[1] = true;
            j16 = jCurrentTimeMillis;
            cVar.f238718e = da(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            zArr3[2] = true;
            cVar.f238719f = j70Var;
            zArr3[3] = true;
            String strFa = fa(map, "chat", "");
            if (!strFa.isEmpty()) {
                cVar.f238720g = strFa;
                zArr3[5] = true;
            }
            String strFa2 = fa(map, "sourceuser", "");
            if (!strFa2.isEmpty()) {
                cVar.f238733w = strFa2;
                zArr3[18] = true;
            }
            String strFa3 = fa(map, "msgid", "");
            if (!strFa3.isEmpty()) {
                cVar.f238721h = strFa3;
                zArr3[6] = true;
            }
            String strFa4 = fa(map, "sns", "");
            if (!strFa4.isEmpty()) {
                cVar.f238722i = strFa4;
                zArr3[7] = true;
            }
            String strFa5 = fa(map, "favid", "");
            if (!strFa5.isEmpty()) {
                cVar.f238732v = strFa5;
                zArr3[17] = true;
            }
            String strFa6 = fa(map, "textstatus", "");
            if (!strFa6.isEmpty()) {
                cVar.f238723m = strFa6;
                zArr3[8] = true;
            }
            String strFa7 = fa(map, "finderusername", "");
            if (!strFa7.isEmpty()) {
                cVar.f238724n = strFa7;
                zArr3[9] = true;
            }
            String strFa8 = fa(map, "bizusername", "");
            if (!strFa8.isEmpty()) {
                cVar.f238725o = strFa8;
                zArr3[10] = true;
            }
            String strFa9 = fa(map, "listenid", "");
            if (!strFa9.isEmpty()) {
                cVar.f238726p = strFa9;
                zArr3[11] = true;
            }
            String strFa10 = fa(map, "baseid", "");
            if (!strFa10.isEmpty()) {
                cVar.f238727q = strFa10;
                zArr3[12] = true;
            }
            if (map.containsKey("type")) {
                cVar.f238728r = da(map, "type", 0);
                zArr3[13] = true;
            }
            if (map.containsKey("listenidtype")) {
                cVar.A = da(map, "listenidtype", 0);
                zArr3[22] = true;
            }
            String strFa11 = fa(map, "controllersessionbuffer", "");
            if (!strFa11.isEmpty()) {
                cVar.f238729s = strFa11;
                zArr3[14] = true;
            }
            String strFa12 = fa(map, "localaudiofilemd5", "");
            if (!strFa12.isEmpty()) {
                cVar.f238730t = strFa12;
                zArr3[15] = true;
            }
            if (map.containsKey("baseidissharedfrom3rd")) {
                cVar.f238731u = da(map, "baseidissharedfrom3rd", 0);
                zArr3[16] = true;
            }
            String strFa13 = fa(map, "miniAppId", "");
            if (!strFa13.isEmpty()) {
                cVar.f238734x = strFa13;
                zArr3[19] = true;
            }
            if (map2 != null && map2.size() > 0) {
                for (String str2 : map2.keySet()) {
                    k70 k70Var = new k70();
                    k70Var.f241554d = str2;
                    boolean[] zArr4 = k70Var.f241556f;
                    zArr4[1] = true;
                    k70Var.f241555e = (String) map2.get(str2);
                    zArr4[2] = true;
                    cVar.f238735y.add(k70Var);
                    zArr3[20] = true;
                }
            }
            if (map3 != null && map3.size() > 0) {
                for (String str3 : map3.keySet()) {
                    k70 k70Var2 = new k70();
                    k70Var2.f241554d = str3;
                    boolean[] zArr5 = k70Var2.f241556f;
                    zArr5[1] = true;
                    k70Var2.f241555e = (String) map3.get(str3);
                    zArr5[2] = true;
                    cVar.B.add(k70Var2);
                    zArr3[23] = true;
                }
            }
            l7Var.f241884d = cVar;
            zArr2[1] = true;
        } else {
            j16 = jCurrentTimeMillis;
        }
        if ((i16 & 2) != 0) {
            w0 w0Var = new w0();
            j17 = j16;
            w0Var.f245656d = j17;
            boolean[] zArr6 = w0Var.f245659g;
            zArr6[1] = true;
            w0Var.f245658f = da(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            zArr6[3] = true;
            w0Var.f245657e = j70Var;
            zArr6[2] = true;
            l7Var.f241885e = w0Var;
            zArr2[2] = true;
        } else {
            j17 = j16;
        }
        if ((i16 & 4) != 0) {
            r70 r70Var = new r70();
            r70Var.f243930d = j17;
            r70Var.f243931e[1] = true;
            l7Var.f241886f = r70Var;
            zArr2[3] = true;
        }
        if ((i16 & 8) != 0) {
            q70 q70Var = new q70();
            q70Var.f243598d = j17;
            boolean[] zArr7 = q70Var.f243611t;
            zArr7[1] = true;
            q70Var.f243599e = j70Var;
            zArr7[2] = true;
            String strFa14 = fa(map, "lineid", "");
            if (!strFa14.isEmpty()) {
                q70Var.f243600f = strFa14;
                zArr7[4] = true;
            }
            String strFa15 = fa(map, "linetitle", "");
            if (!strFa15.isEmpty()) {
                q70Var.f243601g = strFa15;
                zArr7[5] = true;
            }
            if (map.containsKey("lineloc")) {
                q70Var.f243602h = da(map, "lineloc", 0);
                zArr7[6] = true;
            }
            String strFa16 = fa(map, "itemrequestid", "");
            if (!strFa16.isEmpty()) {
                q70Var.f243603i = strFa16;
                zArr7[7] = true;
            }
            l7Var.f241887g = q70Var;
            zArr2[4] = true;
        }
        return l7Var;
    }

    public final int da(Map map, String str, int i16) {
        Object obj;
        return (map == null || TextUtils.isEmpty(str) || (obj = map.get(str)) == null || !(obj instanceof Integer)) ? i16 : ((Integer) obj).intValue();
    }

    public final String fa(Map map, String str, String str2) {
        Object obj;
        return (map == null || TextUtils.isEmpty(str) || (obj = map.get(str)) == null || !(obj instanceof String)) ? str2 : (String) obj;
    }

    public Map ga(int i16) {
        n1 n1VarJ0;
        l3 l3VarIa = ((k8) ((i9) n0.c(i9.class))).Ia();
        if (i16 == 999) {
            i9 i9Var = (i9) n0.c(i9.class);
            bc0 bc0Var = bc0.AudioRadio;
            k8 k8Var = (k8) i9Var;
            k8Var.getClass();
            u1 u1VarA = w1.f13530d.a();
            l3 l3Var = (u1VarA == null || (n1VarJ0 = ((w1) u1VarA).j0(bc0Var)) == null) ? null : (l3) UR_882D.UR_F14F(((p1) n1VarJ0).getCppPointer());
            l3VarIa = l3Var == null ? k8Var.Ia() : l3Var;
        }
        if (l3VarIa != null) {
            return ma(UR_5769.UR_1E61(((n3) l3VarIa).getCppPointer()));
        }
        return null;
    }
}
