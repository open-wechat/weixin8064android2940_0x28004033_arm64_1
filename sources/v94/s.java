package v94;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Message;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.autogen.events.OnEnterTopStoryTabEvent;
import com.tencent.mm.autogen.events.OnHellMsgHappenEvent;
import com.tencent.mm.autogen.events.OnQuitTopStoryTabEvent;
import com.tencent.mm.autogen.events.OnSwitchTopStoryTabEvent;
import com.tencent.mm.autogen.events.OnTopStoryAppInEvent;
import com.tencent.mm.autogen.events.OnTopStoryAppOutEvent;
import com.tencent.mm.autogen.events.UpdateSdkSessionIdEvent;
import com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeAffinityUI;
import com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeUI;
import com.tencent.mm.plugin.topstory.ui.report.TopStoryReport$onHellMsgEvent$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import dl.fn;
import dl.gn;
import dl.hn;
import dl.nm;
import dl.wm;
import dl.zm;
import dl.zz;
import h65.j;
import h94.y;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import v94.s;

/* loaded from: classes9.dex */
public final class s {

    /* renamed from: b */
    public static m f380465b;

    /* renamed from: e */
    public static boolean f380468e;

    /* renamed from: f */
    public static boolean f380469f;

    /* renamed from: h */
    public static WeakReference f380471h;

    /* renamed from: i */
    public static String f380472i;

    /* renamed from: j */
    public static boolean f380473j;

    /* renamed from: l */
    public static boolean f380475l;

    /* renamed from: m */
    public static final TopStoryReport$onHellMsgEvent$1 f380476m;

    /* renamed from: a */
    public static final s f380464a = new s();

    /* renamed from: c */
    public static final Map f380466c = new LinkedHashMap();

    /* renamed from: d */
    public static final Object f380467d = new Object();

    /* renamed from: g */
    public static String f380470g = "";

