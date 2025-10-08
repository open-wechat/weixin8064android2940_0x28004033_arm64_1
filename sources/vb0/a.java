package vb0;

import ah0.v;
import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import pp2.f5;
import pp2.z8;
import tb0.y0;
import wq4.fl2;
import wq4.gl2;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class a implements y0 {

    /* renamed from: a */
    public final Map f380740a = new ConcurrentHashMap();

    /* renamed from: b */
    public final Map f380741b = new ConcurrentHashMap();

    public final void a(String str, ra raVar, kr2 kr2Var, Map map) {
        HashMap map2;
        HashMap map3;
        String str2;
        String str3;
        HashMap map4 = new HashMap();
        if (raVar == null) {
            map2 = null;
        } else {
            map2 = new HashMap();
            map2.put("view_id", "websearch_reddot");
            map2.put("tipsid", raVar.field_tipsId);
            map2.put("ctrl_type", Integer.valueOf(raVar.field_ctrInfo.f404135e));
            map2.put("object_id", v.t(raVar.c1().getLong(0)));
            String str4 = raVar.field_ctrInfo.f404147t;
            if (str4 == null) {
                str4 = "";
            }
            map2.put("ext_reportinfo", str4);
        }
        if (map2 != null) {
            if (!(!map2.isEmpty())) {
                map2 = null;
            }
            if (map2 != null) {
                map4.putAll(map2);
            }
        }
        if (kr2Var == null) {
            map3 = null;
        } else {
            map3 = new HashMap();
            String str5 = kr2Var.f403377i;
            if (str5 == null) {
                str5 = "";
            }
            map3.put("show_path", str5);
            String str6 = kr2Var.f403378m;
            map3.put("show_parent_path", str6 != null ? str6 : "");
            map3.put("show_type", Integer.valueOf(kr2Var.f403372d));
            map3.put("message_num", Integer.valueOf(kr2Var.f403373e));
            map3.put("limit_expose_count", Integer.valueOf(kr2Var.f403385t));
            map3.put("limit_expose_strategy", Integer.valueOf(kr2Var.f403386u));
        }
        if (map3 != null) {
            if (!(!map3.isEmpty())) {
                map3 = null;
            }
            if (map3 != null) {
                map4.putAll(map3);
            }
        }
        z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
        HashMap map5 = new HashMap();
        ra raVarI0 = z8VarKe.I0("Search.Entrance");
        if (raVarI0 != null && (str3 = raVarI0.field_tipsId) != null) {
            map5.put("current_entrance_path_id", str3);
        }
        ra raVarI02 = z8VarKe.I0("Search.MentionEntrance");
        if (raVarI02 != null && (str2 = raVarI02.field_tipsId) != null) {
            map5.put("current_mention_path_id", str2);
        }
        if (!(!map5.isEmpty())) {
            map5 = null;
        }
        if (map5 != null) {
            map4.putAll(map5);
        }
        if (map != null) {
            if (!(!map.isEmpty())) {
                map = null;
            }
            if (map != null) {
                map4.putAll(map);
            }
        }
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Qb(str, null, map4, 8, false);
        StringBuilder sb6 = new StringBuilder("reportEvent, eventId: ");
        sb6.append(str);
        sb6.append(", path: ");
        sb6.append(kr2Var != null ? kr2Var.f403377i : null);
        sb6.append(", ctrInfo: ");
        sb6.append(raVar);
        sb6.append(", showInfo: ");
        sb6.append(kr2Var);
        sb6.append(", reportParams: ");
        sb6.append(map4);
        m2.j("MicroMsg.WebSearchRedDotReporter", sb6.toString(), null);
    }

    public void b(ra raVar, kr2 kr2Var) {
        String str = kr2Var != null ? kr2Var.f403377i : null;
        String str2 = raVar != null ? raVar.field_tipsId : null;
        if (raVar == null || kr2Var == null) {
            m2.s("MicroMsg.WebSearchRedDotReporter", "reportExpose, invalid params, path: " + str + ", ctrInfo: " + raVar + ", showInfo: " + kr2Var, null);
            return;
        }
        Map map = this.f380740a;
        String str3 = str != null ? (String) ((ConcurrentHashMap) map).get(str) : null;
        if (str3 == null || !o.b(str3, raVar.field_tipsId)) {
            if (str != null && str2 != null) {
                ((ConcurrentHashMap) map).put(str, str2);
            }
            a("view_exp", raVar, kr2Var, null);
            return;
        }
        m2.j("MicroMsg.WebSearchRedDotReporter", "reportExpose, duplicated, path: " + str + " ctrInfo: " + raVar + ", showInfo: " + kr2Var, null);
    }

    public void c(fl2 fl2Var) {
        if (fl2Var == null) {
            m2.s("MicroMsg.WebSearchRedDotReporter", "reportExpired, invalid params, revokeTabTips is null", null);
            return;
        }
        LinkedList list = fl2Var.getList(0);
        o.f(list, "getRevoke_tab_tips_info(...)");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String string = ((gl2) it.next()).getString(0);
            if (string != null) {
                HashMap map = new HashMap();
                map.put("tab_tips_revoke_id", string);
                a("red_dot_revoked", null, null, map);
            }
        }
    }
}
