package ri;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import com.tencent.matrix.trace.core.AppMethodBeat;
import com.tencent.mm.matrix.o0;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes11.dex */
public class e0 extends g0 implements qi.a, oi.b, Application.ActivityLifecycleCallbacks {

    /* renamed from: g */
    public int f346020g;

    /* renamed from: h */
    public boolean f346021h;

    /* renamed from: i */
    public boolean f346022i;

    /* renamed from: m */
    public final boolean f346023m;

    /* renamed from: n */
    public final Set f346024n;

    /* renamed from: o */
    public final long f346025o;

    /* renamed from: p */
    public final long f346026p;

    /* renamed from: q */
    public final boolean f346027q;

    /* renamed from: e */
    public long f346018e = 0;

    /* renamed from: f */
    public long f346019f = 0;

    /* renamed from: r */
    public long f346028r = 0;

    /* renamed from: s */
    public final HashMap f346029s = new HashMap();

    /* renamed from: t */
    public final boolean f346030t = true;

    public e0(li.c cVar) {
        Set hashSet;
        this.f346023m = cVar.f298246c;
        if (cVar.f298254k == null) {
            hashSet = new HashSet();
            cVar.f298254k = hashSet;
            gb5.a aVar = cVar.f298244a;
            if (aVar == null) {
                String str = cVar.f298253j;
                if (str != null) {
                    hashSet.addAll(Arrays.asList(str.split(";")));
                }
            } else {
                String strB = ((o0) aVar).b("clicfg_matrix_trace_care_scene_set", cVar.f298253j);
                if (strB != null) {
                    cVar.f298253j = strB;
                }
                String str2 = cVar.f298253j;
                if (str2 != null) {
                    cVar.f298254k.addAll(Arrays.asList(str2.split(";")));
                }
            }
            hashSet = cVar.f298254k;
        } else {
            hashSet = cVar.f298254k;
        }
        this.f346024n = hashSet;
        this.f346025o = cVar.f298244a != null ? ((o0) r1).a("clicfg_matrix_trace_app_start_up_threshold", 10000) : 10000;
        this.f346026p = cVar.f298244a != null ? ((o0) r6).a("clicfg_matrix_trace_warm_app_start_up_threshold", 4000) : 4000;
        this.f346027q = true;
        HashSet hashSet2 = oi.c.f319939f;
        synchronized (hashSet2) {
            hashSet2.add(this);
        }
    }

