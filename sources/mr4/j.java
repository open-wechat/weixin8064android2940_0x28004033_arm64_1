package mr4;

import android.util.Base64;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.AiWeixinGpsInfoStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lq1.v;
import ph5.c0;

/* loaded from: classes9.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f306430a = new j();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f306431b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static int f306432c = -1;

    /* renamed from: d, reason: collision with root package name */
    public static Map f306433d;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f306434e;

    public final void a(long j16, int i16) {
        Map map = f306433d;
        if (map != null) {
            map.put("out_time", Long.valueOf(j16));
            Object obj = map.get("in_time");
            Long l16 = obj instanceof Long ? (Long) obj : null;
            if (l16 != null) {
                long jLongValue = l16.longValue();
                boolean z16 = false;
                if (1 <= jLongValue && jLongValue < j16) {
                    z16 = true;
                }
                if (z16) {
                    map.put("stay_time", Long.valueOf(j16 - jLongValue));
                }
            }
            map.put("bottom_red_dot_list", f.f306422a.a());
        }
    }

    public final void b(long j16, String curPageName, int i16, Map map, int i17, int i18) {
        int i19;
        Map map2;
        kotlin.jvm.internal.o.g(curPageName, "curPageName");
        int i26 = f306432c;
        if (i26 != -1) {
            jr4.e[] eVarArr = jr4.e.f283253d;
            String str = i26 == 0 ? "main_ui_page_pause" : i26 == 1 ? "mvvmAddress_ui_page_pause" : i26 == 2 ? "find_more_page_pause" : i26 == 3 ? "more_tab_page_pause" : "unknown_page_pause";
            if (!f306434e) {
                if (oj.s0()) {
                    m2.j("MicroMsg.PageInfoReport", "report supportMagicWindow  tab event curPageName " + curPageName + " report event = " + str, null);
                    return;
                }
                m2.s("MicroMsg.PageInfoReport", "page not pause! " + i16 + ", " + curPageName, null);
                c(j16, f306432c);
            }
            m2.j("MicroMsg.PageInfoReport", "report tab event curPageName " + curPageName + " report event = " + str, null);
            Map map3 = (Map) ((LinkedHashMap) f306431b).get(Integer.valueOf(f306432c));
            if (map3 != null) {
                if (map != null) {
                    map3.putAll(map);
                }
                map3.put("to_page_name", curPageName);
                map3.put("to_page_id", Integer.valueOf(i16));
                map3.put("to_page_enter_type", Integer.valueOf(i18));
                int i27 = f306432c;
                jr4.e[] eVarArr2 = jr4.e.f283253d;
                if (i27 == 2) {
                    ((kq1.a) ((v) n0.c(v.class))).lc(str, map3, 32024);
                }
                ((kq1.a) ((v) n0.c(v.class))).lc(str, map3, 33666);
                map3.clear();
            }
            i19 = -1;
            f306432c = -1;
        } else {
            i19 = -1;
        }
        if (i17 != i19 || (map2 = f306433d) == null) {
            return;
        }
        if (map != null) {
            map2.putAll(map);
        }
        map2.put("to_page_name", curPageName);
        map2.put("to_page_id", Integer.valueOf(i16));
        ((kq1.a) ((v) n0.c(v.class))).lc("launcher_ui_pause", f306433d, 33666);
        f306433d = null;
        m2.j("MicroMsg.PageInfoReport", "report launcher ui pause!", null);
    }

    public final void c(long j16, int i16) {
        String strA;
        Map map = (Map) ((LinkedHashMap) f306431b).get(Integer.valueOf(i16));
        if (map != null) {
            map.putAll(ir4.e.f272221a.j());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            lf0.g gVar = new lf0.g();
            gVar.o("battery_level", x01.a.b());
            a11.b bVarAa = a11.b.aa();
            bVarAa.requireAccountInitialized();
            r4 r4VarA = bVarAa.f426d.a();
            gVar.o("m7_step", r4VarA == null ? 0 : r4VarA.getInt("last_m7_step_count", 0));
            a11.b bVarAa2 = a11.b.aa();
            bVarAa2.requireAccountInitialized();
            r4 r4VarA2 = bVarAa2.f426d.a();
            gVar.o("hk_step", r4VarA2 == null ? 0 : r4VarA2.getInt("last_hk_step_count", 0));
            AiWeixinGpsInfoStruct aiWeixinGpsInfoStruct = x01.m.aa().f419140f;
            if (aiWeixinGpsInfoStruct != null) {
                gVar.p("last_gps_time", aiWeixinGpsInfoStruct.f52373e);
                gVar.h("longitude", aiWeixinGpsInfoStruct.f52375g);
                gVar.h("latitude", aiWeixinGpsInfoStruct.f52376h);
            }
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            byte[] bytes = string.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            linkedHashMap.put("extra_info", Base64.encodeToString(bytes, 2));
            map.putAll(linkedHashMap);
            map.put("out_time", Long.valueOf(j16));
            Object obj = map.get("in_time");
            Long l16 = obj instanceof Long ? (Long) obj : null;
            if (l16 != null) {
                long jLongValue = l16.longValue();
                if (1 <= jLongValue && jLongValue < j16) {
                    map.put("stay_time", Long.valueOf(j16 - jLongValue));
                }
            }
            map.put("bottom_red_dot_list", f.f306422a.a());
            jr4.e[] eVarArr = jr4.e.f283253d;
            if (i16 == 0 || i16 == 1 || i16 != 2) {
                return;
            }
            d dVarW = ir4.n.f272236a.w(i16);
            if (dVarW != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry entry : ((LinkedHashMap) dVarW.f306417b).entrySet()) {
                    kr4.e eVar = (kr4.e) entry.getValue();
                    if (eVar.f293774e > 0 && eVar.f293772c == dVarW.f306418c && (strA = ir4.e.f272221a.a(eVar.f293770a)) != null) {
                        Object arrayList = linkedHashMap3.get(strA);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap3.put(strA, arrayList);
                        }
                        List list = (List) arrayList;
                        int iE = c0.e(list, 0, list.size(), new c(Long.valueOf(eVar.f293775f)));
                        if (iE < 0) {
                            iE = (-iE) - 1;
                        }
                        if (list.size() < 4) {
                            list.add(iE, eVar);
                        } else if (iE <= list.size()) {
                            list.add(iE, eVar);
                            list.remove(0);
                        }
                    }
                }
                for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                    String str = (String) entry2.getKey();
                    List list2 = (List) entry2.getValue();
                    Object arrayList2 = linkedHashMap2.get(str);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap2.put(str, arrayList2);
                    }
                    List list3 = (List) arrayList2;
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        list3.add(((kr4.e) it.next()).c(null, 0L));
                    }
                }
                map.put("cur_page_red_dot_list", linkedHashMap2);
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                linkedHashMap4.put("is_show_all_item", Integer.valueOf(((i) dVarW).f306429f ? 1 : 2));
                map.putAll(linkedHashMap4);
            }
            oh5.l lVar = o.f306450e;
            map.put("click_entry_key", lVar != null ? (String) lVar.f319907d : null);
        }
    }
}
