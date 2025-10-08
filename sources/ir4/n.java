package ir4;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.widget.AbsListView;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.oj;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import lq1.v;
import mr4.o;
import mr4.q;
import wk5.i0;
import wq4.fz2;

/* loaded from: classes9.dex */
public final class n extends oi1.c {

    /* renamed from: a */
    public static final n f272236a = new n();

    /* renamed from: b */
    public static final oh5.g f272237b = oh5.h.a(k.f272233d);

    /* renamed from: c */
    public static final oh5.g f272238c = oh5.h.a(m.f272235d);

    public static final void n(n nVar, int i16, boolean z16, long j16) {
        nVar.getClass();
        int i17 = !z16 ? 1 : 0;
        o oVar = o.f306446a;
        o.f306452g.put(Integer.valueOf(i16), Integer.valueOf(i17));
        m2.j("MicroMsg.PageLifecycleLogic", "update page enter type : " + i16 + ", " + i17, null);
    }

    public static final void o(n nVar, String pageName, long j16, int i16) {
        nVar.getClass();
        o oVar = o.f306446a;
        kotlin.jvm.internal.o.g(pageName, "pageName");
        m2.j("MicroMsg.PageLifecycleLogic", "on app in : ".concat(pageName), null);
        kr4.g gVar = (kr4.g) oVar.d().get(Integer.valueOf(o.f306449d));
        if (gVar != null) {
            gVar.a(j16, 1);
        }
        mr4.d dVarW = f272236a.w(o.f306448c);
        if (dVarW != null) {
            m2.j("MicroMsg.BaseRedDotLogic", dVarW.f306416a + " onAppIn", null);
        }
    }

    public static final void p(n nVar, String pageName, long j16, int i16) {
        nVar.getClass();
        o oVar = o.f306446a;
        kotlin.jvm.internal.o.g(pageName, "pageName");
        m2.j("MicroMsg.PageLifecycleLogic", "on app out : ".concat(pageName), null);
        mr4.j.f306430a.b(j16, "appOut", 0, null, -1, 0);
        o.f306453h = "appOut";
        o.f306454i = 0;
        kr4.g gVar = (kr4.g) oVar.d().get(Integer.valueOf(o.f306449d));
        if (gVar != null) {
            gVar.b(j16, 1);
            oVar.e("main_entry_page_app_out", o.f306449d, gVar.c());
        }
        if (o.f306447b) {
            mr4.f.f306422a.b(o.f306448c, j16, true);
        }
        mr4.d dVarW = f272236a.w(o.f306448c);
        if (dVarW != null) {
            m2.j("MicroMsg.BaseRedDotLogic", dVarW.f306416a + " onAppOut", null);
        }
    }

