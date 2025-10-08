package w84;

import ah0.v;
import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import wq4.kr2;
import wq4.lk2;
import yh.l0;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a */
    public static final c f389853a = new c();

    /* renamed from: b */
    public static final Map f389854b = new ConcurrentHashMap();

    public static final Map a(lk2 ctrInfo, kr2 kr2Var, String str) {
        String str2;
        String str3;
        String str4;
        o.g(ctrInfo, "ctrInfo");
        ra raVar = new ra();
        raVar.y0(ctrInfo);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!(str == null || str.length() == 0)) {
            linkedHashMap.put("view_id", str);
        }
        linkedHashMap.put("ctrlinfo_business_type", 10);
        String str5 = raVar.field_tipsId;
        if (str5 == null) {
            str5 = "";
        }
        linkedHashMap.put("tipsid", str5);
        String str6 = raVar.field_tips_uuid;
        if (str6 == null) {
            str6 = "";
        }
        linkedHashMap.put("tips_uuid", str6);
        linkedHashMap.put("ctrl_type", Integer.valueOf(raVar.field_ctrInfo.f404135e));
        if (kr2Var == null || (str2 = kr2Var.f403377i) == null) {
            str2 = "";
        }
        linkedHashMap.put("show_path", str2);
        if (kr2Var == null || (str3 = kr2Var.f403378m) == null) {
            str3 = "";
        }
        linkedHashMap.put("show_parent_path", str3);
        linkedHashMap.put("show_type", Integer.valueOf(kr2Var != null ? kr2Var.f403372d : 0));
        linkedHashMap.put("message_num", Integer.valueOf(kr2Var != null ? kr2Var.f403373e : 0));
        linkedHashMap.put("limit_expose_count", Integer.valueOf(kr2Var != null ? kr2Var.f403385t : 0));
        linkedHashMap.put("limit_expose_strategy", Integer.valueOf(kr2Var != null ? kr2Var.f403386u : 0));
        if (kr2Var == null || (str4 = kr2Var.f403374f) == null) {
            str4 = "";
        }
        linkedHashMap.put("show_txt", str4);
        linkedHashMap.put("object_id", v.t(raVar.c1().getLong(0)));
        String str7 = raVar.field_ctrInfo.f404147t;
        linkedHashMap.put("ext_reportinfo", str7 != null ? str7 : "");
        return linkedHashMap;
    }

    public static /* synthetic */ Map b(lk2 lk2Var, kr2 kr2Var, String str, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            str = "tyt_reddot";
        }
        return a(lk2Var, kr2Var, str);
    }

    public static final void d(String str, Map map) {
        Objects.toString(l0.a(map));
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Qb(str, null, map, 9, false);
    }

    public final boolean c(String str) {
        return o.b(str, "Listen.Entrance") || o.b(str, "Listen.MentionEntrance");
    }
}
