package com.tencent.mm.plugin.datareport.monitor.adapter.page;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.util.Base64;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FixVasLogicEvent;
import com.tencent.mm.autogen.events.OnPageChanegeEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.vas.VASCommonFragment;
import com.tencent.mm.ui.vas.launcher.VASLauncher;
import dl.ud;
import dl.ym;
import h65.d;
import h65.j;
import iw1.c0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import jr1.b;
import oq1.c;
import qr1.e;
import rg0.j1;
import ym5.l;
import zq1.f;
import zr1.i;

/* loaded from: classes14.dex */
public class a extends kr1.a implements b, c, lr1.a {
    public final IListener A;
    public final u2 B;

    /* renamed from: o, reason: collision with root package name */
    public sr1.a f91385o;

    /* renamed from: z, reason: collision with root package name */
    public final IListener f91396z;

    /* renamed from: i, reason: collision with root package name */
    public final r4 f91382i = r4.H("mmkv_key_page_event_monitor");

    /* renamed from: m, reason: collision with root package name */
    public final or1.b f91383m = new or1.b();

    /* renamed from: n, reason: collision with root package name */
    public boolean f91384n = false;

    /* renamed from: p, reason: collision with root package name */
    public final List f91386p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public or1.a f91387q = null;

    /* renamed from: r, reason: collision with root package name */
    public int f91388r = 0;

    /* renamed from: s, reason: collision with root package name */
    public final cs1.b f91389s = new cs1.b();

    /* renamed from: t, reason: collision with root package name */
    public or1.a f91390t = null;

    /* renamed from: u, reason: collision with root package name */
    public or1.a f91391u = null;

    /* renamed from: v, reason: collision with root package name */
    public final Map f91392v = new HashMap();

    /* renamed from: w, reason: collision with root package name */
    public or1.a f91393w = null;

    /* renamed from: x, reason: collision with root package name */
    public int f91394x = -1;
    public boolean C = false;

