package vr1;

import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import iw1.d0;
import iw1.e0;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import oy1.e;
import ym5.l;
import zr1.f;

/* loaded from: classes12.dex */
public class d {

    /* renamed from: e */
    public static volatile d f385634e;

    /* renamed from: b */
    public b f385636b;

    /* renamed from: a */
    public int f385635a = 7118;

    /* renamed from: c */
    public Boolean f385637c = null;

    /* renamed from: d */
    public Boolean f385638d = null;

    public static d a() {
        if (f385634e == null) {
            synchronized (d.class) {
                if (f385634e == null) {
                    f385634e = new d();
                }
            }
        }
        return f385634e;
    }

    public final boolean b() {
        if (this.f385637c == null) {
            this.f385637c = Boolean.valueOf(((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_data_report_open_new_uba_switch, true));
            m2.j("Amoeba.NewUserBehaviourReporter", "[isOpenNewUBA] mOpenNewUBASwitch : " + this.f385637c, null);
        }
        return this.f385637c.booleanValue();
    }

    public final void c(List list, boolean z16) {
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb6 = new StringBuilder();
        Iterator it = list.iterator();
        int length = 0;
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null && !l.e(aVar.f385626s)) {
                String strReplace = aVar.f385626s.replace("#", "/");
                byte[] bytes = strReplace.getBytes(StandardCharsets.UTF_8);
                if (bytes.length + length <= this.f385635a) {
                    sb6.append(strReplace);
                    sb6.append("#");
                    length += bytes.length;
                } else {
                    arrayList.add(sb6.toString());
                    sb6 = new StringBuilder();
                    sb6.append(strReplace);
                    sb6.append("#");
                    length = bytes.length;
                }
            }
        }
        if (!l.e(sb6.toString())) {
            arrayList.add(sb6.toString());
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            String str = (String) it5.next();
            if (z16) {
                g0.INSTANCE.p(35244, str.replace(",", ";"), false, false, true);
            } else {
                g0.INSTANCE.p(26251, str.replace(",", ";"), false, false, true);
            }
        }
    }

    public void d(String str, long j16, Map map) {
        String strReplace;
        String string;
        if (l.e(str) || !b()) {
            return;
        }
        HashMap map2 = new HashMap();
        ((zq1.d) kq1.a.ya().f293571q).a(map2);
        kq1.a.ya().aa(str, map2);
        if (map != null && map.size() > 0) {
            map2.putAll(map);
        }
        try {
            string = ((JSONObject) f.c(map2)).toString();
        } catch (Exception e16) {
            m2.e("Amoeba.NewUserBehaviourReporter", "[reportFlutterAllOutEvent] throw Exception e : " + e16.getMessage(), null);
        }
        String strReplace2 = string != null ? string.replace(",", ";") : "";
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(",");
        sb6.append(j16);
        sb6.append(",");
        sb6.append(strReplace2);
        m2.j("Amoeba.NewUserBehaviourReporter", "[reportFlutterAllOutEvent] sb : " + ((Object) sb6), null);
        r4 r4VarH = r4.H("mmkv_id_flutter_report_cache");
        String string2 = r4VarH.getString("mmkv_key_flutter_report_cache", "");
        if (l.e(string2)) {
            strReplace = sb6.toString().replace("#", "/");
        } else {
            strReplace = string2 + "#" + sb6.toString().replace("#", "/");
        }
        r4VarH.putString("mmkv_key_flutter_report_cache", strReplace);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0210 A[PHI: r10
  0x0210: PHI (r10v8 android.database.Cursor) = (r10v7 android.database.Cursor), (r10v10 android.database.Cursor) binds: [B:300:0x020e, B:293:0x01ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:385:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r20v0, types: [vr1.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(java.lang.String r21, long r22, java.lang.Object r24, java.lang.String r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 801
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vr1.d.e(java.lang.String, long, java.lang.Object, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void f(long j16, String str, Object obj, Map map) {
        String str2;
        String str3;
        String str4;
        String str5;
        Object[] objArr;
        String string;
        zq1.f fVar;
        if (l.e(str) || this.f385636b == null || !b()) {
            return;
        }
        HashMap map2 = new HashMap();
        ((zq1.d) kq1.a.ya().f293571q).a(map2);
        kq1.a.ya().aa(str, map2);
        if (map != null && map.size() > 0) {
            map2.putAll(map);
        }
        Object obj2 = (obj != null || !(l.c(str, "app_out") || l.c(str, "app_in")) || (fVar = kq1.a.ya().f293567m) == null) ? obj : fVar.f446978b;
        yq1.c cVarA = yq1.d.a(str, obj2);
        if (cVarA != null) {
            String str6 = cVarA.f438679a;
            if (!l.e(str6)) {
                map2.put("page_id", str6);
            }
            Map map3 = cVarA.f438680b;
            if (map3 != null && ((HashMap) map3).size() > 0) {
                map2.putAll(map3);
            }
        }
        try {
            string = ((JSONObject) f.c(map2)).toString();
        } catch (Exception e16) {
            m2.e("Amoeba.NewUserBehaviourReporter", "[reportStandardEvent] throw Exception e : " + e16.getMessage(), null);
        }
        String strReplace = string != null ? string.replace(",", ";") : "";
        if (l.c(str, "app_out") || l.c(str, "biz_out") || l.c(str, "session_out") || l.c(str, "page_out")) {
            str2 = "session_out";
            str3 = "biz_out";
            str4 = "page_out";
            str5 = "app_out";
            objArr = null;
            e(str, j16, obj2, strReplace);
        } else {
            str2 = "session_out";
            str3 = "biz_out";
            str4 = "page_out";
            str5 = "app_out";
            objArr = null;
        }
        if (l.c(str, "view_unexp")) {
            e(str, j16, map2.get("view_id"), strReplace);
        }
        if (!str.contains("view_") && !str.contains("cgi_")) {
            or1.a aVar = obj2 instanceof or1.a ? (or1.a) obj2 : objArr;
            if (map2.get("page_name") != null) {
                Object[] objArr2 = new Object[5];
                objArr2[0] = str;
                objArr2[1] = map2.get("page_name");
                objArr2[2] = map2.get("page_id");
                objArr2[3] = map2.get("biz_id");
                objArr2[4] = Integer.valueOf(aVar != 0 ? aVar.f321480j : -1);
                m2.j("Amoeba.NewUserBehaviourReporter", String.format("[reportStandardEvent] eventId : %s, pageName : %s, pageId : %s, bizId : %s, stackDeep : %d", objArr2), objArr);
            } else if (l.c(str, "app_in")) {
                m2.e("Amoeba.NewUserBehaviourReporter", "[reportStandardEvent] --- --- ---", objArr);
            } else {
                Object[] objArr3 = new Object[2];
                objArr3[0] = str;
                if (obj2 == null) {
                    obj2 = "null";
                }
                objArr3[1] = obj2;
                m2.e("Amoeba.NewUserBehaviourReporter", String.format("[reportStandardEvent] pageName is null, eventId : %s, target : %s", objArr3), objArr);
                String str7 = aVar != 0 ? aVar.f321473c : "unknow";
                if (wr1.a.a()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("9");
                    arrayList.add(str7);
                    g0.INSTANCE.l(24504, arrayList);
                }
            }
        }
        if (l.e(str) || l.e(strReplace)) {
            return;
        }
        if (this.f385638d == null) {
            this.f385638d = Boolean.valueOf(((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_data_report_is_report_all_uba, false));
            m2.j("Amoeba.NewUserBehaviourReporter", "[isReportAllUBA] mIsReportAllUBA : " + this.f385638d, objArr);
        }
        if (this.f385638d.booleanValue()) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(",");
            sb6.append(j16);
            sb6.append(",");
            sb6.append(strReplace);
            m2.j("Amoeba.NewUserBehaviourReporter", "[reportAllUBA] sb : " + ((Object) sb6), objArr);
            if (l.c(str, "app_in") || l.c(str, str5) || l.c(str, "biz_in") || l.c(str, str3) || l.c(str, "session_in") || l.c(str, str2) || l.c(str, "page_in") || l.c(str, str4) || l.c(str, "view_clk") || l.c(str, "view_double_tap") || l.c(str, "view_long_press")) {
                g0.INSTANCE.p(28356, sb6.toString(), false, false, true);
            }
        }
    }
}
