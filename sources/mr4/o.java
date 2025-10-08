package mr4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import lq1.v;
import oh5.f0;
import ph5.c0;
import ph5.d0;

/* loaded from: classes9.dex */
public final class o {

    /* renamed from: b */
    public static boolean f306447b = false;

    /* renamed from: c */
    public static int f306448c = -1;

    /* renamed from: d */
    public static int f306449d = -1;

    /* renamed from: e */
    public static oh5.l f306450e;

    /* renamed from: i */
    public static int f306454i;

    /* renamed from: a */
    public static final o f306446a = new o();

    /* renamed from: f */
    public static final oh5.g f306451f = oh5.h.a(n.f306445d);

    /* renamed from: g */
    public static final Map f306452g = new LinkedHashMap();

    /* renamed from: h */
    public static String f306453h = "";

    /* renamed from: j */
    public static final oh5.g f306455j = oh5.h.a(m.f306444d);

    /* renamed from: k */
    public static final List f306456k = c0.k(2);

    public final void a(int i16, long j16, int i17, String curPageName) {
        kr4.g gVar;
        if (i16 == -1 || (gVar = (kr4.g) d().get(Integer.valueOf(i16))) == null) {
            return;
        }
        kotlin.jvm.internal.o.g(curPageName, "curPageName");
        if (kotlin.jvm.internal.o.b(curPageName, gVar.f293786c)) {
            long j17 = gVar.f293797n;
            if (j16 <= j17 || j17 == 0) {
                return;
            }
            gVar.f293795l += j16 - j17;
            gVar.f293797n = 0L;
        }
    }

    public final void b(int i16, long j16, int i17, String pageName, int i18) {
        String str;
        Long l16;
        boolean z16;
        if (i16 != -1) {
            ir4.e eVar = ir4.e.f272221a;
            kotlin.jvm.internal.o.g(pageName, "pageName");
            if (ir4.e.f272223c.contains(pageName)) {
                return;
            }
            if (!f306447b && !d().containsKey(Integer.valueOf(i16))) {
                m2.j("MicroMsg.PageLifecycleLogic", "last page [" + i16 + "] out", null);
                Map mapD = d();
                Integer numValueOf = Integer.valueOf(i16);
                oh5.l lVar = f306450e;
                if (lVar == null || (str = (String) lVar.f319907d) == null) {
                    str = "";
                }
                kr4.g gVar = new kr4.g(j16, i17, pageName, i18, str);
                gVar.a(j16, 0);
                oh5.l lVar2 = f306450e;
                if (lVar2 != null) {
                    gVar.f293802s = ((Boolean) ((oh5.l) lVar2.f319908e).f319907d).booleanValue();
                    gVar.f293789f.put("cur_page_red_dot_list", ((oh5.l) lVar2.f319908e).f319908e);
                }
                mapD.put(numValueOf, gVar);
                oh5.l lVar3 = f306450e;
                if (lVar3 != null && ((Boolean) ((oh5.l) lVar3.f319908e).f319907d).booleanValue()) {
                    o oVar = f306446a;
                    String str2 = (String) lVar3.f319907d;
                    List list = (List) ((oh5.l) lVar3.f319908e).f319908e;
                    synchronized (oVar.c()) {
                        if (!oVar.c().containsKey(Integer.valueOf(i18))) {
                            oVar.c().put(Integer.valueOf(i18), new kr4.h(pageName, i18));
                        }
                    }
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(pageName);
                    sb6.append("  ");
                    sb6.append(str2);
                    sb6.append(" onClick  allRedDotInfoList size = ");
                    sb6.append(list != null ? Integer.valueOf(list.size()) : null);
                    m2.j("MicroMsg.PageLifecycleLogic", sb6.toString(), null);
                    l lVar4 = new l(i17, pageName, i18, str2, list);
                    String key = lVar4.f306440b;
                    kotlin.jvm.internal.o.g(key, "key");
                    if (ir4.e.f272226f == null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(iw1.c0.clicfg_red_dot_report_page_delay_time, "*$5000", true);
                        if (strFa != null) {
                            List listB0 = wk5.n0.b0(strFa, new String[]{"|"}, false, 0, 6, null);
                            ArrayList arrayList = new ArrayList(d0.q(listB0, 10));
                            Iterator it = listB0.iterator();
                            while (it.hasNext()) {
                                List listB02 = wk5.n0.b0((String) it.next(), new String[]{"$"}, false, 0, 6, null);
                                if (listB02.size() == 2) {
                                    try {
                                        Long.parseLong((String) listB02.get(1));
                                        z16 = true;
                                    } catch (Exception unused) {
                                        z16 = false;
                                    }
                                    if (z16) {
                                        linkedHashMap.put(listB02.get(0), Long.valueOf(Long.parseLong((String) listB02.get(1))));
                                    }
                                }
                                arrayList.add(f0.f319900a);
                            }
                        }
                        ir4.e.f272226f = linkedHashMap;
                    }
                    Map map = ir4.e.f272226f;
                    if (map == null || (l16 = (Long) ((LinkedHashMap) map).get(key)) == null) {
                        Map map2 = ir4.e.f272226f;
                        l16 = map2 != null ? (Long) ((LinkedHashMap) map2).get("*") : null;
                    }
                    if (l16 != null) {
                        kotlinx.coroutines.l.d(y0.a(p1.f293214a), null, null, new k(l16.longValue(), lVar4, null), 3, null);
                    }
                }
                f306450e = null;
            } else if (f306447b) {
                kr4.g gVar2 = (kr4.g) d().get(Integer.valueOf(i16));
                if (gVar2 != null) {
                    gVar2.b(j16, 0);
                    m2.j("MicroMsg.PageLifecycleLogic", "other tab out " + gVar2, null);
                    o oVar2 = f306446a;
                    oVar2.e("main_entry_page_session_out", i16, gVar2.c());
                    synchronized (oVar2.c()) {
                        kr4.h hVar = (kr4.h) oVar2.c().get(Integer.valueOf(gVar2.f293787d));
                        if (hVar != null) {
                            hVar.f293805c++;
                            m2.j("MicroMsg.PageLifecycleLogic", pageName + " resume cur back to 4tab cnt = " + hVar.f293805c, null);
                        }
                    }
                }
                f306449d = -1;
            }
            kr4.g gVar3 = (kr4.g) d().get(Integer.valueOf(i16));
            if (gVar3 != null && kotlin.jvm.internal.o.b(pageName, gVar3.f293786c) && gVar3.f293797n == 0) {
                gVar3.f293797n = j16;
            }
        }
    }

    public final Map c() {
        return (Map) ((oh5.n) f306455j).getValue();
    }

    public final Map d() {
        return (Map) ((oh5.n) f306451f).getValue();
    }

    public final void e(String event, int i16, Map params) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(params, "params");
        if (f306456k.contains(Integer.valueOf(i16))) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(params);
            linkedHashMap.putAll(ir4.e.f272221a.j());
            ((kq1.a) ((v) n0.c(v.class))).lc(event, linkedHashMap, 32024);
        }
    }
}