    /* renamed from: y, reason: collision with root package name */
    public final q3 f91395y = i.e(new n3() { // from class: com.tencent.mm.plugin.datareport.monitor.adapter.page.a$$h
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) throws Exception {
            a aVar = this.f91415d;
            aVar.getClass();
            switch (message.what) {
                case 1001:
                    try {
                        d dVar = (d) message.obj;
                        aVar.l(((Long) dVar.a(0)).longValue(), ((Boolean) dVar.a(1)).booleanValue(), ((Boolean) dVar.a(2)).booleanValue(), ((Boolean) dVar.a(3)).booleanValue());
                    } catch (Exception e16) {
                        if (zr1.a.j()) {
                            throw e16;
                        }
                        m2.e("Amoeba.PageEventMonitor", "[handleMessage] MSG_APP_IN throw Exception : " + e16.getMessage() + ", stackTrace : " + zr1.a.f(e16.getStackTrace()), null);
                        wr1.a.b(e16.getMessage() + ":" + zr1.a.f(e16.getStackTrace()));
                    }
                    return false;
                case 1002:
                    try {
                        h65.b bVar = (h65.b) message.obj;
                        aVar.m(((Long) bVar.a(0)).longValue(), (Boolean) bVar.a(1));
                    } catch (Exception e17) {
                        if (zr1.a.j()) {
                            throw e17;
                        }
                        m2.e("Amoeba.PageEventMonitor", "[handleMessage] MSG_APP_OUT throw Exception : " + e17.getMessage() + ", stackTrace : " + zr1.a.f(e17.getStackTrace()), null);
                        wr1.a.b(e17.getMessage() + ":" + zr1.a.f(e17.getStackTrace()));
                    }
                    return false;
                case 1003:
                    try {
                        Object obj = message.obj;
                        if (obj != null) {
                            h65.b bVar2 = (h65.b) obj;
                            aVar.c0((or1.a) bVar2.a(0), ((Long) bVar2.a(1)).longValue());
                        }
                    } catch (Exception e18) {
                        if (zr1.a.j()) {
                            throw e18;
                        }
                        m2.e("Amoeba.PageEventMonitor", "[handleMessage] MSG_PAGE_RESUME throw Exception : " + e18.getMessage() + ", stackTrace : " + zr1.a.f(e18.getStackTrace()), null);
                        wr1.a.b(e18.getMessage() + ":" + zr1.a.f(e18.getStackTrace()));
                    }
                    return false;
                case 1004:
                    try {
                        aVar.p();
                    } catch (Exception e19) {
                        if (zr1.a.j()) {
                            throw e19;
                        }
                        m2.e("Amoeba.PageEventMonitor", "[handleMessage] MSG_CHECK_OP_PAGE_EVENT throw Exception : " + e19.getMessage() + ", stackTrace : " + zr1.a.f(e19.getStackTrace()), null);
                        wr1.a.b(e19.getMessage() + ":" + zr1.a.f(e19.getStackTrace()));
                    }
                    return false;
                case 1005:
                    try {
                        Object obj2 = message.obj;
                        if (obj2 != null) {
                            h65.c cVar = (h65.c) obj2;
                            aVar.t(((Integer) cVar.a(1)).intValue(), (or1.a) cVar.a(0), ((Long) cVar.a(2)).longValue());
                        }
                    } catch (Exception e26) {
                        if (zr1.a.j()) {
                            throw e26;
                        }
                        m2.e("Amoeba.PageEventMonitor", "[handleMessage] MSG_FRAGMENT_EVENT throw Exception : " + e26.getMessage() + ", stackTrace : " + zr1.a.f(e26.getStackTrace()), null);
                        wr1.a.b(e26.getMessage() + ":" + zr1.a.f(e26.getStackTrace()));
                    }
                    return false;
                case 1006:
                    try {
                        Object obj3 = message.obj;
                        if (obj3 != null) {
                            h65.b bVar3 = (h65.b) obj3;
                            or1.a aVar2 = (or1.a) bVar3.a(0);
                            Long l16 = (Long) bVar3.a(1);
                            Map map = aVar.f91392v;
                            Long l17 = (Long) ((HashMap) map).get(Integer.valueOf(aVar2.f321471a));
                            if (l17 == null || l17.longValue() <= l16.longValue()) {
                                ((HashMap) map).remove(Integer.valueOf(aVar2.f321471a));
                                br1.a.a(aVar2);
                                f fVar = kq1.a.ya().f293567m;
                                if (fVar != null) {
                                    fVar.a(aVar2);
                                }
                            }
                        }
                    } catch (Exception e27) {
                        if (zr1.a.j()) {
                            throw e27;
                        }
                        m2.e("Amoeba.PageEventMonitor", "[handleMessage] MSG_CLEAR_PAGE throw Exception : " + e27.getMessage() + ", stackTrace : " + zr1.a.f(e27.getStackTrace()), null);
                        wr1.a.b(e27.getMessage() + ":" + zr1.a.f(e27.getStackTrace()));
                    }
                    return false;
                default:
                    return false;
            }
        }
    });

    public a() {
        final b0 b0Var = b0.f50648d;
        this.f91396z = new IListener<OnPageChanegeEvent>(b0Var) { // from class: com.tencent.mm.plugin.datareport.monitor.adapter.page.PageEventMonitor$1
            {
                this.__eventId = -160926713;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                HashMap map = new HashMap();
                ym ymVar = ((OnPageChanegeEvent) iEvent).f51925g;
                HashMap map2 = ymVar.f214664f;
                if (map2 != null && map2.size() > 0) {
                    for (Object obj : ymVar.f214664f.keySet()) {
                        Object obj2 = ymVar.f214664f.get(obj);
                        if (obj != null && (obj instanceof String) && obj2 != null) {
                            map.put((String) obj, obj2);
                        }
                    }
                }
                int i16 = ymVar.f214659a;
                String str = ymVar.f214660b;
                int i17 = ymVar.f214661c;
                int i18 = ymVar.f214662d;
                int i19 = ymVar.f214663e;
                boolean z16 = ymVar.f214665g;
                boolean z17 = ymVar.f214666h;
                a aVar = this.f91380d;
                aVar.getClass();
                if (!l.e(str) && i17 > 0) {
                    m2.j("Amoeba.PageEventMonitor", "[pageChange] eventType " + i16 + ", pageName : " + str + ", pageHash : " + i17 + ", pageId : " + i18 + ", bizGroupId : " + i19 + ", isSubPage : " + z16 + ", isFlutterPage : " + z17, null);
                    or1.a aVarC = aVar.f91383m.c(i17);
                    if (aVarC == null) {
                        aVarC = new or1.a(i17, str, str);
                    }
                    aVarC.f321476f = z16;
                    aVarC.f321479i = z17;
                    q3 q3Var = aVar.f91395y;
                    String strValueOf = aVarC.f321473c;
                    int i26 = aVarC.f321471a;
                    if (z16) {
                        if (i16 == 0) {
                            f fVar = kq1.a.ya().f293567m;
                            if (fVar != null && !ar1.a.a().c(aVarC)) {
                                if (i18 > 0) {
                                    strValueOf = String.valueOf(i18);
                                }
                                fVar.k(i26, strValueOf);
                            }
                            Message messageObtainMessage = q3Var.obtainMessage(1005);
                            messageObtainMessage.obj = j.d(aVarC, 0, Long.valueOf(System.currentTimeMillis()));
                            q3Var.sendMessage(messageObtainMessage);
                        } else if (i16 == 1) {
                            Message messageObtainMessage2 = q3Var.obtainMessage(1005);
                            messageObtainMessage2.obj = j.d(aVarC, 1, Long.valueOf(System.currentTimeMillis()));
                            q3Var.sendMessage(messageObtainMessage2);
                        }
                    } else if (i16 == 0) {
                        f fVar2 = kq1.a.ya().f293567m;
                        if (fVar2 != null && !ar1.a.a().c(aVarC)) {
                            if (i18 > 0) {
                                strValueOf = String.valueOf(i18);
                            }
                            fVar2.k(i26, strValueOf);
                        }
                        Message messageObtainMessage3 = q3Var.obtainMessage(1003);
                        messageObtainMessage3.obj = j.c(aVarC, Long.valueOf(System.currentTimeMillis()));
                        q3Var.sendMessage(messageObtainMessage3);
                    }
                }
                return false;
            }
        };
        this.A = new IListener<FixVasLogicEvent>(b0Var) { // from class: com.tencent.mm.plugin.datareport.monitor.adapter.page.PageEventMonitor$2
            {
                this.__eventId = 1510902591;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ud udVar;
                Fragment fragment;
                FixVasLogicEvent fixVasLogicEvent = (FixVasLogicEvent) iEvent;
                if (fixVasLogicEvent == null || (fragment = (udVar = fixVasLogicEvent.f51687g).f214237a) == null) {
                    return false;
                }
                boolean z16 = udVar.f214238b;
                a aVar = this.f91381d;
                aVar.getClass();
                FragmentActivity activity = fragment instanceof VASCommonFragment ? ((VASCommonFragment) fragment).f197740p : z16 ? fragment.getActivity() : null;
                if (activity == null || aVar.B.k(Integer.valueOf(activity.hashCode()))) {
                    return false;
                }
                m2.j("Amoeba.PageEventMonitor", "[%s] fix vas logic fragment[%s] activity [%s %d] lastPage[%s]", "fix_vas_logic_event", fragment, activity, Integer.valueOf(activity.hashCode()), aVar.f91383m.e());
                aVar.k(activity, System.currentTimeMillis());
                return false;
            }
        };
        this.B = new u2(10);
    }

    @Override // lr1.a
    public void C5(long j16, boolean z16, Activity activity) {
        StringBuilder sb6 = new StringBuilder("[handleAppIn] activity : ");
        sb6.append(activity != null ? activity.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
        u(j16, z16, activity, this.f293742f, this.f293743g);
        this.f293742f = false;
        this.f293743g = false;
    }

    @Override // lr1.a
    public void I3(long j16, boolean z16, Activity activity) {
        StringBuilder sb6 = new StringBuilder("[handleAppOut] activity : ");
        sb6.append(activity != null ? activity.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
        if (this.f293740d) {
            m2.j("Amoeba.PageLifecycleAdapter", "[onSubjectiveToBack]", null);
            this.f293742f = true;
        }
        v(j16, z16, activity, this.f293742f);
    }

    public void R(final long j16, String str, int i16, int i17, int i18, int i19) {
        f fVar;
        if (l.e(str) || i16 <= 0) {
            return;
        }
        or1.b bVar = this.f91383m;
        final or1.a aVarC = bVar.c(i16);
        if (aVarC == null) {
            aVarC = new or1.a(i16, str, str);
            aVarC.f321482l = i19;
        }
        String str2 = this.f293744h;
        if (this.f91393w == null && !l.e(str2)) {
            String[] strArrSplit = str2.split("\\.");
            if (strArrSplit.length > 0 && l.c(str, strArrSplit[strArrSplit.length - 1])) {
                this.f91393w = aVarC;
                this.f293744h = null;
            }
        }
        if (this.f91393w == null && ((ArrayList) bVar.b(true)).size() <= 0 && i19 != bVar.f321490c) {
            aVarC.f321484n = true;
        }
        m2.j("Amoeba.PageEventMonitor", "[onPageEventAppear] page : %s", aVarC.toString());
        cr1.b bVarJ = br1.a.j(aVarC, true);
        if (bVarJ != null) {
            bVarJ.f205504a = i17;
            bVarJ.f205507d = i18;
            bVarJ.f205505b = str;
        }
        if (!ar1.a.a().c(aVarC) && (fVar = kq1.a.ya().f293567m) != null) {
            fVar.k(aVarC.f321471a, br1.a.k(aVarC) <= 0 ? aVarC.f321473c : String.valueOf(br1.a.k(aVarC)));
        }
        i.b(new Runnable() { // from class: com.tencent.mm.plugin.datareport.monitor.adapter.page.a$$i
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.f91416d;
                Map map = aVar.f91392v;
                or1.a aVar2 = aVarC;
                Integer numValueOf = Integer.valueOf(aVar2.f321471a);
                long j17 = j16;
                ((HashMap) map).put(numValueOf, Long.valueOf(j17));
                aVar.c0(aVar2, j17);
            }
        });
    }

    public void b0(final long j16, String str, int i16, int i17, int i18, int i19) {
        if (l.e(str) || i16 <= 0) {
            m2.j("Amoeba.PageEventMonitor", "[onPageEventDisappear] 1 age : %s, hash : %d", str, Integer.valueOf(i16));
            return;
        }
        final or1.a aVarC = this.f91383m.c(i16);
        if (aVarC == null) {
            m2.j("Amoeba.PageEventMonitor", "[onPageEventDisappear] 2 page : %s, hash : %d", str, Integer.valueOf(i16));
        } else if (br1.a.j(aVarC, false) == null) {
            m2.j("Amoeba.PageEventMonitor", "[onPageEventDisappear] 3 page : %s, hash : %d", str, Integer.valueOf(i16));
        } else {
            m2.j("Amoeba.PageEventMonitor", "[onPageEventDisappear] page : %s", aVarC.toString());
            i.b(new Runnable() { // from class: com.tencent.mm.plugin.datareport.monitor.adapter.page.a$$g
                @Override // java.lang.Runnable
                public final void run() {
                    a aVar = this.f91412d;
                    or1.b bVar = aVar.f91383m;
                    or1.a aVarE = bVar.e();
                    or1.a aVar2 = aVarC;
                    long j17 = j16;
                    if (aVarE != null && aVarE.d(aVar2)) {
                        Iterator it = ((ArrayList) bVar.b(true)).iterator();
                        or1.a aVar3 = null;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            or1.a aVar4 = (or1.a) it.next();
                            if (aVar3 == null || !aVar3.d(aVar2)) {
                                aVar3 = aVar4;
                            } else {
                                f fVar = kq1.a.ya().f293567m;
                                if (fVar != null && !ar1.a.a().c(aVar2)) {
                                    fVar.k(aVar2.f321471a, br1.a.k(aVar2) <= 0 ? aVar2.f321473c : String.valueOf(br1.a.k(aVar2)));
                                }
                                aVar.c0(aVar4, j17);
                            }
                        }
                    }
                    aVar.q(aVar2, j17);
                }
            });
        }
    }

    public final void c0(or1.a aVar, long j16) {
        String str;
        or1.b bVar;
        boolean z16;
        boolean z17;
        or1.a aVar2;
        boolean z18;
        boolean z19;
        int i16;
        int i17;
        or1.a aVar3;
        boolean z26;
        int i18;
        or1.a aVar4;
        int i19;
        if (aVar == null || this.f91385o == null) {
            return;
        }
        if (aVar.d(this.f91390t)) {
            aVar.f321484n = this.f91390t.f321484n;
            this.f91390t = null;
        }
        or1.a aVar5 = this.f91393w;
        boolean z27 = aVar5 != null && aVar5.f321482l == aVar.f321482l;
        boolean z28 = aVar.f321484n;
        String str2 = "";
        r4 r4Var = this.f91382i;
        or1.b bVar2 = this.f91383m;
        String str3 = aVar.f321473c;
        if (!z28 && (aVar4 = this.f91391u) != null && (i19 = aVar.f321482l) != aVar4.f321482l && !z27 && this.f91394x == -1) {
            aVar.f321484n = i19 != bVar2.f321490c;
            if (zr1.a.k(str3)) {
                StringBuilder sb6 = new StringBuilder();
                String str4 = aVar.f321485o;
                if (str4 == null) {
                    str4 = "";
                }
                sb6.append(str4);
                sb6.append(",");
                sb6.append(aVar.f321484n);
                r4Var.putString("FINDER_LASTEST_ENTER_METHOD", sb6.toString());
            }
        }
        int i26 = bVar2.f321490c;
        if (i26 <= 0 || (i26 > (i18 = aVar.f321482l) && i18 > 0)) {
            int i27 = aVar.f321482l;
            bVar2.f321490c = i27;
            or1.a.f321469r = i27;
        }
        this.f91391u = aVar;
        if (ar1.a.a().c(aVar) || br1.a.c(aVar, "page_is_filter", false)) {
            return;
        }
        this.f91393w = null;
        int i28 = this.f91394x;
        if (i28 != -1) {
            if (i28 == 0) {
                aVar.f321485o = "mini_float";
                aVar.f321484n = false;
                if (zr1.a.k(str3)) {
                    String string = r4Var.getString("FINDER_LASTEST_ENTER_METHOD", "");
                    if (!l.e(string)) {
                        try {
                            String[] strArrSplit = string.split(",");
                            if (Boolean.parseBoolean(strArrSplit[1])) {
                                aVar.f321486p = "mutil_task";
                            } else {
                                aVar.f321486p = strArrSplit[0];
                            }
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    aVar.f321486p = "mini_float";
                }
                i17 = -1;
            } else {
                if (i28 == 1) {
                    aVar.f321485o = "content_float";
                    aVar.f321484n = false;
                    Iterator it = ((ArrayList) bVar2.b(false)).iterator();
                    while (it.hasNext()) {
                        aVar3 = (or1.a) it.next();
                        if (zr1.a.k(aVar3.f321473c) || l.c(aVar3.f321473c, "FinderShareFeedRelUI")) {
                            z26 = true;
                            break;
                        }
                    }
                    aVar3 = null;
                    z26 = false;
                    if (!z26 || aVar3 == null) {
                        aVar.f321486p = "content_float";
                    } else if (aVar3.f321484n) {
                        aVar.f321486p = "mutil_task";
                    } else {
                        aVar.f321486p = aVar3.f321485o;
                    }
                } else if (i28 == 3) {
                    Iterator it5 = ((ArrayList) bVar2.b(false)).iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            i16 = -1;
                            break;
                        }
                        or1.a aVar6 = (or1.a) it5.next();
                        if (zr1.a.k(aVar6.f321473c)) {
                            i16 = aVar6.f321482l;
                            break;
                        }
                    }
                    if (i16 != -1) {
                        Iterator it6 = ((ArrayList) bVar2.b(false)).iterator();
                        while (it6.hasNext()) {
                            or1.a aVar7 = (or1.a) it6.next();
                            if (aVar7.f321482l == i16) {
                                aVar7.f321485o = "finder_icon";
                                aVar7.f321486p = "finder_icon";
                                aVar7.f321484n = false;
                            }
                        }
                    }
                    if (zr1.a.k(str3)) {
                        aVar.f321485o = "finder_icon";
                        aVar.f321486p = "finder_icon";
                        aVar.f321484n = false;
                    }
                }
                i17 = -1;
            }
            this.f91394x = i17;
        }
        if (!this.f91384n) {
            ((ArrayList) this.f91386p).add(j.c(aVar, 2));
            m2.e("Amoeba.PageEventMonitor", "[pageResume] now is background, page : %s", aVar);
            return;
        }
        or1.a aVarE = bVar2.e();
        or1.c cVar = bVar2.f321488a;
        if (aVarE == null) {
            Object[] objArr = new Object[1];
            StringBuilder sb7 = new StringBuilder();
            Iterator it7 = ((ArrayList) cVar.a(false)).iterator();
            while (it7.hasNext()) {
                Iterator it8 = it7;
                or1.a aVar8 = (or1.a) it7.next();
                sb7.append(aVar8.f321473c);
                sb7.append("_");
                sb7.append(aVar8.f321472b);
                sb7.append("_");
                sb7.append(aVar8.f321483m);
                sb7.append(", ");
                str2 = str2;
                it7 = it8;
                bVar2 = bVar2;
            }
            str = str2;
            bVar = bVar2;
            z16 = false;
            objArr[0] = sb7.toString();
            m2.e("Amoeba.PageEventMonitor", "[pageResume] lastPage is null, mPageStack : %s", objArr);
        } else {
            str = "";
            bVar = bVar2;
            z16 = false;
        }
        if (!br1.a.c(aVar, "page_is_filter_same", z16) && aVarE != null && aVarE.d(aVar)) {
            m2.e("Amoeba.PageEventMonitor", "[pageResume] same page, page : %s, lastPage : %s", aVar, aVarE);
            if (zr1.a.k(str3)) {
                StringBuilder sb8 = new StringBuilder();
                String str5 = aVar.f321485o;
                sb8.append(str5 == null ? str : str5);
                sb8.append(",");
                sb8.append(aVar.f321484n);
                r4Var.putString("FINDER_LASTEST_ENTER_METHOD", sb8.toString());
                return;
            }
            return;
        }
        s(aVar);
        m2.j("Amoeba.PageEventMonitor", "[pageResume] page : %s, lastPage : %s, time : %d", aVar, aVarE, Long.valueOf(j16));
        boolean z29 = aVar.f321477g;
        if (aVarE != null) {
            ((sr1.c) this.f91385o).f(aVarE, j16, false);
            if (z29 && aVarE.f321477g) {
                Iterator it9 = ((ArrayList) cVar.a(true)).iterator();
                while (true) {
                    if (!it9.hasNext()) {
                        break;
                    }
                    or1.a aVar9 = (or1.a) it9.next();
                    if (!aVar9.f321483m) {
                        cVar.b(aVar9);
                        break;
                    }
                }
                ((sr1.c) this.f91385o).i(aVarE, j16);
                o(aVarE, j16);
            }
        }
        if (cVar.c() <= 0) {
            z17 = false;
        } else {
            Iterator it10 = ((ArrayList) cVar.a(true)).iterator();
            while (it10.hasNext()) {
                or1.a aVar10 = (or1.a) it10.next();
                if (aVar.d(aVar10) && !aVar10.f321483m) {
                    z17 = true;
                    break;
                }
            }
            z17 = false;
        }
        if (cVar.c() <= 0) {
            aVar2 = null;
        } else {
            Iterator it11 = ((ArrayList) cVar.a(false)).iterator();
            while (it11.hasNext()) {
                aVar2 = (or1.a) it11.next();
                if (!aVar2.f321483m) {
                    break;
                }
            }
            aVar2 = null;
        }
        if (!z29 || (z17 && aVar.d(aVar2))) {
            or1.b bVar3 = bVar;
            if (z17) {
                ArrayList arrayList = new ArrayList();
                HashMap map = new HashMap();
                Iterator it12 = ((ArrayList) cVar.a(true)).iterator();
                while (it12.hasNext()) {
                    or1.a aVar11 = (or1.a) it12.next();
                    if (aVar.d(aVar11)) {
                        break;
                    }
                    if (!aVar11.f321483m) {
                        arrayList.add(aVar11);
                        List arrayList2 = (List) map.get(Integer.valueOf(aVar11.f321482l));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            map.put(Integer.valueOf(aVar11.f321482l), arrayList2);
                        }
                        arrayList2.add(aVar11);
                    }
                }
                Iterator it13 = map.keySet().iterator();
                while (it13.hasNext()) {
                    int iIntValue = ((Integer) it13.next()).intValue();
                    List list = (List) map.get(Integer.valueOf(iIntValue));
                    if (iIntValue == bVar3.f321490c || list.size() <= 1) {
                        Iterator it14 = list.iterator();
                        while (it14.hasNext()) {
                            cVar.b((or1.a) it14.next());
                        }
                    } else {
                        Iterator it15 = list.iterator();
                        while (it15.hasNext()) {
                            ((or1.a) it15.next()).f321483m = true;
                        }
                    }
                }
                if (arrayList.size() > 0) {
                    Iterator it16 = arrayList.iterator();
                    while (it16.hasNext()) {
                        or1.a aVar12 = (or1.a) it16.next();
                        ((sr1.c) this.f91385o).i(aVar12, j16);
                        o(aVar12, j16);
                    }
                }
                ((sr1.c) this.f91385o).e(aVar, j16, false);
            } else {
                Iterator it17 = ((ArrayList) cVar.a(true)).iterator();
                while (true) {
                    if (it17.hasNext()) {
                        if (((or1.a) it17.next()).d(aVar)) {
                            z18 = true;
                            break;
                        }
                    } else {
                        z18 = false;
                        break;
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                if (z18) {
                    Iterator it18 = ((ArrayList) cVar.a(false)).iterator();
                    while (it18.hasNext()) {
                        or1.a aVar13 = (or1.a) it18.next();
                        int i29 = aVar13.f321482l;
                        if (i29 > 0 && i29 != bVar3.f321490c && i29 == aVar.f321482l) {
                            aVar13.f321483m = false;
                            arrayList3.add(aVar13);
                        }
                        if (aVar13.d(aVar)) {
                            break;
                        }
                    }
                }
                if (arrayList3.isEmpty()) {
                    z19 = false;
                } else {
                    z19 = true;
                    for (int size = arrayList3.size() - 1; size >= 0; size--) {
                        or1.a aVar14 = (or1.a) arrayList3.get(size);
                        if (aVar14 != null && this.f91387q == null) {
                            n(aVar14, j16);
                        }
                    }
                    Iterator it19 = arrayList3.iterator();
                    while (it19.hasNext()) {
                        or1.a aVar15 = (or1.a) it19.next();
                        aVar15.f321484n = aVar.f321484n;
                        ((sr1.c) this.f91385o).h(aVar15, j16);
                        if (aVar15.d(aVar)) {
                            ((sr1.c) this.f91385o).e(aVar15, j16, false);
                        }
                    }
                }
                if (!z19) {
                    bVar3.f(aVar);
                    n(aVar, j16);
                    ((sr1.c) this.f91385o).h(aVar, j16);
                    ((sr1.c) this.f91385o).e(aVar, j16, false);
                }
            }
        } else {
            ArrayList arrayList4 = new ArrayList();
            HashMap map2 = new HashMap();
            Iterator it20 = ((ArrayList) cVar.a(true)).iterator();
            while (it20.hasNext()) {
                or1.a aVar16 = (or1.a) it20.next();
                if (!aVar16.f321483m) {
                    arrayList4.add(aVar16);
                    List arrayList5 = (List) map2.get(Integer.valueOf(aVar16.f321482l));
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList();
                        map2.put(Integer.valueOf(aVar16.f321482l), arrayList5);
                    }
                    arrayList5.add(aVar16);
                }
            }
            Iterator it21 = map2.keySet().iterator();
            while (it21.hasNext()) {
                int iIntValue2 = ((Integer) it21.next()).intValue();
                List list2 = (List) map2.get(Integer.valueOf(iIntValue2));
                or1.b bVar4 = bVar;
                if (iIntValue2 == bVar4.f321490c || list2.size() <= 1) {
                    Iterator it22 = list2.iterator();
                    while (it22.hasNext()) {
                        cVar.b((or1.a) it22.next());
                    }
                } else {
                    Iterator it23 = list2.iterator();
                    while (it23.hasNext()) {
                        ((or1.a) it23.next()).f321483m = true;
                    }
                }
                bVar = bVar4;
            }
            or1.b bVar5 = bVar;
            if (arrayList4.size() > 0) {
                Iterator it24 = arrayList4.iterator();
                while (it24.hasNext()) {
                    or1.a aVar17 = (or1.a) it24.next();
                    ((sr1.c) this.f91385o).i(aVar17, j16);
                    o(aVar17, j16);
                }
            }
            this.f91387q = null;
            this.f91388r = 0;
            ((sr1.c) this.f91385o).g();
            bVar5.f(aVar);
            n(aVar, j16);
            ((sr1.c) this.f91385o).h(aVar, j16);
            ((sr1.c) this.f91385o).e(aVar, j16, false);
        }
        if (zr1.a.k(str3)) {
            StringBuilder sb9 = new StringBuilder();
            String str6 = aVar.f321485o;
            sb9.append(str6 == null ? str : str6);
            sb9.append(",");
            sb9.append(aVar.f321484n);
            r4Var.putString("FINDER_LASTEST_ENTER_METHOD", sb9.toString());
        }
    }

    @Override // oq1.c
    public void d1(Fragment fragment) {
        final or1.a aVarD;
        m2.j("Amoeba.PageEventMonitor", "[onFragmentResume] fragment : " + fragment, null);
        if (fragment == null || !kq1.a.ya().Ta()) {
            return;
        }
        as1.a.a(fragment);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z16 = fragment instanceof VASCommonFragment;
        or1.b bVar = this.f91383m;
        if (z16) {
            aVarD = bVar.d(((VASCommonFragment) fragment).f197740p, true);
            aVarD.f321476f = zr1.a.l(fragment);
        } else {
            aVarD = bVar.d(fragment, true);
        }
        if (aVarD == null) {
            return;
        }
        FragmentActivity activity = fragment.getActivity();
        m2.j("Amoeba.PageEventMonitor", "[fragmentAppear] page : %s, isInVasNow : %b", aVarD, Boolean.valueOf((activity != null && (activity instanceof VASLauncher)) ? ((VASLauncher) activity).f197766f : false));
        if (aVarD.f321476f) {
            final e eVarFa = e.fa();
            eVarFa.getClass();
            if (!ar1.a.a().c(new or1.a(fragment))) {
                eVarFa.f339256n.add(fragment);
                m2.j("Amoeba.ViewExposeMonitor", "[subPageIn] subPage : " + fragment, null);
            }
            i.a(new Runnable() { // from class: qr1.e$$h
                @Override // java.lang.Runnable
                public final void run() {
                    eVarFa.Ia(2);
                }
            });
        } else {
            e.fa().sa(fragment);
        }
        f fVar = kq1.a.ya().f293567m;
        if (fVar != null && !ar1.a.a().c(aVarD)) {
            fVar.k(aVarD.f321471a, br1.a.k(aVarD) <= 0 ? aVarD.f321473c : String.valueOf(br1.a.k(aVarD)));
        }
        q3 q3Var = this.f91395y;
        Message messageObtainMessage = q3Var.obtainMessage(1005);
        messageObtainMessage.obj = j.d(aVarD, 0, Long.valueOf(jCurrentTimeMillis));
        q3Var.sendMessage(messageObtainMessage);
        this.f91389s.a(fragment, aVarD, new cs1.a() { // from class: com.tencent.mm.plugin.datareport.monitor.adapter.page.a$$a
            @Override // cs1.a
            public final void a(Object obj) {
                this.f91397a.q(aVarD, jCurrentTimeMillis);
            }
        });
    }

    @Override // kr1.a, ur1.b
    public void h(Fragment fragment) {
        or1.a aVarD;
        m2.j("Amoeba.PageEventMonitor", "[onDestroy] fragment : " + fragment, null);
        if (fragment == null || !kq1.a.ya().Ta() || (aVarD = this.f91383m.d(fragment, true)) == null) {
            return;
        }
        m2.j("Amoeba.PageEventMonitor", "[fragmentDestroy] page : " + aVarD, null);
        br1.a.p(fragment);
        q(aVarD, System.currentTimeMillis());
    }

    @Override // kr1.a
    public void j(Activity activity) {
        super.j(activity);
        final or1.a aVarD = this.f91383m.d(activity, true);
        this.f91395y.post(new Runnable() { // from class: com.tencent.mm.plugin.datareport.monitor.adapter.page.a$$c
            @Override // java.lang.Runnable
            public final void run() {
                this.f91403d.f91393w = aVarD;
            }
        });
    }

    public final void k(Activity activity, final long j16) {
        nr1.d dVar;
        Fragment fragment;
        if (activity == null || !kq1.a.ya().Ta()) {
            return;
        }
        this.C = false;
        if (!a3.q()) {
            StringBuilder sb6 = new StringBuilder();
            cr1.b bVarJ = br1.a.j(activity, false);
            Map map = bVarJ != null ? bVarJ.f205508e : null;
            if (map != null) {
                for (String str : map.keySet()) {
                    sb6.append("|");
                    sb6.append(str);
                    sb6.append(":");
                    Object obj = map.get(str);
                    Objects.requireNonNull(obj);
                    sb6.append(Base64.encodeToString(obj.toString().getBytes(StandardCharsets.UTF_8), 0));
                }
            }
            r4 r4Var = this.f91382i;
            r4Var.putString("mmkv_key_op_page_events", r4Var.getString("mmkv_key_op_page_events", "") + ";2," + j16 + "," + activity.getTaskId() + "," + activity.getClass().getSimpleName() + "," + activity.hashCode() + "," + br1.a.k(activity) + "," + br1.a.b(activity) + "," + ((Object) sb6));
            return;
        }
        final or1.a aVarD = this.f91383m.d(activity, true);
        if (aVarD == null) {
            return;
        }
        m2.j("Amoeba.PageEventMonitor", "[activityResumed] page : " + aVarD, null);
        as1.a.a(activity);
        nr1.d dVar2 = nr1.d.f313412d;
        if (nr1.d.f313421p) {
            if (nr1.d.f313424s == null) {
                nr1.d.f313424s = Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_data_report_sdk_close_open_fragment_magic_window, true));
                m2.j("Amoeba.FragmentEventMonitor", "isFilterMagicWindowDevice : " + nr1.d.f313424s, null);
            }
            Boolean bool = nr1.d.f313424s;
            if ((bool != null ? bool.booleanValue() : false) && oj.s0() && oj.P(activity)) {
                m2.j("Amoeba.FragmentEventMonitor", "onFragmentActivityResume " + activity.getClass().getSimpleName() + " isExpandStatus", null);
            } else {
                m2.j("Amoeba.FragmentEventMonitor", "onFragmentActivityResume ".concat(activity.getClass().getSimpleName()), null);
                ArrayList arrayList = new ArrayList();
                Iterator it = nr1.d.f313417i.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    dVar = nr1.d.f313412d;
                    if (!zHasNext) {
                        break;
                    }
                    nr1.b bVar = (nr1.b) nr1.d.f313415g.get((Integer) it.next());
                    if (bVar != null && (fragment = (Fragment) bVar.f313400a.get()) != null && !dVar.o(fragment) && fragment.getContext() != null) {
                        Context context = fragment.getContext();
                        if ((context != null ? context.hashCode() : 0) != activity.hashCode()) {
                            bVar.f313405f = true;
                            arrayList.add(fragment);
                        }
                    }
                }
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    dVar.s((Fragment) it5.next(), false);
                }
                arrayList.clear();
                dVar2.e(activity);
            }
        }
        e.fa().sa(activity);
        kq1.a aVarYa = kq1.a.ya();
        aVarYa.getClass();
        Window window = activity.getWindow();
        if (window != null) {
            aVarYa.f293570p = new WeakReference(window);
        }
        f fVar = kq1.a.ya().f293567m;
        if (fVar != null && !ar1.a.a().c(aVarD)) {
            fVar.k(aVarD.f321471a, br1.a.k(aVarD) <= 0 ? aVarD.f321473c : String.valueOf(br1.a.k(aVarD)));
        }
        q3 q3Var = this.f91395y;
        Message messageObtainMessage = q3Var.obtainMessage(1003);
        messageObtainMessage.obj = j.c(aVarD, Long.valueOf(j16));
        q3Var.sendMessage(messageObtainMessage);
        this.f91389s.a(activity, aVarD, new cs1.a() { // from class: com.tencent.mm.plugin.datareport.monitor.adapter.page.a$$e
            @Override // cs1.a
            public final void a(Object obj2) {
                this.f91407a.q(aVarD, j16);
            }
        });
    }

    public final void l(long j16, boolean z16, boolean z17, boolean z18) {
        boolean z19;
        List list;
        boolean z26;
        if (this.f91385o == null || this.f91384n) {
            return;
        }
        this.f91384n = true;
        or1.a aVar = this.f91390t;
        List list2 = this.f91386p;
        or1.b bVar = this.f91383m;
        if (aVar == null) {
            list = list2;
            z19 = false;
        } else {
            or1.a aVar2 = this.f91391u;
            z19 = (aVar2 == null || aVar.f321482l == aVar2.f321482l) ? false : true;
            m2.j("Amoeba.PageEventMonitor", "[checkAndFixPageStackWhenAppIn] isTaskChange : " + z19 + ", mLastResumedPage : " + this.f91391u + ", mCurStartedPage : " + this.f91390t + ", isSubjectiveToBack : " + z17 + ", isEnterRecntApps : " + z18, null);
            int i16 = this.f91390t.f321482l;
            bVar.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) bVar.f321488a.a(false)).iterator();
            while (it.hasNext()) {
                or1.a aVar3 = (or1.a) it.next();
                if (aVar3.f321482l == i16) {
                    aVar3.f321483m = false;
                    arrayList.add(aVar3);
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    or1.a aVar4 = (or1.a) it5.next();
                    int i17 = aVar4.f321482l;
                    or1.a aVar5 = this.f91390t;
                    Iterator it6 = it5;
                    if (i17 == aVar5.f321482l && !aVar4.f321476f && !aVar4.d(aVar5)) {
                        aVar4.f321484n = this.f91390t.f321482l != bVar.f321490c && (z17 || z18);
                        if (!l.e(aVar4.f321485o)) {
                            aVar4.f321485o = "app_switch";
                        }
                        if (aVar4.f321484n) {
                            m2.j("Amoeba.PageEventMonitor", "[checkAndFixPageStack] background mutil task, stackPage : " + aVar4.f321473c, null);
                        }
                    }
                    it5 = it6;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it7 = ((ArrayList) list2).iterator();
            while (it7.hasNext()) {
                h65.b bVar2 = (h65.b) it7.next();
                if (bVar2 != null) {
                    List list3 = list2;
                    arrayList2.add((or1.a) bVar2.a(0));
                    or1.a aVar6 = (or1.a) bVar2.a(0);
                    if (aVar6 != null) {
                        int i18 = aVar6.f321482l;
                        int i19 = this.f91390t.f321482l;
                        if (i18 != i19) {
                            it7.remove();
                        } else if (!aVar6.f321476f) {
                            aVar6.f321484n = i19 != bVar.f321490c && (z17 || z18);
                            if (!l.e(aVar6.f321485o)) {
                                aVar6.f321485o = "app_switch";
                            }
                            if (aVar6.f321484n) {
                                m2.j("Amoeba.PageEventMonitor", "[checkAndFixPageStack] background mutil task, backgroundEventBufferPage : " + aVar6.f321473c, null);
                            }
                        }
                    }
                    list2 = list3;
                }
            }
            list = list2;
            or1.a aVar7 = this.f91390t;
            if (!aVar7.f321476f) {
                aVar7.f321484n = aVar7.f321482l != bVar.f321490c && (z17 || z18);
                if (!l.e(aVar7.f321485o)) {
                    this.f91390t.f321485o = "app_switch";
                }
                if (this.f91390t.f321484n) {
                    m2.j("Amoeba.PageEventMonitor", "[checkAndFixPageStack] background mutil task, mCurStartedPage : " + this.f91390t.f321473c, null);
                }
            }
            if (!z17 && !z18) {
                if (l.c(this.f91390t.f321473c, "LauncherUI")) {
                    this.C = true;
                }
                if (zr1.a.k(this.f91390t.f321473c)) {
                    or1.a aVar8 = this.f91390t;
                    aVar8.f321484n = false;
                    aVar8.f321485o = "screen_switch";
                    r4 r4Var = this.f91382i;
                    String string = r4Var.getString("FINDER_LASTEST_ENTER_METHOD", "");
                    if (!l.e(string)) {
                        try {
                            String[] strArrSplit = string.split(",");
                            if (Boolean.parseBoolean(strArrSplit[1])) {
                                this.f91390t.f321486p = "mutil_task";
                            } else {
                                this.f91390t.f321486p = strArrSplit[0];
                            }
                        } catch (Exception unused) {
                        }
                    }
                    StringBuilder sb6 = new StringBuilder();
                    String str = this.f91390t.f321485o;
                    sb6.append(str != null ? str : "");
                    sb6.append(",");
                    sb6.append(this.f91390t.f321484n);
                    r4Var.putString("FINDER_LASTEST_ENTER_METHOD", sb6.toString());
                }
            }
            if (z19) {
                ArrayList arrayList3 = new ArrayList();
                if (!arrayList.isEmpty()) {
                    Iterator it8 = arrayList.iterator();
                    while (it8.hasNext()) {
                        or1.a aVar9 = (or1.a) it8.next();
                        if (aVar9.f321482l == this.f91390t.f321482l) {
                            Iterator it9 = arrayList2.iterator();
                            while (true) {
                                if (it9.hasNext()) {
                                    if (((or1.a) it9.next()).d(aVar9)) {
                                        z26 = false;
                                        break;
                                    }
                                } else {
                                    z26 = true;
                                    break;
                                }
                            }
                            if (z26 && !aVar9.f321483m) {
                                arrayList3.add(aVar9);
                            }
                        }
                    }
                }
                or1.a aVarE = bVar.e();
                f fVar = kq1.a.ya().f293567m;
                if (fVar != null) {
                    if (aVarE != null) {
                        fVar.l(aVarE, j16);
                    } else {
                        fVar.l(this.f91390t, j16);
                    }
                }
                ((sr1.c) this.f91385o).b(j16, z16, true);
                this.f91388r = 0;
                this.f91387q = null;
                if (!arrayList3.isEmpty()) {
                    for (int size = arrayList3.size() - 1; size >= 0; size--) {
                        or1.a aVar10 = (or1.a) arrayList3.get(size);
                        if (aVar10 != null && this.f91387q == null) {
                            n(aVar10, j16);
                        }
                    }
                    Iterator it10 = arrayList3.iterator();
                    while (it10.hasNext()) {
                        or1.a aVar11 = (or1.a) it10.next();
                        ((sr1.c) this.f91385o).h(aVar11, j16);
                        if (aVar11.d(aVarE)) {
                            ((sr1.c) this.f91385o).e(aVar11, j16, false);
                        }
                    }
                }
            }
        }
        m2.j("Amoeba.PageEventMonitor", "[appBackToFront] time : " + j16 + ", isTaskChange : " + z19 + ", processName : " + ((vg0.c) j1.p().a()).f381488a, null);
        if (!z19) {
            ((sr1.c) this.f91385o).b(j16, z16, false);
        }
        ArrayList arrayList4 = (ArrayList) list;
        if (arrayList4.isEmpty()) {
            return;
        }
        Iterator it11 = arrayList4.iterator();
        while (it11.hasNext()) {
            h65.b bVar3 = (h65.b) it11.next();
            or1.a aVar12 = (or1.a) bVar3.a(0);
            if (aVar12 != null) {
                int iIntValue = ((Integer) bVar3.a(1)).intValue();
                if (iIntValue == 0) {
                    s(aVar12);
                    bVar.a(aVar12);
                    ((sr1.c) this.f91385o).e(aVar12, j16, true);
                } else if (iIntValue == 1) {
                    if (aVar12.f321487q != this.f91390t.f321471a) {
                        ((sr1.c) this.f91385o).f(aVar12, j16, true);
                    }
                } else if (iIntValue == 2) {
                    c0(aVar12, j16);
                }
                m2.j("Amoeba.PageEventMonitor", "[appBackToFront] replenish, eventType : %d, page : %s", Integer.valueOf(iIntValue), aVar12.f321473c);
            }
        }
        arrayList4.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0324 A[LOOP:2: B:87:0x031e->B:89:0x0324, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(long r23, java.lang.Boolean r25) {
        /*
            Method dump skipped, instructions count: 815
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.datareport.monitor.adapter.page.a.m(long, java.lang.Boolean):void");
    }

    public final void n(or1.a aVar, long j16) {
        int iB;
        if (aVar != null && (iB = br1.a.b(aVar)) > 0) {
            int i16 = this.f91388r;
            if (i16 == 0) {
                ((sr1.c) this.f91385o).c(aVar, j16);
                this.f91388r = iB;
                this.f91387q = aVar;
            } else if (iB != i16) {
                ((sr1.c) this.f91385o).d(this.f91387q, j16);
                ((sr1.c) this.f91385o).c(aVar, j16);
                this.f91388r = iB;
                this.f91387q = aVar;
            }
        }
    }

    public final void o(or1.a aVar, long j16) {
        or1.a aVar2;
        int iB;
        or1.a aVar3;
        if (aVar == null || (aVar2 = this.f91387q) == null || !aVar2.d(aVar)) {
            return;
        }
        ((sr1.c) this.f91385o).d(aVar, j16);
        ArrayList arrayList = (ArrayList) this.f91383m.b(true);
        if (arrayList.isEmpty()) {
            iB = 0;
            aVar3 = null;
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                aVar3 = (or1.a) it.next();
                if (!aVar3.d(this.f91387q) && (iB = br1.a.b(aVar3)) > 0) {
                    break;
                }
            }
            iB = 0;
            aVar3 = null;
        }
        if (aVar3 == null) {
            this.f91388r = 0;
            this.f91387q = null;
        } else {
            ((sr1.c) this.f91385o).c(aVar3, j16);
            this.f91388r = iB;
            this.f91387q = aVar3;
        }
    }

    @Override // kr1.a, tr1.b
    public void onActivityCreated(Activity activity, Bundle bundle) {
        super.onActivityCreated(activity, bundle);
        m2.j("Amoeba.PageEventMonitor", "[onActivityCreated] activity : " + activity, null);
        try {
            mq1.c cVar = (mq1.c) activity.getClass().getAnnotation(mq1.c.class);
            if (cVar == null) {
                return;
            }
            int iScene = cVar.scene();
            g0 g0Var = g0.INSTANCE;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(iScene);
            sb6.append(',');
            boolean z16 = x8.f182599a;
            sb6.append(System.currentTimeMillis());
            g0Var.kvStat(13312, sb6.toString());
        } catch (Exception e16) {
            m2.e("MicroMsg.AnnotationReportParser", "[onCreate] throw Exception : " + e16.getMessage(), null);
        }
    }

    @Override // kr1.a, tr1.b
    public void onActivityDestroyed(Activity activity) {
        or1.b bVar;
        or1.a aVarD;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        super.onActivityDestroyed(activity);
        m2.j("Amoeba.PageEventMonitor", "[onActivityDestroyed] activity : " + activity, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (kq1.a.ya().Ta() && (aVarD = (bVar = this.f91383m).d(activity, true)) != null) {
            m2.j("Amoeba.PageEventMonitor", "[activityDestroy] page : " + aVarD, null);
            br1.a.p(activity);
            q(aVarD, jCurrentTimeMillis);
            if ((activity instanceof FragmentActivity) && (supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager()) != null && (fragments = supportFragmentManager.getFragments()) != null && fragments.size() > 0) {
                for (Fragment fragment : fragments) {
                    or1.a aVarD2 = bVar.d(fragment, true);
                    if (aVarD2 != null) {
                        m2.j("Amoeba.PageEventMonitor", "[activityDestroy] subPage : " + aVarD2, null);
                        br1.a.p(fragment);
                        q(aVarD2, jCurrentTimeMillis);
                    }
                }
            }
            this.B.put(Integer.valueOf(activity.hashCode()), 0);
        }
    }

    @Override // kr1.a, tr1.b
    public void onActivityPaused(Activity activity) {
        super.onActivityPaused(activity);
        m2.j("Amoeba.PageEventMonitor", "[onActivityPaused] activity : " + activity, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (kq1.a.ya().Ta()) {
            if (a3.q()) {
                or1.a aVarD = this.f91383m.d(activity, true);
                if (aVarD == null) {
                    return;
                }
                m2.j("Amoeba.PageEventMonitor", "[activityPaused] page : " + aVarD, null);
                return;
            }
            StringBuilder sb6 = new StringBuilder();
            cr1.b bVarJ = br1.a.j(activity, false);
            Map map = bVarJ != null ? bVarJ.f205508e : null;
            if (map != null) {
                for (String str : map.keySet()) {
                    sb6.append("|");
                    sb6.append(str);
                    sb6.append(":");
                    Object obj = map.get(str);
                    Objects.requireNonNull(obj);
                    sb6.append(Base64.encodeToString(obj.toString().getBytes(StandardCharsets.UTF_8), 0));
                }
            }
            r4 r4Var = this.f91382i;
            r4Var.putString("mmkv_key_op_page_events", r4Var.getString("mmkv_key_op_page_events", "") + ";3," + jCurrentTimeMillis + "," + activity.getTaskId() + "," + activity.getClass().getSimpleName() + "," + activity.hashCode() + "," + br1.a.k(activity) + "," + br1.a.b(activity) + "," + ((Object) sb6));
        }
    }

    @Override // kr1.a, tr1.b
    public void onActivityResumed(Activity activity) {
        super.onActivityResumed(activity);
        m2.j("Amoeba.PageEventMonitor", "[onActivityResumed] activity : " + activity, null);
        k(activity, System.currentTimeMillis());
    }

    @Override // kr1.a, tr1.b
    public void onActivityStarted(Activity activity) {
        super.onActivityStarted(activity);
        m2.j("Amoeba.PageEventMonitor", "[onActivityStarted] activity : " + activity, null);
        final or1.a aVarD = this.f91383m.d(activity, true);
        if (this.C && zr1.a.k(aVarD.f321473c)) {
            aVarD.f321484n = false;
            aVarD.f321486p = aVarD.f321485o;
            aVarD.f321485o = "screen_switch";
            StringBuilder sb6 = new StringBuilder();
            String str = aVarD.f321485o;
            if (str == null) {
                str = "";
            }
            sb6.append(str);
            sb6.append(",");
            sb6.append(aVarD.f321484n);
            this.f91382i.putString("FINDER_LASTEST_ENTER_METHOD", sb6.toString());
        }
        this.f91395y.post(new Runnable() { // from class: com.tencent.mm.plugin.datareport.monitor.adapter.page.a$$f
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.f91410d;
                if (aVar.f91384n) {
                    return;
                }
                aVar.f91390t = aVarD;
            }
        });
    }

    @Override // kr1.a, tr1.b
    public void onActivityStopped(Activity activity) {
        super.onActivityStopped(activity);
        m2.j("Amoeba.PageEventMonitor", "[onActivityStopped] activity : " + activity, null);
    }

    public final void p() throws NumberFormatException {
        int i16;
        int i17;
        if (a3.q()) {
            r4 r4Var = this.f91382i;
            String string = r4Var.getString("mmkv_key_op_page_events", "");
            if (l.e(string)) {
                return;
            }
            r4Var.putString("mmkv_key_op_page_events", "");
            for (String str : string.split(";")) {
                try {
                    String[] strArrSplit = str.split(",");
                    try {
                        i16 = Integer.parseInt(strArrSplit[5]);
                    } catch (Exception unused) {
                        i16 = 0;
                    }
                    try {
                        i17 = Integer.parseInt(strArrSplit[6]);
                    } catch (Exception unused2) {
                        i17 = 0;
                    }
                    HashMap map = new HashMap();
                    char c16 = 1;
                    try {
                        String[] strArrSplit2 = strArrSplit[7].split("\\|");
                        int length = strArrSplit2.length;
                        int i18 = 0;
                        while (i18 < length) {
                            String str2 = strArrSplit2[i18];
                            if (!l.e(str2)) {
                                String[] strArrSplit3 = str2.split(":");
                                map.put(strArrSplit3[0], new String(Base64.decode(strArrSplit3[c16], 0), StandardCharsets.UTF_8));
                            }
                            i18++;
                            c16 = 1;
                        }
                    } catch (Exception unused3) {
                    }
                    int i19 = Integer.parseInt(strArrSplit[4]);
                    String str3 = strArrSplit[3];
                    br1.a.r(new or1.a(i19, str3, str3), map);
                    if (Integer.parseInt(strArrSplit[0]) == 2) {
                        R(Long.parseLong(strArrSplit[1]), strArrSplit[3], Integer.parseInt(strArrSplit[4]), i16, i17, Integer.parseInt(strArrSplit[2]));
                    } else if (Integer.parseInt(strArrSplit[0]) == 3) {
                        b0(Long.parseLong(strArrSplit[1]), strArrSplit[3], Integer.parseInt(strArrSplit[4]), i16, i17, Integer.parseInt(strArrSplit[2]));
                    }
                } catch (Exception unused4) {
                }
            }
        }
    }

    public final void q(final or1.a aVar, final long j16) {
        if (aVar == null) {
            return;
        }
        q3 q3Var = this.f91395y;
        q3Var.post(new Runnable() { // from class: com.tencent.mm.plugin.datareport.monitor.adapter.page.a$$b
            @Override // java.lang.Runnable
            public final void run() {
                or1.a aVar2;
                a aVar3 = this.f91400d;
                or1.b bVar = aVar3.f91383m;
                or1.c cVar = bVar.f321488a;
                Iterator it = ((ArrayList) cVar.a(true)).iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    aVar2 = aVar;
                    if (!zHasNext) {
                        break;
                    }
                    or1.a aVar4 = (or1.a) it.next();
                    if (aVar2.d(aVar4)) {
                        cVar.b(aVar4);
                    }
                }
                ArrayList arrayList = new ArrayList();
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) bVar.f321489b;
                Iterator it5 = copyOnWriteArrayList.iterator();
                while (it5.hasNext()) {
                    or1.a aVar5 = (or1.a) it5.next();
                    if (aVar5.d(aVar2)) {
                        arrayList.add(aVar5);
                    }
                }
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    copyOnWriteArrayList.remove((or1.a) it6.next());
                }
                sr1.a aVar6 = aVar3.f91385o;
                boolean z16 = aVar2.f321476f;
                long j17 = j16;
                ((sr1.c) aVar6).f(aVar2, j17, z16);
                ((sr1.c) aVar3.f91385o).i(aVar2, j17);
                aVar3.o(aVar2, j17);
            }
        });
        Message messageObtainMessage = q3Var.obtainMessage(1006);
        messageObtainMessage.obj = j.c(aVar, Long.valueOf(j16));
        q3Var.sendMessageDelayed(messageObtainMessage, 10000L);
    }

    public final void s(or1.a aVar) {
        int i16;
        int i17;
        cr1.b bVarJ;
        if (aVar == null) {
            return;
        }
        cr1.b bVarJ2 = br1.a.j(aVar, false);
        ar1.b bVar = null;
        boolean zE = l.e(bVarJ2 == null ? null : bVarJ2.f205505b);
        String str = aVar.f321473c;
        if (zE && (bVarJ = br1.a.j(aVar, true)) != null && !l.e(str)) {
            bVarJ.f205505b = str;
        }
        cr1.b bVarJ3 = br1.a.j(aVar, true);
        if (bVarJ3 != null) {
            String str2 = aVar.f321481k;
            if (!l.e(str2)) {
                bVarJ3.f205506c = str2;
            }
        }
        ar1.a aVarA = ar1.a.a();
        if (l.e(str)) {
            aVarA.getClass();
        } else {
            bVar = (ar1.b) ((HashMap) aVarA.f8783a).get(str);
        }
        if (bVar != null) {
            cr1.b bVarJ4 = br1.a.j(aVar, true);
            if (bVarJ4 != null && (i17 = bVar.f8790a) > 0) {
                bVarJ4.f205504a = i17;
            }
            cr1.b bVarJ5 = br1.a.j(aVar, true);
            if (bVarJ5 != null && (i16 = bVar.f8791b) > 0) {
                bVarJ5.f205507d = i16;
            }
            br1.a.s(aVar, bVar.f8793d, 0, bVar.f8794e, false, false);
        }
    }

    public final void t(int i16, or1.a aVar, long j16) {
        if (aVar == null || this.f91385o == null || !kq1.a.ya().Ta()) {
            return;
        }
        m2.j("Amoeba.PageEventMonitor", "[fragmentEvent] eventType " + i16 + ", page : " + aVar, null);
        if (!aVar.f321476f) {
            if (i16 == 0) {
                c0(aVar, j16);
                return;
            }
            return;
        }
        if (ar1.a.a().c(aVar)) {
            return;
        }
        if (this.f91384n) {
            if (i16 == 0) {
                s(aVar);
                this.f91383m.a(aVar);
                ((sr1.c) this.f91385o).e(aVar, j16, true);
                return;
            } else {
                if (i16 == 1) {
                    ((sr1.c) this.f91385o).f(aVar, j16, true);
                    return;
                }
                return;
            }
        }
        List list = this.f91386p;
        if (i16 == 0) {
            ((ArrayList) list).add(j.c(aVar, 0));
        } else if (i16 == 1) {
            ((ArrayList) list).add(j.c(aVar, 1));
        }
    }

    @Override // oq1.c
    public void t4(Fragment fragment) {
        or1.a aVarD;
        m2.j("Amoeba.PageEventMonitor", "[onFragmentPause] fragment : " + fragment, null);
        if (fragment == null || !kq1.a.ya().Ta()) {
            return;
        }
        boolean z16 = fragment instanceof VASCommonFragment;
        or1.b bVar = this.f91383m;
        if (z16) {
            aVarD = bVar.d(((VASCommonFragment) fragment).f197740p, false);
            aVarD.f321476f = zr1.a.l(fragment);
        } else {
            aVarD = bVar.d(fragment, false);
        }
        if (aVarD == null) {
            return;
        }
        m2.j("Amoeba.PageEventMonitor", "[fragmentDisappear] page [%s] ", aVarD);
        if (aVarD.f321476f) {
            final e eVarFa = e.fa();
            eVarFa.getClass();
            if (!ar1.a.a().c(new or1.a(fragment))) {
                eVarFa.f339256n.e(fragment);
                m2.j("Amoeba.ViewExposeMonitor", "[subPageOut] subPage : " + fragment, null);
            }
            i.a(new Runnable() { // from class: qr1.e$$k
                @Override // java.lang.Runnable
                public final void run() {
                    eVarFa.Ia(2);
                }
            });
        }
        q3 q3Var = this.f91395y;
        Message messageObtainMessage = q3Var.obtainMessage(1005);
        messageObtainMessage.obj = j.d(aVarD, 1, Long.valueOf(System.currentTimeMillis()));
        q3Var.sendMessage(messageObtainMessage);
    }

    public void u(long j16, boolean z16, Activity activity, boolean z17, boolean z18) {
        if (kq1.a.ya().Ta()) {
            m2.j("Amoeba.PageEventMonitor", "[onAppIn]", null);
            q3 q3Var = this.f91395y;
            Message messageObtainMessage = q3Var.obtainMessage(1001);
            messageObtainMessage.obj = j.e(Long.valueOf(j16), Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(z18));
            q3Var.sendMessage(messageObtainMessage);
            final e eVarFa = e.fa();
            eVarFa.getClass();
            i.c(new Runnable() { // from class: qr1.e$$b
                @Override // java.lang.Runnable
                public final void run() {
                    e eVar = eVarFa;
                    if (eVar.f339260r) {
                        return;
                    }
                    eVar.f339260r = true;
                    bs1.a aVar = eVar.f339251f;
                    aVar.iterator();
                    while (aVar.hasNext()) {
                        eVar.Ma((View) aVar.next(), 3);
                    }
                    eVar.Ia(3);
                }
            });
            if (activity == null || this.f91384n) {
                return;
            }
            this.f91390t = this.f91383m.d(activity, true);
        }
    }

    public void v(long j16, boolean z16, Activity activity, boolean z17) {
        if (kq1.a.ya().Ta()) {
            m2.j("Amoeba.PageEventMonitor", "[onAppOut] isSubjectiveToBack : " + z17, null);
            q3 q3Var = this.f91395y;
            Message messageObtainMessage = q3Var.obtainMessage(1002);
            messageObtainMessage.obj = j.c(Long.valueOf(j16), Boolean.valueOf(z16));
            q3Var.sendMessage(messageObtainMessage);
            final e eVarFa = e.fa();
            eVarFa.getClass();
            i.a(new Runnable() { // from class: qr1.e$$r
                @Override // java.lang.Runnable
                public final void run() {
                    e eVar = eVarFa;
                    if (eVar.f339260r) {
                        bs1.a aVar = eVar.f339251f;
                        aVar.iterator();
                        while (aVar.hasNext()) {
                            eVar.Na((View) aVar.next(), 3);
                        }
                        bs1.a aVar2 = eVar.f339258p;
                        aVar2.iterator();
                        while (aVar2.hasNext()) {
                            eVar.Na((View) aVar2.next(), 3);
                        }
                        ((ArrayList) aVar2.f17719d).clear();
                        ((WeakHashMap) eVar.f339259q).clear();
                        eVar.f339260r = false;
                    }
                }
            });
        }
    }
}
