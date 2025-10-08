package fc3;

import android.os.SystemClock;
import android.util.Base64;
import com.tencent.mm.app.c5;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import fk2.f3;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.fl2;
import wq4.gl2;
import wq4.kr2;

@cv4.b
/* loaded from: classes9.dex */
public class n0 extends bv4.w implements f60.x {

    /* renamed from: x */
    public static PBool f227751x;

    /* renamed from: d */
    public final HashMap f227752d = new HashMap();

    /* renamed from: e */
    public final ConcurrentHashMap f227753e = new ConcurrentHashMap();

    /* renamed from: f */
    public final HashSet f227754f = new HashSet();

    /* renamed from: g */
    public final HashSet f227755g = new HashSet();

    /* renamed from: h */
    public final HashSet f227756h = new HashSet();

    /* renamed from: i */
    public boolean f227757i = false;

    /* renamed from: m */
    public HashMap f227758m = null;

    /* renamed from: n */
    public List f227759n = null;

    /* renamed from: o */
    public String f227760o = "";

    /* renamed from: p */
    public Long f227761p = 0L;

    /* renamed from: q */
    public Long f227762q = 0L;

    /* renamed from: r */
    public final String f227763r = "topstory_unknown_reddot";

    /* renamed from: s */
    public final String f227764s = "newlife_reddot";

    /* renamed from: t */
    public final String f227765t = "long_video_reddot";

    /* renamed from: u */
    public final String f227766u = "k1k_reddot";

    /* renamed from: v */
    public final String f227767v = "websearch_reddot";

    /* renamed from: w */
    public final Set f227768w;

    public n0() {
        h94.y yVar;
        HashSet hashSet = new HashSet();
        this.f227768w = hashSet;
        if (((h94.z) bv4.n0.c(h94.z.class)) != null && (yVar = (h94.y) bv4.n0.c(h94.y.class)) != null) {
            v94.y yVar2 = (v94.y) yVar;
            iw1.l0 l0Var = (iw1.l0) rg0.j1.s(iw1.l0.class);
            v94.w wVar = new v94.w(yVar2);
            ((ex1.f) l0Var).getClass();
            ((CopyOnWriteArrayList) xx1.b.d().f428206d).add(wVar);
            c5.b().a(new v94.x(yVar2));
        }
        hashSet.add("newlife_reddot");
        hashSet.add("ws_reddot");
        hashSet.add("long_video_reddot");
        hashSet.add("k1k_reddot");
    }

    public static Boolean aa(n0 n0Var, String str, Map map) {
        n0Var.getClass();
        if (map == null || map.size() == 0) {
            return Boolean.TRUE;
        }
        try {
            if (map.containsKey("udf_kv")) {
                Map map2 = (Map) map.get("udf_kv");
                String str2 = "session_in".equals(str) ? "in_type" : "out_type";
                if (map2 != null && map2.containsKey(str2)) {
                    Object obj = map2.get(str2);
                    String strValueOf = "";
                    if (obj instanceof Integer) {
                        strValueOf = String.valueOf(obj);
                    } else if (obj instanceof String) {
                        strValueOf = (String) obj;
                    }
                    if (strValueOf.equals("1")) {
                        return Boolean.FALSE;
                    }
                }
            }
            return Boolean.TRUE;
        } catch (Exception unused) {
            return Boolean.TRUE;
        }
    }

