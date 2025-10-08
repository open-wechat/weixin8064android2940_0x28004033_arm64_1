package lr1;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.app.z;
import com.tencent.mm.plugin.datareport.monitor.adapter.app.AppEventMonitor$mScreenReceiver$1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import h65.j;
import iw1.c0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import lr1.g;
import ym5.l;
import zr1.i;

/* loaded from: classes11.dex */
public final class g extends kr1.a {

    /* renamed from: m, reason: collision with root package name */
    public static int f299317m;

    /* renamed from: n, reason: collision with root package name */
    public static List f299318n;

    /* renamed from: q, reason: collision with root package name */
    public static boolean f299321q;

    /* renamed from: r, reason: collision with root package name */
    public static boolean f299322r;

    /* renamed from: s, reason: collision with root package name */
    public static r4 f299323s;

    /* renamed from: t, reason: collision with root package name */
    public static boolean f299324t;

    /* renamed from: u, reason: collision with root package name */
    public static boolean f299325u;

    /* renamed from: v, reason: collision with root package name */
    public static final SimpleDateFormat f299326v;

    /* renamed from: w, reason: collision with root package name */
    public static boolean f299327w;

    /* renamed from: x, reason: collision with root package name */
    public static long f299328x;

    /* renamed from: y, reason: collision with root package name */
    public static final AppEventMonitor$mScreenReceiver$1 f299329y;

    /* renamed from: z, reason: collision with root package name */
    public static final e f299330z;

    /* renamed from: i, reason: collision with root package name */
    public static final g f299316i = new g();

    /* renamed from: o, reason: collision with root package name */
    public static final bs1.a f299319o = new bs1.a();

    /* renamed from: p, reason: collision with root package name */
    public static final List f299320p = new ArrayList();