    public static final void q(n nVar, int i16, String prefKey) {
        nVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        q qVar = q.f306458a;
        kotlin.jvm.internal.o.g(prefKey, "prefKey");
        mr4.b bVar = (mr4.b) qVar.c().get(Integer.valueOf(i16));
        if (bVar != null) {
            bVar.f306409f = prefKey;
        }
        mr4.d dVarW = nVar.w(i16);
        if (dVarW != null) {
            mr4.i iVar = (mr4.i) dVarW;
            o oVar = o.f306446a;
            boolean zContains = iVar.f306427d.contains(prefKey);
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : ((LinkedHashMap) iVar.f306417b).entrySet()) {
                kr4.e eVar = (kr4.e) entry.getValue();
                if (!eVar.f293782m && eVar.f293781l && eVar.f293772c == iVar.f306418c) {
                    arrayList.add(eVar.c(Long.valueOf(jCurrentTimeMillis), iVar.f306418c));
                }
            }
            o.f306450e = new oh5.l(prefKey, new oh5.l(Boolean.valueOf(zContains), arrayList));
            m2.j("MicroMsg.FindMoreFriendTabRedDotLogic", jCurrentTimeMillis + "  " + prefKey + " on click", null);
        }
    }

    public static final void r(n nVar, long j16, int i16, String redDotKey, Map map) {
        mr4.d dVarW = nVar.w(i16);
        if (dVarW != null) {
            kotlin.jvm.internal.o.g(redDotKey, "redDotKey");
            kr4.e eVar = (kr4.e) ((LinkedHashMap) dVarW.f306417b).get(redDotKey);
            if (eVar != null) {
                eVar.f293777h = j16;
                m2.j("MicroMsg.BaseRedDotLogic", "redDotKey = " + redDotKey + " is disappear", null);
                dVarW.a(j16, redDotKey, map);
                eVar.f293782m = true;
            }
        }
    }

    public static final void s(n nVar, long j16, int i16, String redDotKey, long j17, Map map) {
        mr4.d dVarW = nVar.w(i16);
        if (dVarW != null) {
            mr4.i iVar = (mr4.i) dVarW;
            kotlin.jvm.internal.o.g(redDotKey, "redDotKey");
            StringBuilder sb6 = new StringBuilder();
            sb6.append(iVar.f306416a);
            sb6.append('@');
            boolean z16 = false;
            if (i0.w(redDotKey, sb6.toString(), false)) {
                z16 = true;
            } else {
                String str = z.f182616a;
            }
            if (z16) {
                Map map2 = iVar.f306417b;
                kr4.e eVar = (kr4.e) ((LinkedHashMap) map2).get(redDotKey);
                if (eVar == null) {
                    eVar = new kr4.e(redDotKey);
                    if (map != null) {
                        eVar.d().putAll(map);
                    }
                    map2.put(redDotKey, eVar);
                }
                eVar.f293772c = j17;
                if (!eVar.f293781l) {
                    eVar.e(j16, map);
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(j16);
                    sb7.append(' ');
                    sb7.append(redDotKey);
                    sb7.append(" on exp uuid = ");
                    Object obj = eVar.d().get("tips_uuid");
                    if (obj == null) {
                        obj = "";
                    }
                    sb7.append(obj);
                    m2.j("MicroMsg.BaseRedDotLogic", sb7.toString(), null);
                    iVar.c(iVar.b("red_dot_exp"), eVar);
                }
            }
            String strA = e.f272221a.a(redDotKey);
            if (strA != null) {
                Set set = iVar.f306427d;
                if (set.contains(strA)) {
                    return;
                }
                set.add(strA);
            }
        }
    }

    public static final void t(n nVar, long j16, int i16, String pageName, int i17, boolean z16, int i18) {
        View view;
        nVar.getClass();
        o oVar = o.f306446a;
        kotlin.jvm.internal.o.g(pageName, "pageName");
        boolean z17 = false;
        if (z16) {
            m2.j("MicroMsg.PageLifecycleLogic", "fragment pause " + pageName + " hashcode = " + i17, null);
            mr4.d dVarW = f272236a.w(i18);
            if (dVarW != null) {
                mr4.i iVar = (mr4.i) dVarW;
                WeakReference weakReference = iVar.f306428e;
                if (weakReference != null && (view = (View) weakReference.get()) != null && (view instanceof AbsListView)) {
                    AbsListView absListView = (AbsListView) view;
                    int firstVisiblePosition = absListView.getFirstVisiblePosition();
                    int childCount = absListView.getChildCount();
                    int count = absListView.getCount();
                    if (firstVisiblePosition + childCount >= count && count != 0) {
                        z17 = true;
                    }
                    iVar.f306429f = z17;
                }
                m2.j("MicroMsg.BaseRedDotLogic", iVar.f306416a + " onPagePause", null);
                ArrayList arrayList = new ArrayList();
                Map map = iVar.f306417b;
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    String str = (String) entry.getKey();
                    kr4.e eVar = (kr4.e) entry.getValue();
                    if (eVar.f293782m || eVar.f293772c != iVar.f306418c) {
                        arrayList.add(str);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    m2.j("MicroMsg.BaseRedDotLogic", str2 + " is disappear remove", null);
                    map.remove(str2);
                }
            }
            oVar.a(o.f306449d, j16, i16, pageName);
            if (i18 != -1) {
                oVar.d().remove(Integer.valueOf(i18));
                mr4.j jVar = mr4.j.f306430a;
                m2.j("MicroMsg.PageInfoReport", "onPause pageName = " + pageName + " , tabIndex= " + i18, null);
                jVar.c(j16, i18);
                mr4.j.f306434e = true;
            }
        } else {
            m2.j("MicroMsg.PageLifecycleLogic", "Activity pause " + pageName + "  hashcode = " + i17, null);
            if (e.f272221a.m(pageName) && o.f306447b) {
                o.f306449d = o.f306448c;
                m2.j("MicroMsg.PageLifecycleLogic", "out launcher 4 tab !", null);
                o.f306447b = false;
                mr4.f.f306422a.b(o.f306448c, j16, false);
                mr4.j.f306430a.a(j16, o.f306448c);
            }
            oVar.a(o.f306449d, j16, i16, pageName);
        }
        if (kotlin.jvm.internal.o.b(pageName, "LauncherUI")) {
            return;
        }
        o.f306453h = pageName;
        o.f306454i = i16;
    }

    public static final void u(n nVar, long j16, int i16, String pageName, int i17, boolean z16, int i18) {
        kr4.g gVar;
        nVar.getClass();
        o oVar = o.f306446a;
        kotlin.jvm.internal.o.g(pageName, "pageName");
        mr4.j jVar = mr4.j.f306430a;
        Integer num = (Integer) ((LinkedHashMap) o.f306452g).get(Integer.valueOf(i17));
        jVar.b(j16, pageName, i16, null, i18, num != null ? num.intValue() : 0);
        if (!z16) {
            m2.j("MicroMsg.PageLifecycleLogic", "Activity resume " + pageName + "  hashcode = " + i17, null);
            if (e.f272221a.m(pageName)) {
                return;
            }
            oVar.b(o.f306449d, j16, i16, pageName, i17);
            return;
        }
        m2.j("MicroMsg.PageLifecycleLogic", "fragment resume " + pageName + " hashcode = " + i17 + '}', null);
        if (i18 != -1) {
            o.f306448c = i18;
            if (!o.f306447b) {
                m2.j("MicroMsg.PageLifecycleLogic", "in launcher 4 tab !", null);
                o.f306447b = true;
                if (!mr4.f.f306424c) {
                    m2.j("MicroMsg.BottomRedDotLogic", "bottom redDot exposure", null);
                    mr4.f.f306424c = true;
                    for (Map.Entry entry : ((LinkedHashMap) mr4.f.f306423b).entrySet()) {
                        int iIntValue = ((Number) entry.getKey()).intValue();
                        kr4.e eVar = (kr4.e) entry.getValue();
                        eVar.e(j16, null);
                        kr4.g gVar2 = (kr4.g) oVar.d().get(Integer.valueOf(iIntValue));
                        if (gVar2 != null) {
                            eVar.g(gVar2);
                        }
                    }
                }
                mr4.j jVar2 = mr4.j.f306430a;
                int i19 = o.f306454i;
                String lastPageName = o.f306453h;
                kotlin.jvm.internal.o.g(lastPageName, "lastPageName");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("in_time", Long.valueOf(j16));
                linkedHashMap.put("from_page_id", Integer.valueOf(i19));
                linkedHashMap.put("from_page_name", lastPageName);
                linkedHashMap.put("page_name", pageName);
                linkedHashMap.put("page_id", Integer.valueOf(i16));
                mr4.j.f306433d = linkedHashMap;
            }
        } else if (o.f306447b) {
            o.f306449d = o.f306448c;
            m2.j("MicroMsg.PageLifecycleLogic", "out launcher 4 tab !", null);
            o.f306447b = false;
            mr4.f.f306422a.b(i18, j16, false);
            jVar.a(j16, i18);
        }
        oVar.b(o.f306449d, j16, i16, pageName, i17);
        mr4.d dVarW = f272236a.w(i18);
        if (dVarW != null) {
            mr4.i iVar = (mr4.i) dVarW;
            iVar.f306418c = j16;
            StringBuilder sb6 = new StringBuilder();
            int i26 = iVar.f306416a;
            sb6.append(i26);
            sb6.append(" onPageResume");
            m2.j("MicroMsg.BaseRedDotLogic", sb6.toString(), null);
            for (Map.Entry entry2 : ((LinkedHashMap) iVar.f306417b).entrySet()) {
                kr4.e eVar2 = (kr4.e) entry2.getValue();
                if ((!eVar2.f293782m && eVar2.f293775f > 0) && (gVar = (kr4.g) oVar.d().get(Integer.valueOf(i26))) != null) {
                    eVar2.g(gVar);
                }
            }
        }
        if (i18 != -1) {
            mr4.j jVar3 = mr4.j.f306430a;
            int i27 = o.f306454i;
            String lastPageName2 = o.f306453h;
            kotlin.jvm.internal.o.g(lastPageName2, "lastPageName");
            m2.j("MicroMsg.PageInfoReport", "onResume pageName = " + pageName + " , tabIndex= " + i18 + ", lastPageId = " + i27 + ", lastPageName " + lastPageName2, null);
            mr4.j.f306432c = i18;
            mr4.j.f306434e = false;
            Map map = mr4.j.f306431b;
            Integer numValueOf = Integer.valueOf(i18);
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) map;
            Object linkedHashMap3 = linkedHashMap2.get(numValueOf);
            if (linkedHashMap3 == null) {
                linkedHashMap3 = new LinkedHashMap();
                linkedHashMap2.put(numValueOf, linkedHashMap3);
            }
            Map map2 = (Map) linkedHashMap3;
            map2.put("in_time", Long.valueOf(j16));
            map2.put("from_page_id", Integer.valueOf(i27));
            map2.put("from_page_name", lastPageName2);
        }
    }

    public final void A(Object page) {
        kotlin.jvm.internal.o.g(page, "page");
        String strFa = ((kq1.a) ((v) n0.c(v.class))).Fa(page);
        if (strFa == null) {
            strFa = page.getClass().getSimpleName();
        }
        String str = strFa;
        if (oj.s0()) {
            e eVar = e.f272221a;
            if (kotlin.jvm.internal.o.b("com.tencent.mm.ui.EmptyActivity", str) || kotlin.jvm.internal.o.b("EmptyActivity", str)) {
                m2.j("MicroMsg.RedDotReporter", "onPageResume: " + str + " is empty activity", null);
                return;
            }
        }
        int iCa = ((kq1.a) ((v) n0.c(v.class))).Ca(page);
        int iHashCode = page.hashCode();
        int iL = e.f272221a.l(page);
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.RedDotReporter", "onPageResume: " + iCa + ", " + str + ", " + iHashCode + ", " + iL + ", " + jCurrentTimeMillis, null);
        Boolean bool = page instanceof Fragment ? Boolean.TRUE : page instanceof Activity ? Boolean.FALSE : null;
        if (bool != null) {
            if (a3.q()) {
                if (bool.booleanValue()) {
                    q.f306458a.e(iL, jCurrentTimeMillis);
                }
                q3 q3VarV = v();
                Message messageObtainMessage = v().obtainMessage();
                messageObtainMessage.what = 1000;
                messageObtainMessage.obj = h65.j.g(Long.valueOf(jCurrentTimeMillis), Integer.valueOf(iCa), str, Integer.valueOf(iHashCode), bool, Integer.valueOf(iL));
                q3VarV.sendMessage(messageObtainMessage);
                return;
            }
            String str2 = z9.f182649a;
            Bundle bundle = new Bundle();
            bundle.putInt("page_id", iCa);
            bundle.putString("page_name", str);
            bundle.putInt("page_hash_code", iHashCode);
            bundle.putLong("event_time", jCurrentTimeMillis);
            bundle.putInt("tab_index", iL);
            bundle.putBoolean("is_fragment", bool.booleanValue());
            bundle.putString("page_event", "page_resume");
            d0.f(str2, bundle, j.class);
        }
    }

    public final void B(long j16, int i16, String redDotKey, Map map) {
        kotlin.jvm.internal.o.g(redDotKey, "redDotKey");
        q3 q3VarV = v();
        Message messageObtainMessage = v().obtainMessage();
        messageObtainMessage.what = 1003;
        Long lValueOf = Long.valueOf(j16);
        Integer numValueOf = Integer.valueOf(i16);
        if (map == null) {
            map = new LinkedHashMap();
        }
        messageObtainMessage.obj = h65.j.e(lValueOf, numValueOf, redDotKey, map);
        q3VarV.sendMessage(messageObtainMessage);
    }

    public final void C() {
        for (Map.Entry entry : q.f306458a.c().entrySet()) {
            ((Number) entry.getKey()).intValue();
            ((mr4.b) entry.getValue()).a("onStart");
        }
        oi1.g gVar = oi1.g.f319950a;
        CopyOnWriteArrayList copyOnWriteArrayList = oi1.g.f319956g;
        if (copyOnWriteArrayList.contains(this)) {
            return;
        }
        copyOnWriteArrayList.add(this);
    }

    public final void D() {
        for (Map.Entry entry : q.f306458a.c().entrySet()) {
            ((Number) entry.getKey()).intValue();
            mr4.b bVar = (mr4.b) entry.getValue();
            x0 x0Var = bVar.f306413m;
            if (x0Var != null) {
                y0.c(x0Var, null);
            }
            bVar.f306413m = null;
            m2.j("MicroMsg.BaseRedDotExposureMonitorLogic", "mMainScope end onStop", null);
        }
    }

    @Override // ni1.a
    public void k(fz2 fromActivityRecord, fz2 toActivityRecord, boolean z16, Intent intent, long j16) {
        kotlin.jvm.internal.o.g(fromActivityRecord, "fromActivityRecord");
        kotlin.jvm.internal.o.g(toActivityRecord, "toActivityRecord");
        q3 q3VarV = v();
        Message messageObtainMessage = v().obtainMessage();
        messageObtainMessage.what = 1017;
        messageObtainMessage.obj = h65.j.d(Integer.valueOf(toActivityRecord.f399516h), Boolean.valueOf(z16), Long.valueOf(j16));
        q3VarV.sendMessage(messageObtainMessage);
        m2.j("MicroMsg.RedDotReporter", "stackChange " + fromActivityRecord.f399513e + " -> " + toActivityRecord.f399513e + ' ' + z16, null);
    }

    public final q3 v() {
        return (q3) ((oh5.n) f272238c).getValue();
    }

    public final mr4.d w(int i16) {
        return (mr4.d) ((Map) ((oh5.n) f272237b).getValue()).get(Integer.valueOf(i16));
    }

    public final void x(String str, int i16, long j16) {
        if (a3.q()) {
            q3 q3VarV = v();
            Message messageObtainMessage = v().obtainMessage();
            messageObtainMessage.what = 1007;
            messageObtainMessage.obj = h65.j.d(str, Long.valueOf(j16), Integer.valueOf(i16));
            q3VarV.sendMessage(messageObtainMessage);
            return;
        }
        String str2 = z9.f182649a;
        Bundle bundle = new Bundle();
        bundle.putString("page_name", str);
        bundle.putInt("page_hash_code", i16);
        bundle.putLong("event_time", j16);
        bundle.putString("page_event", "app_in");
        d0.f(str2, bundle, j.class);
    }

    public final void y(String str, int i16, long j16) {
        if (a3.q()) {
            q3 q3VarV = v();
            Message messageObtainMessage = v().obtainMessage();
            messageObtainMessage.what = 1008;
            messageObtainMessage.obj = h65.j.d(str, Long.valueOf(j16), Integer.valueOf(i16));
            q3VarV.sendMessage(messageObtainMessage);
            return;
        }
        String str2 = z9.f182649a;
        Bundle bundle = new Bundle();
        bundle.putString("page_name", str);
        bundle.putInt("page_hash_code", i16);
        bundle.putLong("event_time", j16);
        bundle.putString("page_event", "app_out");
        d0.f(str2, bundle, j.class);
    }

    public final void z(Object page) {
        kotlin.jvm.internal.o.g(page, "page");
        int iCa = ((kq1.a) ((v) n0.c(v.class))).Ca(page);
        String strFa = ((kq1.a) ((v) n0.c(v.class))).Fa(page);
        if (strFa == null) {
            strFa = page.getClass().getSimpleName();
        }
        String str = strFa;
        int iHashCode = page.hashCode();
        int iL = e.f272221a.l(page);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Boolean bool = page instanceof Fragment ? Boolean.TRUE : page instanceof Activity ? Boolean.FALSE : null;
        if (bool != null) {
            if (a3.q()) {
                if (bool.booleanValue()) {
                    q.f306458a.d(iL, jCurrentTimeMillis);
                }
                q3 q3VarV = v();
                Message messageObtainMessage = v().obtainMessage();
                messageObtainMessage.what = 1001;
                messageObtainMessage.obj = h65.j.g(Long.valueOf(jCurrentTimeMillis), Integer.valueOf(iCa), str, Integer.valueOf(iHashCode), bool, Integer.valueOf(iL));
                q3VarV.sendMessage(messageObtainMessage);
                return;
            }
            String str2 = z9.f182649a;
            Bundle bundle = new Bundle();
            bundle.putInt("page_id", iCa);
            bundle.putString("page_name", str);
            bundle.putInt("page_hash_code", iHashCode);
            bundle.putLong("event_time", jCurrentTimeMillis);
            bundle.putInt("tab_index", iL);
            bundle.putBoolean("is_fragment", bool.booleanValue());
            bundle.putString("page_event", "page_pause");
            d0.f(str2, bundle, j.class);
        }
    }
}