    public static String da(n0 n0Var, Map map) {
        Map map2;
        n0Var.getClass();
        if (map != null && map.size() != 0) {
            try {
                if (map.containsKey("udf_kv") && (map2 = (Map) map.get("udf_kv")) != null && map2.containsKey("session_id")) {
                    Object obj = map2.get("session_id");
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static n0 ma() {
        return (n0) bv4.n0.c(n0.class);
    }

    public final void Ba(String str, ra raVar, kr2 kr2Var, int i16) throws JSONException {
        Ca(str, raVar, kr2Var, new HashMap(), false, i16);
    }

    public void Ca(String str, ra raVar, kr2 kr2Var, HashMap map, boolean z16, int i16) throws JSONException {
        String str2;
        if (raVar == null) {
            str2 = this.f227763r;
        } else if (raVar.l1()) {
            str2 = this.f227765t;
        } else if (raVar.i1()) {
            str2 = this.f227766u;
        } else {
            str2 = raVar.V0(false) == 9 ? this.f227767v : this.f227764s;
        }
        map.put("view_id", str2);
        map.put("tipsid", raVar.field_tipsId);
        map.put("tips_uuid", raVar.field_tips_uuid);
        map.put("ctrlinfo_business_type", Integer.valueOf(raVar.V0(false)));
        map.put("ctrl_type", Integer.valueOf(raVar.field_ctrInfo.f404135e));
        if (kr2Var != null) {
            map.put("show_path", kr2Var.f403377i);
            map.put("show_parent_path", kr2Var.f403378m);
            map.put("show_type", Integer.valueOf(kr2Var.f403372d));
            map.put("message_num", Integer.valueOf(kr2Var.f403373e));
            map.put("limit_expose_count", Integer.valueOf(kr2Var.f403385t));
            map.put("limit_expose_strategy", Integer.valueOf(kr2Var.f403386u));
            map.put("show_txt", kr2Var.f403374f);
        }
        map.put("object_id", ah0.v.t(raVar.c1().getLong(0)));
        map.put("ext_reportinfo", raVar.field_ctrInfo.f404147t);
        map.put("tab_tips_revoke_id", raVar.field_revokeId);
        map.put("if_in_newlife_doubleflow", Boolean.valueOf(z16));
        map.put("android_report_source", Integer.valueOf(i16));
        Map mapSa = sa(str, map);
        Sa(str, map);
        Ta(str, map);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb(str, null, mapSa, fa(raVar), false);
    }

    public final void Fa(String str, int i16) throws JSONException {
        ra raVarI0 = ((w6) bv4.n0.c(w6.class)).ke().I0(str);
        kr2 kr2VarG0 = ((w6) bv4.n0.c(w6.class)).ke().G0(str);
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = Boolean.valueOf(raVarI0 != null);
        objArr[2] = Boolean.valueOf(kr2VarG0 != null);
        m2.j("MicroMsg.NewLifeReporter", "reportNewLifeRedDotClick [%s] [%b] [%b]", objArr);
        if (raVarI0 == null || kr2VarG0 == null) {
            m2.e("MicroMsg.NewLifeReporter", "report newlife reddot click but ctrInfo or showInfo is null", null);
        } else {
            Ba("view_clk", raVarI0, kr2VarG0, i16);
        }
    }

    public void Ia(ra raVar, kr2 kr2Var, String str, boolean z16, int i16) throws JSONException {
        if (raVar == null || kr2Var == null) {
            m2.n("MicroMsg.NewLifeReporter", null, "report newlife reddot covered but ctrInfo or showInfo is null", new Object[0]);
            return;
        }
        String str2 = raVar.field_tipsId;
        HashSet hashSet = this.f227755g;
        if (!hashSet.contains(str2) || z16) {
            HashMap map = new HashMap();
            if (!x8.K0(str)) {
                map.put("base64_cover_reddot_info", str);
            }
            Ca("red_dot_covered", raVar, kr2Var, map, false, i16);
            hashSet.add(str2);
        }
    }

    public void Ka(ra raVar, kr2 kr2Var, boolean z16, String str, int i16) throws JSONException {
        if (raVar == null || kr2Var == null) {
            return;
        }
        m2.j("MicroMsg.NewLifeReporter", "reportNewLifeRedDotExpose ignoreDuplicatedId:%b path:%s source:%d", Boolean.valueOf(z16), str, Integer.valueOf(i16));
        String str2 = raVar.field_tipsId;
        HashSet hashSet = this.f227754f;
        if (!hashSet.contains(str2) || z16) {
            Ba("view_exp", raVar, kr2Var, i16);
            hashSet.add(str2);
        }
    }

    public final void Ma(String str, boolean z16, int i16) throws JSONException {
        Ka(((w6) bv4.n0.c(w6.class)).ke().I0(str), ((w6) bv4.n0.c(w6.class)).ke().G0(str), z16, str, i16);
    }

    public void Na(boolean z16, boolean z17, boolean z18, int i16) throws JSONException {
        m2.j("MicroMsg.NewLifeReporter", "reportNewLifeRedDotExpose isNewLifeRedDotEntranceShow:%b isNewLifeRedDotMentionEntranceShow:%b source:%d", Boolean.valueOf(z16), Boolean.valueOf(z17), Integer.valueOf(i16));
        if (z16) {
            Ma("NewLife.Entrance", z18, i16);
        }
        if (z17) {
            Ma("NewLife.MentionEntrance", z18, i16);
            Ma("NewLife.OfficialMsgEntrance", z18, i16);
            Ma("K1k.MentionEntrance", z18, i16);
        }
    }

    public void Pa(fl2 fl2Var) throws JSONException {
        Iterator it = fl2Var.getList(0).iterator();
        while (it.hasNext()) {
            gl2 gl2Var = (gl2) it.next();
            int iFa = fa(((w6) bv4.n0.c(w6.class)).ke().c(gl2Var.getString(0)));
            m2.j("MicroMsg.NewLifeReporter", "reportNewLifeRedDotRevoked [%s]", gl2Var.getString(0));
            HashMap map = new HashMap();
            map.put("view_id", this.f227764s);
            map.put("tab_tips_revoke_id", gl2Var.getString(0));
            Map mapSa = sa("red_dot_revoked", map);
            Sa("red_dot_revoked", map);
            Ta("red_dot_revoked", map);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("red_dot_revoked", null, mapSa, iFa, false);
        }
    }

    public void Ra(int i16, String str, boolean z16) throws JSONException {
        HashSet hashSet = this.f227754f;
        if (!hashSet.contains(str) || z16) {
            hashSet.add(str);
            HashMap map = new HashMap();
            map.put("view_id", "ws_reddot");
            map.put("tipsid", str);
            map.put("show_path", "wesee");
            map.put("message_num", Integer.valueOf(i16));
            ya("view_exp", null, map, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Sa(java.lang.String r3, java.util.Map r4) {
        /*
            r2 = this;
            java.lang.String r0 = "newlife_topstory_session_out"
            boolean r0 = r0.equals(r3)
            r1 = 1
            if (r0 == 0) goto Lb
            goto L2e
        Lb:
            java.lang.String r0 = "newlife_session_out"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L2d
            java.lang.String r3 = "page_id"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            qq1.c r4 = qq1.c.MainUI
            r4 = 39999(0x9c3f, float:5.605E-41)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L2d
            goto L2e
        L2d:
            r1 = 0
        L2e:
            if (r1 == 0) goto L35
            java.util.concurrent.ConcurrentHashMap r3 = r2.f227753e
            r3.clear()
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fc3.n0.Sa(java.lang.String, java.util.Map):void");
    }

    public final void Ta(String str, Map map) throws JSONException {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if ("view_clk".equals(str)) {
            String str2 = (String) map.get("view_id");
            if (x8.K0(str2) || !((HashSet) this.f227768w).contains(str2)) {
                return;
            }
            String str3 = (String) map.get("show_path");
            if (x8.K0(str3)) {
                return;
            }
            String strReplaceAll = str3.replaceAll("\\.", "_");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("tipsid", map.get("tipsid"));
                jSONObject.put("ext_reportinfo", map.get("ext_reportinfo"));
                jSONObject.put("object_id", map.get("object_id"));
                jSONObject.put("message_num", map.get("message_num"));
                jSONObject.put("ctrl_type", map.get("ctrl_type"));
                jSONObject.put("show_type", map.get("show_type"));
                String strTrim = jSONObject.toString().trim();
                String strEncodeToString = Base64.encodeToString(strTrim.getBytes(StandardCharsets.UTF_8), 2);
                cb(strReplaceAll, strEncodeToString);
                m2.j("MicroMsg.NewLifeReporter", "setNewLifeRedDotParams [%d] [%s] [%s] [%s]", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), strReplaceAll, strEncodeToString, strTrim);
            } catch (JSONException | Exception unused) {
            }
        }
    }

    public void cb(String str, Object obj) {
        this.f227753e.put(String.format("%s_%s", "newlife_publish", str), obj);
    }

    public final int fa(ra raVar) {
        if (raVar == null) {
            return 0;
        }
        if (raVar.l1()) {
            return 1;
        }
        if (raVar.i1()) {
            return 7;
        }
        return raVar.V0(false) == 9 ? 8 : 3;
    }

    public boolean ga(int i16, PString pString, PString pString2) {
        String str = (String) this.f227752d.get(Integer.valueOf(i16));
        if (x8.K0(str)) {
            return false;
        }
        pString.value = str;
        f3 f3Var = (f3) bv4.n0.c(f3.class);
        long jY = ah0.v.Y(str);
        ((f60.v) bv4.n0.c(f60.v.class)).getClass();
        pString2.value = f3Var.Md(jY, 211);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:226:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x024a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Map sa(java.lang.String r14, java.util.Map r15) {
        /*
            Method dump skipped, instructions count: 730
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fc3.n0.sa(java.lang.String, java.util.Map):java.util.Map");
    }

    public void ya(String str, Object obj, Map map, boolean z16) throws JSONException {
        Map mapSa = sa(str, map);
        Sa(str, map);
        Ta(str, map);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb(str, obj, mapSa, 3, z16);
    }
}