    /* JADX WARN: Type inference failed for: r0v7, types: [com.tencent.mm.plugin.datareport.monitor.adapter.app.AppEventMonitor$mScreenReceiver$1] */
    static {
        j.c(0L, 0);
        j.c(0L, 0);
        f299326v = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        f299328x = 300L;
        f299329y = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.datareport.monitor.adapter.app.AppEventMonitor$mScreenReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent == null) {
                    return;
                }
                if (o.b("android.intent.action.SCREEN_ON", intent.getAction())) {
                    m2.j("Amoeba.AppEventMonitor", "[onReceive] ACTION_SCREEN_ON", null);
                    g.f299324t = true;
                } else if (o.b("android.intent.action.SCREEN_OFF", intent.getAction())) {
                    m2.j("Amoeba.AppEventMonitor", "[onReceive] ACTION_SCREEN_OFF", null);
                    g.f299325u = true;
                }
            }
        };
        f299330z = new e();
    }

    public final void k(a aVar) {
        if (aVar == null) {
            return;
        }
        List list = f299320p;
        synchronized (list) {
            if (!((ArrayList) list).contains(aVar)) {
                ((ArrayList) list).add(aVar);
            }
        }
        if (f299321q) {
            aVar.C5(System.currentTimeMillis(), false, null);
        }
    }

    public final void l(long j16, Activity activity) {
        if (f299321q || !kq1.a.ya().Ta()) {
            return;
        }
        m2.j("Amoeba.AppEventMonitor", "[appIn] time : " + f299326v.format(new Date(j16)) + ", processName: " + z.f51272c, null);
        List list = f299320p;
        synchronized (list) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((a) it.next()).C5(j16, f299324t, null);
            }
        }
        f299321q = true;
        f299324t = false;
        f299325u = false;
    }

    public final void m(long j16, Activity activity) {
        if (f299321q && kq1.a.ya().Ta()) {
            m2.j("Amoeba.AppEventMonitor", "[appOut] time : " + f299326v.format(new Date(j16)) + ", processName: " + z.f51272c, null);
            List list = f299320p;
            synchronized (list) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    ((a) it.next()).I3(j16, f299325u, null);
                }
            }
            f299321q = false;
            f299324t = false;
            f299325u = false;
        }
    }

    public final void n() throws NumberFormatException {
        if (a3.q() && f299327w && l.c(((oy1.e) ((e0) n0.c(e0.class))).Ia("clicfg_data_report_check_op_appinout", "0"), "1")) {
            long j16 = f299328x;
            if (j16 < 3000) {
                f299328x = j16 + 300;
            }
            if (q().getBoolean("mmkv_key_is_op_sa", false)) {
                s();
                f299328x = 300L;
            }
            i.d(d.f299314d, f299328x);
            i.e(null).sendEmptyMessage(1004);
        }
    }

    public final boolean o(long j16, boolean z16) {
        boolean zQ = a3.q();
        bs1.a aVar = f299319o;
        if (zQ) {
            if (aVar.size() > 0 && ((!q().getBoolean("mmkv_key_is_op_sa", false) || !z16) && f299317m == 0)) {
                l(j16, null);
                return true;
            }
        } else if (aVar.size() > 0 && !q().getBoolean("mmkv_key_is_mp_sa", false)) {
            if (!a3.q() && kq1.a.ya().Ta()) {
                String string = q().getString("mmkv_key_op_app_inout_time", "");
                String str = string != null ? string : "";
                q().putString("mmkv_key_op_app_inout_time", str + ',' + j16);
                f299321q = true;
            }
            return true;
        }
        return false;
    }

    @Override // kr1.a, tr1.b
    public void onActivityPaused(Activity activity) {
        o.g(activity, "activity");
    }

    @Override // kr1.a, tr1.b
    public void onActivityResumed(Activity activity) throws NumberFormatException {
        o.g(activity, "activity");
        System.currentTimeMillis();
        m2.j("Amoeba.AppEventMonitor", "[onActivityResumed] activity : ".concat(activity.getClass().getSimpleName()), null);
        if (!t(activity) && a3.q() && !f299321q) {
            bs1.a aVar = f299319o;
            if (!aVar.contains(activity)) {
                m2.j("Amoeba.AppEventMonitor", "[activityResumed] activity : " + activity.getClass().getSimpleName() + ", mStartedActivities : " + aVar.size(), null);
                onActivityStarted(activity);
            }
        }
        new WeakReference(activity);
    }

    @Override // kr1.a, tr1.b
    public void onActivityStarted(Activity activity) throws NumberFormatException {
        o.g(activity, "activity");
        long jCurrentTimeMillis = System.currentTimeMillis();
        j.c(Long.valueOf(jCurrentTimeMillis), Integer.valueOf(activity.hashCode()));
        m2.j("Amoeba.AppEventMonitor", "[onActivityStarted] activity : ".concat(activity.getClass().getSimpleName()), null);
        if (t(activity)) {
            return;
        }
        f299322r = true;
        StringBuilder sb6 = new StringBuilder("[activityStarted] activity : ");
        sb6.append(activity.getClass().getSimpleName());
        sb6.append(", mStartedActivities : ");
        bs1.a aVar = f299319o;
        sb6.append(aVar.size());
        m2.j("Amoeba.AppEventMonitor", sb6.toString(), null);
        aVar.add(activity);
        String string = q().getString("mmkv_key_op_app_inout_time", "");
        String str = string == null ? "" : string;
        boolean zA = str.length() == 0 ? true : wk5.n0.A((CharSequence) ph5.z.a0(wk5.n0.b0(str, new String[]{";"}, false, 0, 6, null).toArray(new String[0])), ",", false, 2, null);
        s();
        if (!o(jCurrentTimeMillis, zA)) {
            i.d(new b(jCurrentTimeMillis), 300L);
        }
        if (a3.q()) {
            q().putBoolean("mmkv_key_is_op_sa", false);
        } else {
            q().putBoolean("mmkv_key_is_op_sa", aVar.size() > 0);
        }
        u();
    }

    @Override // kr1.a, tr1.b
    public void onActivityStopped(Activity activity) throws NumberFormatException {
        o.g(activity, "activity");
        long jCurrentTimeMillis = System.currentTimeMillis();
        j.c(Long.valueOf(jCurrentTimeMillis), Integer.valueOf(activity.hashCode()));
        m2.j("Amoeba.AppEventMonitor", "[onActivityStopped] activity : ".concat(activity.getClass().getSimpleName()), null);
        if (t(activity)) {
            return;
        }
        f299322r = true;
        StringBuilder sb6 = new StringBuilder("[activityStopped] activity : ");
        sb6.append(activity.getClass().getSimpleName());
        sb6.append(", mStartedActivities : ");
        bs1.a aVar = f299319o;
        sb6.append(aVar.size());
        m2.j("Amoeba.AppEventMonitor", sb6.toString(), null);
        aVar.e(activity);
        if (!p(jCurrentTimeMillis)) {
            i.d(new c(jCurrentTimeMillis), 300L);
        }
        u();
        if (a3.q()) {
            q().putLong("mmkv_key_mp_last_stop_time", jCurrentTimeMillis);
        } else {
            q().putLong("mmkv_key_op_last_stop_time", jCurrentTimeMillis);
        }
    }

    public final boolean p(long j16) {
        boolean zQ = a3.q();
        bs1.a aVar = f299319o;
        if (zQ) {
            if (aVar.size() == 0 && !q().getBoolean("mmkv_key_is_op_sa", false) && j16 > q().getLong("mmkv_key_op_last_stop_time", 0L) && f299317m == 0) {
                m(j16, null);
                return true;
            }
        } else if (aVar.size() == 0 && !q().getBoolean("mmkv_key_is_mp_sa", false) && j16 > q().getLong("mmkv_key_mp_last_stop_time", 0L)) {
            if (!a3.q() && kq1.a.ya().Ta()) {
                String string = q().getString("mmkv_key_op_app_inout_time", "");
                String str = string != null ? string : "";
                q().putString("mmkv_key_op_app_inout_time", str + ';' + j16);
                f299321q = false;
            }
            return true;
        }
        return false;
    }

    public final r4 q() {
        r4 r4Var = f299323s;
        if (r4Var != null) {
            return r4Var;
        }
        r4 r4VarH = r4.H("mmkv_key_app_event_monitor");
        f299323s = r4VarH;
        o.f(r4VarH, "apply(...)");
        return r4VarH;
    }

    public final void s() throws NumberFormatException {
        if (a3.q()) {
            String string = q().getString("mmkv_key_op_app_inout_time", "");
            String str = string == null ? "" : string;
            q().putString("mmkv_key_op_app_inout_time", "");
            if (l.e(str)) {
                return;
            }
            try {
                int i16 = 0;
                for (String str2 : (String[]) wk5.n0.b0(str, new String[]{";"}, false, 0, 6, null).toArray(new String[0])) {
                    if (i16 > 100) {
                        return;
                    }
                    i16++;
                    if (!l.e(str2)) {
                        String[] strArr = (String[]) wk5.n0.b0(str2, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                        if (strArr.length > 0 && !l.e(strArr[0])) {
                            long j16 = Long.parseLong(strArr[0]);
                            if (f299317m == 0) {
                                m(j16, null);
                            }
                        }
                        if (strArr.length > 1 && !l.e(strArr[1])) {
                            long j17 = Long.parseLong(strArr[1]);
                            if (f299317m == 0) {
                                l(j17, null);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public final boolean t(Activity activity) {
        if (activity == null) {
            return false;
        }
        if (f299318n == null) {
            f299318n = new ArrayList();
            String strFa = oy1.e.Hb().Fa(c0.clicfg_data_report_app_event_filter_activity, "WeChatSplashActivity|FinderMultiTaskRouterUI", true);
            if (!l.e(strFa)) {
                o.d(strFa);
                for (String str : (String[]) wk5.n0.b0(strFa, new String[]{"|"}, false, 0, 6, null).toArray(new String[0])) {
                    List list = f299318n;
                    o.d(list);
                    list.add(str);
                }
            }
        }
        List list2 = f299318n;
        o.d(list2);
        return list2.contains(activity.getClass().getSimpleName());
    }

    public final void u() throws NumberFormatException {
        if (a3.q()) {
            r4 r4VarQ = q();
            bs1.a aVar = f299319o;
            r4VarQ.putBoolean("mmkv_key_is_mp_sa", aVar.size() > 0);
            if (aVar.size() > 0) {
                f299327w = false;
            } else {
                f299327w = true;
                n();
            }
        }
    }
}