    /* renamed from: k */
    public static int f380474k = -1;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.topstory.ui.report.TopStoryReport$onHellMsgEvent$1] */
    static {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f380476m = new IListener<OnHellMsgHappenEvent>(b0Var) { // from class: com.tencent.mm.plugin.topstory.ui.report.TopStoryReport$onHellMsgEvent$1
            {
                this.__eventId = -1998590621;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                OnHellMsgHappenEvent event = (OnHellMsgHappenEvent) iEvent;
                o.g(event, "event");
                wm wmVar = event.f51923g;
                if (wmVar == null || !s.f380464a.e(wmVar.f214475b)) {
                    return false;
                }
                y yVar = (y) n0.c(y.class);
                String eventName = wmVar.f214474a;
                o.f(eventName, "eventName");
                String pageName = wmVar.f214475b;
                o.f(pageName, "pageName");
                v94.y yVar2 = (v94.y) yVar;
                yVar2.getClass();
                m2.j("MicroMsg.TopStorySdkReportService", "[onHellPageEvent] " + eventName + '_' + pageName, null);
                q3 q3VarAa = yVar2.aa();
                Message messageObtainMessage = yVar2.aa().obtainMessage();
                messageObtainMessage.what = 1004;
                messageObtainMessage.obj = j.c(eventName, pageName);
                q3VarAa.sendMessage(messageObtainMessage);
                return false;
            }
        };
    }

    public static r94.a a(s sVar, boolean z16, boolean z17, int i16, Object obj) {
        Context context;
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        sVar.getClass();
        WeakReference weakReference = f380471h;
        if (weakReference == null || (context = (Context) weakReference.get()) == null) {
            return null;
        }
        if (z17) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            c1 c1VarA = zVar.a((AppCompatActivity) context).a(r94.d.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            return (r94.a) ((oh5.n) ((r94.d) c1VarA).f343654e).getValue();
        }
        if (z16) {
            d05.z zVar2 = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            c1 c1VarA2 = zVar2.a((AppCompatActivity) context).a(r94.d.class);
            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
            return ((r94.d) c1VarA2).f343653d;
        }
        d05.z zVar3 = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA3 = zVar3.a((AppCompatActivity) context).a(r94.d.class);
        kotlin.jvm.internal.o.f(c1VarA3, "get(...)");
        return ((r94.d) c1VarA3).B3(false);
    }

    public final String b() {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ComponentName componentName;
        Context applicationContext;
        try {
            Context context = a3.f181960a;
            Object systemService = (context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager == null || (runningTasks = activityManager.getRunningTasks(1)) == null || (runningTaskInfo = (ActivityManager.RunningTaskInfo) ph5.n0.X(runningTasks)) == null || (componentName = runningTaskInfo.baseActivity) == null) {
                return null;
            }
            return componentName.getClassName();
        } catch (Throwable th6) {
            m2.e("MicroMsg.TopStoryReport", "isTopStoryForeground: ams is dead", th6);
        }
        return null;
    }

    public final oh5.l c(int i16) {
        q qVar = (q) ((LinkedHashMap) f380466c).get(Integer.valueOf(i16));
        if (qVar != null) {
            return new oh5.l(Long.valueOf(qVar.f380461a), Boolean.valueOf(qVar.f380462b));
        }
        return null;
    }

    public final Long d(int i16, long j16) {
        q qVar = (q) ((LinkedHashMap) f380466c).get(Integer.valueOf(i16));
        if (qVar == null) {
            return null;
        }
        long j17 = qVar.f380461a;
        if (j17 > 0) {
            return Long.valueOf(j16 - j17);
        }
        return null;
    }

    public final boolean e(String str) {
        if (str == null) {
            return false;
        }
        return kotlin.jvm.internal.o.b(str, i0.a(TopStoryHomeUI.class).d()) || kotlin.jvm.internal.o.b(str, i0.a(TopStoryHomeUI.class).g()) || kotlin.jvm.internal.o.b(str, i0.a(TopStoryHomeAffinityUI.class).d()) || kotlin.jvm.internal.o.b(str, i0.a(TopStoryHomeAffinityUI.class).g());
    }

    public final void f(String str) {
        String strA;
        m mVar = f380465b;
        if (mVar == null || !mVar.f380456b) {
            return;
        }
        oh5.l lVar = mVar.f380455a;
        if (lVar != null) {
            String strF = mVar.f();
            StringBuilder sb6 = new StringBuilder("doBackground: curTabCategory = ");
            Number number = (Number) lVar.f319907d;
            sb6.append(number.intValue());
            sb6.append(", isInNewLife = ");
            Boolean bool = (Boolean) lVar.f319908e;
            sb6.append(bool.booleanValue());
            sb6.append(", curActivity = ");
            String str2 = "";
            sb6.append(str == null ? "" : str);
            m2.j(strF, sb6.toString(), null);
            s sVar = f380464a;
            int iIntValue = number.intValue();
            boolean zBooleanValue = bool.booleanValue();
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            oh5.l lVarC = sVar.c(iIntValue);
            Long lD = sVar.d(iIntValue, jCurrentTimeMillis);
            long jLongValue = lD != null ? lD.longValue() : -1L;
            OnTopStoryAppOutEvent onTopStoryAppOutEvent = new OnTopStoryAppOutEvent();
            hn hnVar = onTopStoryAppOutEvent.f51934g;
            hnVar.f213047a = iIntValue;
            hnVar.f213048b = lVarC != null ? ((Number) lVarC.f319907d).longValue() : -1L;
            hnVar.f213049c = jCurrentTimeMillis;
            hnVar.f213050d = jLongValue;
            hnVar.f213051e = zBooleanValue;
            hnVar.f213052f = lVarC != null ? ((Boolean) lVarC.f319908e).booleanValue() : false;
            hnVar.f213054h = f380468e;
            hnVar.f213053g = lVarC != null ? ((Boolean) lVarC.f319908e).booleanValue() : false;
            hnVar.f213055i = f380474k;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str3 = f380472i;
            if (str3 == null) {
                str3 = "";
            }
            linkedHashMap.put("in_tab_reddot_info", str3);
            r94.a aVarA = a(sVar, false, false, 3, null);
            if (aVarA != null && (strA = aVarA.a()) != null) {
                str2 = strA;
            }
            linkedHashMap.put("out_tab_reddot_info", str2);
            hnVar.f213056j = linkedHashMap;
            onTopStoryAppOutEvent.e();
            q qVar = (q) ((LinkedHashMap) f380466c).get(Integer.valueOf(iIntValue));
            if (qVar != null) {
                qVar.f380461a = 0L;
            }
            StringBuilder sb7 = new StringBuilder("report newLife Background  curPso = ");
            sb7.append(iIntValue);
            sb7.append("  tabInTime = ");
            sb7.append(lVarC != null ? ((Number) lVarC.f319907d).longValue() : -1L);
            sb7.append(", tabStayTime = ");
            sb7.append(jLongValue);
            sb7.append(" isOpenMultiTask = [");
            sb7.append(f380468e);
            sb7.append("], isFromMultiTask = ");
            sb7.append(lVarC != null ? ((Boolean) lVarC.f319908e).booleanValue() : false);
            m2.j("MicroMsg.TopStoryReport", sb7.toString(), null);
        }
        mVar.f380456b = false;
    }

    public final void g(int i16, int i17, boolean z16, boolean z17) {
        m mVar = f380465b;
        if (mVar == null || mVar.f380457c != i.f380447f) {
            return;
        }
        mVar.f380455a = new oh5.l(Integer.valueOf(i17), Boolean.valueOf(z17));
        s sVar = f380464a;
        boolean z18 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        r94.a aVarA = a(sVar, true, false, 2, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("if_to_tab_have_tips_bubble", Boolean.valueOf(f380473j));
        linkedHashMap.put("in_tab_reddot_info", f380472i);
        String strA = aVarA != null ? aVarA.a() : null;
        f380472i = strA;
        linkedHashMap.put("out_tab_reddot_info", strA);
        if (aVarA != null) {
            sVar.o(aVarA, i17);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("if_to_tab_have_tips_bubble", Boolean.valueOf(f380473j));
        linkedHashMap2.put("in_tab_reddot_info", f380472i);
        sVar.m(i17, jCurrentTimeMillis, false);
        oh5.l lVarC = sVar.c(i16);
        Long lD = sVar.d(i16, jCurrentTimeMillis);
        long jLongValue = lD != null ? lD.longValue() : -1L;
        OnSwitchTopStoryTabEvent onSwitchTopStoryTabEvent = new OnSwitchTopStoryTabEvent();
        fn fnVar = onSwitchTopStoryTabEvent.f51932g;
        fnVar.f212818a = i16;
        fnVar.f212819b = i17;
        fnVar.f212821d = jCurrentTimeMillis;
        fnVar.f212822e = lVarC != null ? ((Number) lVarC.f319907d).longValue() : -1L;
        fnVar.f212823f = jLongValue;
        fnVar.f212824g = z16;
        fnVar.f212825h = z17;
        if (lVarC != null) {
            ((Boolean) lVarC.f319908e).booleanValue();
        }
        fnVar.f212826i = f380468e;
        fnVar.f212828k = linkedHashMap;
        fnVar.f212827j = linkedHashMap2;
        fnVar.f212820c = f380474k;
        onSwitchTopStoryTabEvent.e();
        q qVar = (q) ((LinkedHashMap) f380466c).get(Integer.valueOf(i16));
        if (qVar != null) {
            qVar.f380461a = 0L;
        }
        f380474k = i16;
        StringBuilder sb6 = new StringBuilder("report newLife SwitchTab  fromTab = ");
        sb6.append(i16);
        sb6.append(",  toTab = ");
        sb6.append(i17);
        sb6.append(", fromTabInTime = ");
        sb6.append(lVarC != null ? ((Number) lVarC.f319907d).longValue() : -1L);
        sb6.append(", fromTabStayTime = ");
        sb6.append(jLongValue);
        m2.j("MicroMsg.TopStoryReport", sb6.toString(), null);
        m2.j(mVar.f(), "doSwitchTab: fromTab = " + i16 + ", toTab = " + i17, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity r9, java.lang.String r10, int r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v94.s.h(com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, java.lang.String, int, boolean):void");
    }

    public final void i(int i16, boolean z16) {
        m mVar = f380465b;
        if (!(mVar instanceof o)) {
            if ((mVar == null || mVar.h(b())) ? false : true) {
                n("", false);
            }
        }
        if (f380469f && !kotlin.jvm.internal.o.b(f380470g, "")) {
            n(f380470g, true);
        }
        r94.a aVarA = a(this, false, true, 1, null);
        if (aVarA != null) {
            f380464a.o(aVarA, i16);
            f380472i = aVarA.a();
        }
        f380474k = -1;
        q qVar = (q) ((LinkedHashMap) f380466c).get(Integer.valueOf(i16));
        if (qVar != null) {
            OnEnterTopStoryTabEvent onEnterTopStoryTabEvent = new OnEnterTopStoryTabEvent();
            nm nmVar = onEnterTopStoryTabEvent.f51914g;
            nmVar.f213680a = i16;
            nmVar.f213681b = qVar.f380461a;
            nmVar.f213682c = z16;
            nmVar.f213683d = f380468e;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = f380472i;
            linkedHashMap.put("in_tab_reddot_info", str != null ? str : "");
            nmVar.f213684e = linkedHashMap;
            onEnterTopStoryTabEvent.e();
            m2.j("MicroMsg.TopStoryReport", "report newLife onTopStoryEnter  curPso = " + i16 + "  isOpenMultiTask = [" + f380468e + ']', null);
        }
    }

    public final void j(int i16, boolean z16) {
        String strA;
        boolean z17 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        oh5.l lVarC = c(i16);
        Long lD = d(i16, jCurrentTimeMillis);
        long jLongValue = lD != null ? lD.longValue() : -1L;
        OnQuitTopStoryTabEvent onQuitTopStoryTabEvent = new OnQuitTopStoryTabEvent();
        zm zmVar = onQuitTopStoryTabEvent.f51926g;
        zmVar.f214762a = i16;
        zmVar.f214763b = lVarC != null ? ((Number) lVarC.f319907d).longValue() : -1L;
        zmVar.f214764c = jCurrentTimeMillis;
        zmVar.f214765d = jLongValue;
        zmVar.f214766e = z16;
        zmVar.f214767f = lVarC != null ? ((Boolean) lVarC.f319908e).booleanValue() : false;
        zmVar.f214769h = f380468e;
        zmVar.f214768g = lVarC != null ? ((Boolean) lVarC.f319908e).booleanValue() : false;
        zmVar.f214770i = f380474k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = f380472i;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("in_tab_reddot_info", str);
        r94.a aVarA = a(f380464a, false, false, 3, null);
        if (aVarA != null && (strA = aVarA.a()) != null) {
            str2 = strA;
        }
        linkedHashMap.put("out_tab_reddot_info", str2);
        zmVar.f214771j = linkedHashMap;
        onQuitTopStoryTabEvent.e();
        StringBuilder sb6 = new StringBuilder("report newLife onTopStoryExit  curPso = ");
        sb6.append(i16);
        sb6.append(",  tabInTime = ");
        sb6.append(lVarC != null ? ((Number) lVarC.f319907d).longValue() : -1L);
        sb6.append(", tabStayTime = ");
        sb6.append(jLongValue);
        m2.j("MicroMsg.TopStoryReport", sb6.toString(), null);
    }

    public final void k(int i16, boolean z16, boolean z17) {
        boolean z18 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        m(i16, jCurrentTimeMillis, z17);
        r94.a aVarA = a(this, false, false, 3, null);
        if (aVarA != null) {
            f380464a.o(aVarA, i16);
            f380472i = aVarA.a();
        }
        OnTopStoryAppInEvent onTopStoryAppInEvent = new OnTopStoryAppInEvent();
        gn gnVar = onTopStoryAppInEvent.f51933g;
        gnVar.f212942a = i16;
        gnVar.f212943b = jCurrentTimeMillis;
        gnVar.f212944c = z16;
        gnVar.f212945d = z17;
        gnVar.f212947f = f380468e;
        gnVar.f212946e = z17;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = f380472i;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("in_tab_reddot_info", str);
        gnVar.f212948g = linkedHashMap;
        onTopStoryAppInEvent.e();
        m2.j("MicroMsg.TopStoryReport", "report newLife Foreground  curPso = " + i16 + ", isOpenMultiTask = [" + f380468e + "], isFromMultiTask = " + z17, null);
    }

    public final void l(Activity activity) {
        m mVar;
        if (activity == null) {
            m2.e("MicroMsg.TopStoryReport", "startMonitor TopStoryReport activity is null", null);
            return;
        }
        if (e(activity.getClass().getName())) {
            f380475l = false;
            f380476m.alive();
            if (f380465b == null) {
                ((LinkedHashMap) f380466c).clear();
                if (o94.u.q()) {
                    f380468e = true;
                    mVar = new o();
                } else {
                    f380468e = false;
                    mVar = new m();
                }
                f380465b = mVar;
                f380471h = new WeakReference(activity);
            }
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).vb(r.f380463a);
        }
    }

    public final void m(int i16, long j16, boolean z16) {
        Map map = f380466c;
        if (((q) ((LinkedHashMap) map).get(Integer.valueOf(i16))) == null) {
            map.put(Integer.valueOf(i16), new q(i16));
        }
        q qVar = (q) ((LinkedHashMap) map).get(Integer.valueOf(i16));
        if (qVar != null) {
            qVar.f380461a = j16;
            qVar.f380462b = z16;
        }
    }

    public final void n(String sessionId, boolean z16) {
        String str;
        r4 r4VarH;
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        if (f380465b instanceof o) {
            str = sessionId;
        } else {
            String strB = b();
            Object obj = "";
            List listB0 = wk5.n0.b0(sessionId, new String[]{"&"}, false, 0, 6, null);
            boolean z17 = true;
            if (!listB0.isEmpty()) {
                if (f380469f && listB0.size() >= 5 && kotlin.jvm.internal.o.b(listB0.get(1), "")) {
                    str = ((String) listB0.get(0)) + "&1126_" + System.currentTimeMillis() + '&' + ((String) listB0.get(2)) + '&' + ((String) listB0.get(3)) + '&' + ((String) listB0.get(4));
                } else {
                    str = sessionId;
                }
                List listB02 = wk5.n0.b0((CharSequence) listB0.get(0), new String[]{"_"}, false, 0, 6, null);
                if (!listB02.isEmpty()) {
                    obj = listB02.get(0);
                }
            } else {
                str = sessionId;
            }
            synchronized (f380467d) {
                int iM = qy1.d.g().m();
                if (iM == 0) {
                    r4VarH = null;
                } else {
                    r4VarH = r4.H(iM + "_TopStoryFixSessionIdMap");
                }
                if (r4VarH != null) {
                    m mVar = f380465b;
                    if (mVar == null || mVar.h(strB)) {
                        z17 = false;
                    }
                    if (z17 || kotlin.jvm.internal.o.b(obj, "1126")) {
                        String strS = r4VarH.s("key_fix_session_id");
                        if (strS != null) {
                            m2.j("MicroMsg.TopStoryReport", "old sessionID = " + sessionId + ", newSessionId = " + strS + ", BaseActivity = " + strB, null);
                            str = strS;
                        }
                    } else {
                        r4VarH.A("key_fix_session_id", str);
                    }
                }
            }
        }
        UpdateSdkSessionIdEvent updateSdkSessionIdEvent = new UpdateSdkSessionIdEvent();
        zz zzVar = updateSdkSessionIdEvent.f52262g;
        zzVar.f214786a = str;
        zzVar.f214787b = z16;
        updateSdkSessionIdEvent.e();
        m2.j("MicroMsg.TopStoryReport", "report newLife old sessionId = " + sessionId + " updateSdkSessionId = " + str + ' ', null);
    }

    public final void o(r94.a aVar, int i16) {
        for (r94.b bVar : aVar.f343645a) {
            if (bVar.f343646a == i16) {
                f380473j = bVar.f343651f;
            }
        }
    }
}