    @Override // ri.g0, lh.a
    public void a(boolean z16) {
        if (z16) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Field declaredField = cls.getDeclaredField("sCurrentActivityThread");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(cls);
            Field declaredField2 = cls.getDeclaredField("mH");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            Field declaredField3 = obj2.getClass().getSuperclass().getDeclaredField("mCallback");
            declaredField3.setAccessible(true);
            vi.j.c("Matrix.StartupTracer", "callback %s", (Handler.Callback) declaredField3.get(obj2));
        } catch (Exception unused) {
        }
    }

    @Override // ri.g0
    public void d() {
        super.d();
        boolean z16 = this.f346023m;
        vi.j.c("Matrix.StartupTracer", "[onAlive] isStartupEnable:%s", Boolean.valueOf(z16));
        if (z16) {
            AppMethodBeat.getInstance().addListener(this);
            pg.d.d().f326958b.registerActivityLifecycleCallbacks(this);
        }
    }

    @Override // ri.g0
    public void f() {
        super.f();
        if (this.f346023m) {
            AppMethodBeat.getInstance().removeListener(this);
            pg.d.d().f326958b.unregisterActivityLifecycleCallbacks(this);
        }
    }

    public final void h(long j16, long j17, long j18, boolean z16) {
        vi.j.c("Matrix.StartupTracer", "[report] applicationCost:%s firstScreenCost:%s allCost:%s isWarmStartUp:%s, createScene:%d", Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), Boolean.valueOf(z16), Integer.valueOf(oi.c.f319938e));
        long[] jArrCopyData = new long[0];
        if (!z16 && j18 >= this.f346025o) {
            jArrCopyData = AppMethodBeat.getInstance().copyData(oi.c.f319937d);
            oi.c.f319937d.a();
        } else if (z16 && j18 >= this.f346026p) {
            AppMethodBeat appMethodBeat = AppMethodBeat.getInstance();
            ni.e eVar = oi.c.f319936c;
            jArrCopyData = appMethodBeat.copyData(eVar);
            eVar.a();
        }
        vi.g.a().post(new d0(this, jArrCopyData, j16, j17, j18, z16, oi.c.f319938e));
    }

    public void i(Activity activity) {
        if (oi.c.f319938e == Integer.MIN_VALUE) {
            return;
        }
        String name = activity.getClass().getName();
        if (!(this.f346019f == 0)) {
            if (this.f346021h) {
                this.f346021h = false;
                long jUptimeMillis = SystemClock.uptimeMillis() - this.f346028r;
                vi.j.c("Matrix.StartupTracer", "#WarmStartup# activity:%s, warmCost:%d, now:%d, lastCreateActivity:%d", name, Long.valueOf(jUptimeMillis), Long.valueOf(SystemClock.uptimeMillis()), Long.valueOf(this.f346028r));
                if (jUptimeMillis > 0) {
                    h(0L, 0L, jUptimeMillis, true);
                    return;
                }
                return;
            }
            return;
        }
        boolean z16 = oi.c.f319940g;
        Set set = this.f346024n;
        vi.j.c("Matrix.StartupTracer", "#ColdStartup# activity:%s, splashActivities:%s, empty:%b, isCreatedByLaunchActivity:%b, hasShowSplashActivity:%b, firstScreenCost:%d, now:%d, application_create_begin_time:%d, app_cost:%d", name, set, Boolean.valueOf(set.isEmpty()), Boolean.valueOf(z16), Boolean.valueOf(this.f346022i), Long.valueOf(this.f346018e), Long.valueOf(SystemClock.uptimeMillis()), Long.valueOf(oi.c.f319934a), Long.valueOf(oi.c.f319935b - oi.c.f319934a));
        String str = name + "@" + activity.hashCode();
        HashMap map = this.f346029s;
        Long l16 = (Long) map.get(str);
        if (l16 == null) {
            l16 = 0L;
        }
        map.put(str, Long.valueOf(SystemClock.uptimeMillis() - l16.longValue()));
        if (this.f346018e == 0) {
            this.f346018e = SystemClock.uptimeMillis() - oi.c.f319934a;
        }
        if (this.f346022i) {
            this.f346019f = SystemClock.uptimeMillis() - oi.c.f319934a;
        } else if (set.contains(name)) {
            this.f346022i = true;
        } else if (set.isEmpty()) {
            if (z16) {
                this.f346019f = this.f346018e;
            } else {
                this.f346018e = 0L;
                this.f346019f = oi.c.f319935b - oi.c.f319934a;
            }
        } else if (z16) {
            this.f346019f = this.f346018e;
        } else {
            this.f346018e = 0L;
            this.f346019f = oi.c.f319935b - oi.c.f319934a;
        }
        if (this.f346019f > 0) {
            Long l17 = (Long) map.get(str);
            if (l17 == null || l17.longValue() < 30000) {
                h(oi.c.f319935b - oi.c.f319934a, this.f346018e, this.f346019f, false);
            } else {
                vi.j.b("Matrix.StartupTracer", "%s cost too much time[%s] between activity create and onActivityFocused, just throw it.(createTime:%s) ", str, Long.valueOf(SystemClock.uptimeMillis() - l16.longValue()), l16);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        vi.j.c("Matrix.StartupTracer", "activeActivityCount:%d, coldCost:%d", Integer.valueOf(this.f346020g), Long.valueOf(this.f346019f));
        if (this.f346020g == 0 && this.f346019f > 0) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            this.f346028r = jUptimeMillis;
            vi.j.c("Matrix.StartupTracer", "lastCreateActivity:%d, activity:%s", Long.valueOf(jUptimeMillis), activity.getClass().getName());
            this.f346021h = true;
        }
        this.f346020g++;
        if (this.f346030t) {
            this.f346029s.put(activity.getClass().getName() + "@" + activity.hashCode(), Long.valueOf(SystemClock.uptimeMillis()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        vi.j.c("Matrix.StartupTracer", "activeActivityCount:%d", Integer.valueOf(this.f346020g));
        this.f346020g--;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
