package ri;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import com.tencent.mm.matrix.o0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class m extends g0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: w */
    public static final int f346062w = Build.VERSION.SDK_INT;

    /* renamed from: x */
    public static float f346063x = 60.0f;

    /* renamed from: e */
    public double f346064e;

    /* renamed from: f */
    public final HashSet f346065f;

    /* renamed from: g */
    public final qi.f f346066g;

    /* renamed from: h */
    public qi.b f346067h;

    /* renamed from: i */
    public int f346068i;

    /* renamed from: m */
    public final HashSet f346069m;

    /* renamed from: n */
    public final long f346070n;

    /* renamed from: o */
    public final long f346071o;

    /* renamed from: p */
    public final long f346072p;

    /* renamed from: q */
    public final long f346073q;

    /* renamed from: r */
    public final boolean f346074r;

    /* renamed from: s */
    public final Application f346075s;

    /* renamed from: t */
    public final l f346076t;

    /* renamed from: u */
    public g f346077u;

    /* renamed from: v */
    public final Map f346078v;

    public m(Application application, li.c cVar) {
        this.f346064e = 0.0d;
        this.f346065f = new HashSet();
        this.f346066g = new e(this);
        this.f346068i = 0;
        this.f346069m = new HashSet();
        this.f346076t = new l(this, null);
        this.f346078v = new ConcurrentHashMap();
        boolean z16 = cVar.f298251h;
        this.f346074r = false;
        boolean z17 = cVar.f298250g;
        this.f346075s = application;
        long j16 = ni.o.f311543n.f311546f;
        this.f346070n = cVar.f298244a != null ? ((o0) r5).a("clicfg_matrix_fps_dropped_frozen", 42) : 42;
        this.f346071o = cVar.f298244a != null ? ((o0) r5).a("clicfg_matrix_fps_dropped_high", 24) : 24;
        this.f346073q = cVar.f298244a != null ? ((o0) r5).a("clicfg_matrix_fps_dropped_normal", 3) : 3;
        this.f346072p = cVar.f298244a != null ? ((o0) r5).a("clicfg_matrix_fps_dropped_middle", 9) : 9;
        vi.j.c("Matrix.FrameTracer", "[init] frameIntervalMs:%s isFPSEnable:%s", Long.valueOf(j16), Boolean.FALSE);
    }

    @Override // ri.g0
    public void d() {
        super.d();
        if (this.f346074r) {
            i();
        }
    }

    @Override // ri.g0
    public void f() {
        super.f();
        if (this.f346074r) {
            h();
        }
    }

    public void h() {
        vi.j.c("Matrix.FrameTracer", "forceDisable", new Object[0]);
        this.f346067h = null;
        if (f346062w >= 24) {
            this.f346075s.unregisterActivityLifecycleCallbacks(this);
            this.f346069m.clear();
            ((ConcurrentHashMap) this.f346078v).clear();
            g gVar = this.f346077u;
            if (gVar != null) {
                l(gVar, false);
                this.f346077u = null;
                return;
            }
            return;
        }
        ni.o oVar = ni.o.f311543n;
        qi.f fVar = this.f346066g;
        synchronized (oVar.f311545e) {
            oVar.f311545e.remove(fVar);
            if (oVar.f311545e.isEmpty()) {
                oVar.f();
            }
        }
        this.f346065f.clear();
    }

    public void i() {
        vi.j.c("Matrix.FrameTracer", "forceEnable", new Object[0]);
        if (f346062w < 24) {
            ni.o.f311543n.b(this.f346066g);
            return;
        }
        this.f346075s.registerActivityLifecycleCallbacks(this);
        l lVar = this.f346076t;
        synchronized (this.f346069m) {
            this.f346069m.add(lVar);
        }
        if (pg.d.c()) {
            g gVar = new g();
            this.f346077u = gVar;
            k(gVar);
        }
    }

    public final float j(Window window) {
        return f346062w >= 30 ? window.getContext().getDisplay().getRefreshRate() : window.getWindowManager().getDefaultDisplay().getRefreshRate();
    }

    public void k(qi.e eVar) {
        l lVar = this.f346076t;
        synchronized (lVar) {
            if (eVar.c() >= 1 && eVar.d() >= 0) {
                String name = eVar.getName();
                j jVar = new j(lVar.f346061d, eVar);
                if (name == null || name.isEmpty()) {
                    lVar.f346060c.put(eVar, jVar);
                } else {
                    lVar.f346059b.put(name, jVar);
                }
                vi.j.c("Matrix.FrameTracer", "register success. unspecifiedSceneMap.size=%d, specifiedSceneMap.size=%d", Integer.valueOf(lVar.f346060c.size()), Integer.valueOf(lVar.f346059b.size()));
                return;
            }
            vi.j.b("Matrix.FrameTracer", "Illegal value, intervalMs=%d, threshold=%d, activity=%s", Integer.valueOf(eVar.c()), Integer.valueOf(eVar.d()), eVar.getClass().getName());
        }
    }

    public void l(qi.e eVar, boolean z16) {
        l lVar = this.f346076t;
        synchronized (lVar) {
            String name = eVar.getName();
            j jVar = (name == null || name.isEmpty()) ? (j) lVar.f346060c.remove(eVar) : (j) lVar.f346059b.remove(name);
            if (jVar != null && z16) {
                jVar.b();
            }
            vi.j.c("Matrix.FrameTracer", "unregister success. unspecifiedSceneMap.size=%d, specifiedSceneMap.size=%d", Integer.valueOf(lVar.f346060c.size()), Integer.valueOf(lVar.f346059b.size()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        try {
            activity.getWindow().removeOnFrameMetricsAvailableListener((Window.OnFrameMetricsAvailableListener) this.f346078v.remove(Integer.valueOf(activity.hashCode())));
        } catch (Throwable th6) {
            vi.j.b("Matrix.FrameTracer", "removeOnFrameMetricsAvailableListener error : " + th6.getMessage(), new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        l lVar = this.f346076t;
        synchronized (lVar) {
            Iterator it = lVar.f346060c.values().iterator();
            while (it.hasNext()) {
                ((j) it.next()).b();
            }
            Iterator it5 = lVar.f346059b.values().iterator();
            while (it5.hasNext()) {
                ((j) it5.next()).b();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Integer numValueOf = Integer.valueOf(activity.hashCode());
        Map map = this.f346078v;
        if (map.containsKey(numValueOf)) {
            return;
        }
        float fJ = j(activity.getWindow());
        f346063x = fJ;
        vi.j.c("Matrix.FrameTracer", "default refresh rate is %dHz", Integer.valueOf((int) fJ));
        f fVar = new f(this);
        map.put(Integer.valueOf(activity.hashCode()), fVar);
        activity.getWindow().addOnFrameMetricsAvailableListener(fVar, vi.g.a());
        vi.j.c("Matrix.FrameTracer", "onActivityResumed addOnFrameMetricsAvailableListener", new Object[0]);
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

    public m(Application application, int i16, int i17, int i18, int i19) {
        this.f346064e = 0.0d;
        this.f346065f = new HashSet();
        this.f346066g = new e(this);
        this.f346068i = 0;
        this.f346069m = new HashSet();
        this.f346076t = new l(this, null);
        this.f346078v = new ConcurrentHashMap();
        this.f346074r = true;
        this.f346075s = application;
        long j16 = ni.o.f311543n.f311546f;
        this.f346070n = i16;
        this.f346071o = i17;
        this.f346073q = i19;
        this.f346072p = i18;
    }
}
