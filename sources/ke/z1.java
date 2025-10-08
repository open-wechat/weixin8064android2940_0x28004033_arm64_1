package ke;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import com.tencent.luggage.skyline.SkylineView$mAttachedActivityLifecycleListener$1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.skyline.SkylineConfig;
import com.tencent.skyline.SkylineLogic;
import com.tencent.skyline.SkylinePerformanceMonitorConfig;
import com.tencent.skyline.SkylineRuntime;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.plugins.PluginRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import ke.m0;
import ke.x;
import ke.z;
import ke.z1;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class z1 implements db1.f {

    /* renamed from: e */
    public SkylineRuntime f288747e;

    /* renamed from: f */
    public ViewGroup f288748f;

    /* renamed from: g */
    public i f288749g;

    /* renamed from: h */
    public x f288750h;

    /* renamed from: i */
    public boolean f288751i;

    /* renamed from: n */
    public boolean f288753n;

    /* renamed from: p */
    public boolean f288755p;

    /* renamed from: r */
    public boolean f288757r;

    /* renamed from: s */
    public Context f288758s;

    /* renamed from: u */
    public boolean f288760u;

    /* renamed from: w */
    public boolean f288762w;

    /* renamed from: x */
    public Activity f288763x;

    /* renamed from: y */
    public me.e f288764y;

    /* renamed from: d */
    public int f288746d = -1;

    /* renamed from: m */
    public final ArrayList f288752m = new ArrayList();

    /* renamed from: o */
    public final AtomicBoolean f288754o = new AtomicBoolean(false);

    /* renamed from: q */
    public final SkylineView$mAttachedActivityLifecycleListener$1 f288756q = new androidx.lifecycle.x() { // from class: com.tencent.luggage.skyline.SkylineView$mAttachedActivityLifecycleListener$1
        @l0(m.ON_STOP)
        public final void onStop() {
            StringBuilder sb6 = new StringBuilder("id:");
            z1 z1Var = this.f29218d;
            sb6.append(z1Var.f288746d);
            sb6.append(", attached activity onStop");
            m2.j("SkylineView", sb6.toString(), null);
            z1Var.f288755p = true;
            x xVar = z1Var.f288750h;
            if (xVar == null) {
                o.o("mFlutterViewWrapper");
                throw null;
            }
            if (xVar.i() != z.f288730d) {
                x xVar2 = z1Var.f288750h;
                if (xVar2 == null) {
                    o.o("mFlutterViewWrapper");
                    throw null;
                }
                xVar2.d(true);
                x xVar3 = z1Var.f288750h;
                if (xVar3 == null) {
                    o.o("mFlutterViewWrapper");
                    throw null;
                }
                m0 m0Var = xVar3 instanceof m0 ? (m0) xVar3 : null;
                if (m0Var == null) {
                    return;
                }
                m0Var.f288653c = true;
            }
        }
    };

    /* renamed from: t */
    public final r1 f288759t = new r1(this);

    /* renamed from: v */
    public final s1 f288761v = new s1();

    @Override // db1.f
    public void V() {
        m2.j("SkylineView", "SkylineView(" + this.f288746d + ") restoreRendering", null);
        x xVar = this.f288750h;
        if (xVar != null) {
            xVar.b(true);
        } else {
            kotlin.jvm.internal.o.o("mFlutterViewWrapper");
            throw null;
        }
    }

    @Override // db1.f
    public void b0() {
        m2.j("SkylineView", "SkylineView(" + this.f288746d + ") pauseRendering", null);
        x xVar = this.f288750h;
        if (xVar != null) {
            xVar.b(false);
        } else {
            kotlin.jvm.internal.o.o("mFlutterViewWrapper");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(Context context) {
        androidx.lifecycle.o lifecycle;
        androidx.lifecycle.o lifecycle2;
        kotlin.jvm.internal.o.g(context, "context");
        Object obj = this.f288758s;
        if (obj == null) {
            obj = null;
        } else if (obj == null) {
            kotlin.jvm.internal.o.o("context");
            throw null;
        }
        this.f288758s = context;
        x xVar = this.f288750h;
        if (xVar != null) {
            if (xVar == null) {
                kotlin.jvm.internal.o.o("mFlutterViewWrapper");
                throw null;
            }
            xVar.f(context);
        }
        if (kotlin.jvm.internal.o.b(obj, context)) {
            return;
        }
        androidx.lifecycle.y yVar = obj instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) obj : null;
        SkylineView$mAttachedActivityLifecycleListener$1 skylineView$mAttachedActivityLifecycleListener$1 = this.f288756q;
        if (yVar != null && (lifecycle2 = yVar.getLifecycle()) != null) {
            lifecycle2.c(skylineView$mAttachedActivityLifecycleListener$1);
        }
        androidx.lifecycle.y yVar2 = context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null;
        if (yVar2 == null || (lifecycle = yVar2.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(skylineView$mAttachedActivityLifecycleListener$1);
    }

    public final void m() {
        m2.j("SkylineView", "id:" + this.f288746d + " detachFromActivity platformPlugin:" + this.f288764y, null);
        this.f288763x = null;
        me.e eVar = this.f288764y;
        if (eVar != null) {
            eVar.f304380b.setPlatformMessageHandler(null);
        }
        this.f288764y = null;
        x xVar = this.f288750h;
        if (xVar == null || xVar.i() == z.f288730d) {
            return;
        }
        x xVar2 = this.f288750h;
        if (xVar2 != null) {
            xVar2.d(true);
        } else {
            kotlin.jvm.internal.o.o("mFlutterViewWrapper");
            throw null;
        }
    }

    public final void pause() {
        if (this.f288753n) {
            this.f288753n = false;
            m2.j("SkylineView", "id:" + this.f288746d + " pause", null);
            z0 z0Var = z0.f288735a;
            kotlin.jvm.internal.m0.a(z0.f288744j).remove(this.f288759t);
            x xVar = this.f288750h;
            if (xVar == null) {
                kotlin.jvm.internal.o.o("mFlutterViewWrapper");
                throw null;
            }
            x.k(xVar, false, 1, null);
            y(new l1(this));
        }
    }

    public final void resume() {
        if (this.f288753n) {
            return;
        }
        this.f288753n = true;
        m2.j("SkylineView", "id:" + this.f288746d + " resume", null);
        y(new m1(this));
        y(new n1(this));
        v(this.f288760u);
    }

    public final void s() {
        PluginRegistry plugins;
        if (this.f288762w) {
            return;
        }
        m2.j("SkylineView", "initFlutterEngine", null);
        this.f288762w = true;
        d1 d1Var = d1.f288582a;
        int i16 = this.f288746d;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        i iVar = this.f288749g;
        if (iVar == null) {
            kotlin.jvm.internal.o.o("mSkylineConstructArgs");
            throw null;
        }
        q1 q1Var = new q1(this);
        synchronized (d1Var) {
            Object obj = d1.f288583b.get(Long.valueOf(iVar.f288626a));
            if (obj == null) {
                m2.e("SkylineManager", "waitFlutterReady id:" + i16 + " context:" + context + " args:" + iVar + ", may be release return", null);
                return;
            }
            synchronized (d1Var) {
                if (((b1) obj).f288568f.contains(Integer.valueOf(i16))) {
                    if (((b1) obj).f288569g.contains(Integer.valueOf(i16))) {
                        q1Var.invoke(Boolean.TRUE);
                    } else {
                        d1.f288585d.put(Integer.valueOf(i16), q1Var);
                    }
                    m2.j("SkylineManager", "waitFlutterReady id:" + i16 + " context:" + context + " args:" + iVar + ", already preload", null);
                    return;
                }
                d1.f288584c.put(Integer.valueOf(i16), Long.valueOf(iVar.f288626a));
                b1 b1Var = (b1) obj;
                if (b1Var.f288566d) {
                    c1 c1Var = b1Var.f288564b;
                    c1Var.getClass();
                    c1Var.f288574a = System.currentTimeMillis();
                } else {
                    HashMap map = b1Var.f288565c;
                    Integer numValueOf = Integer.valueOf(i16);
                    c1 c1Var2 = new c1();
                    c1Var2.f288574a = System.currentTimeMillis();
                    map.put(numValueOf, c1Var2);
                }
                SkylineConfig skylineConfig = new SkylineConfig();
                skylineConfig.setId(i16);
                skylineConfig.setRuntimePtr(iVar.f288626a);
                skylineConfig.setCreateRuntime(iVar.f288627b);
                skylineConfig.setPreloadTaskRunner(true);
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                double d16 = iVar.f288628c;
                double d17 = displayMetrics.density;
                skylineConfig.setWindowWidth(d16 / d17);
                skylineConfig.setWindowHeight(iVar.f288629d / d17);
                skylineConfig.setLibraryURI("");
                di5.a aVar = d1.f288586e;
                if (aVar != null) {
                    skylineConfig.setPerformanceMonitorConfig((SkylinePerformanceMonitorConfig) aVar.invoke());
                }
                ki5.v[] vVarArr = ne.k0.f310600b;
                ki5.v vVar = vVarArr[0];
                ue.s sVar = ne.k0.f310601c;
                ne.k0 k0Var = ne.k0.f310599a;
                skylineConfig.setDebugShowMaterialGrid(((Boolean) sVar.b(k0Var, vVar)).booleanValue());
                skylineConfig.setShowPerformanceOverlay(((Boolean) ne.k0.f310602d.b(k0Var, vVarArr[1])).booleanValue());
                skylineConfig.setCheckerboardRasterCacheImages(((Boolean) ne.k0.f310603e.b(k0Var, vVarArr[2])).booleanValue());
                skylineConfig.setCheckerboardOffscreenLayers(((Boolean) ne.k0.f310604f.b(k0Var, vVarArr[3])).booleanValue());
                skylineConfig.setShowSemanticsDebugger(((Boolean) ne.k0.f310605g.b(k0Var, vVarArr[4])).booleanValue());
                skylineConfig.setUseSplashCache(iVar.f288630e);
                skylineConfig.setAppId(iVar.f288631f);
                skylineConfig.setPath(iVar.f288632g);
                skylineConfig.setEnableAutoClearFocus(true);
                boolean zCreateFlutterEngine = SkylineLogic.createFlutterEngine(context, skylineConfig);
                m2.j("SkylineManager", "waitFlutterReady id:" + i16 + " args:" + iVar + " isOk:" + zCreateFlutterEngine, null);
                if (zCreateFlutterEngine) {
                    FlutterEngine flutterEngine = SkylineLogic.getFlutterEngine(i16);
                    if (flutterEngine != null && (plugins = flutterEngine.getPlugins()) != null) {
                        plugins.add(new oe.d());
                        plugins.add(new cd5.a());
                    }
                    if (((b1) obj).f288566d) {
                        ((b1) obj).f288567e = i16;
                        ((b1) obj).f288566d = false;
                    }
                    ((b1) obj).f288568f.add(Integer.valueOf(i16));
                    d1.f288585d.put(Integer.valueOf(i16), q1Var);
                }
            }
        }
    }

    public final void u(boolean z16) {
        s();
        x xVar = this.f288750h;
        if (xVar == null) {
            kotlin.jvm.internal.o.o("mFlutterViewWrapper");
            throw null;
        }
        if (xVar.i() != z.f288730d) {
            v(!z16);
            resume();
        }
    }

    public final void v(boolean z16) {
        this.f288760u = z16;
        m2.j("SkylineView", "SkylineView(" + this.f288746d + ") change isAnimating:" + this.f288760u + ", isResumed:" + this.f288753n, null);
        x xVar = this.f288750h;
        if (xVar == null) {
            kotlin.jvm.internal.o.o("mFlutterViewWrapper");
            throw null;
        }
        if (xVar.i() == z.f288730d) {
            if (this.f288753n) {
                x xVar2 = this.f288750h;
                if (xVar2 != null) {
                    x.g(xVar2, false, 1, null);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("mFlutterViewWrapper");
                    throw null;
                }
            }
            x xVar3 = this.f288750h;
            if (xVar3 != null) {
                x.k(xVar3, false, 1, null);
                return;
            } else {
                kotlin.jvm.internal.o.o("mFlutterViewWrapper");
                throw null;
            }
        }
        if (this.f288753n) {
            if (this.f288760u) {
                x xVar4 = this.f288750h;
                if (xVar4 != null) {
                    x.k(xVar4, false, 1, null);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("mFlutterViewWrapper");
                    throw null;
                }
            }
            x xVar5 = this.f288750h;
            if (xVar5 != null) {
                x.g(xVar5, false, 1, null);
            } else {
                kotlin.jvm.internal.o.o("mFlutterViewWrapper");
                throw null;
            }
        }
    }

    public final void y(di5.a aVar) {
        if (this.f288751i) {
            if (x3.e()) {
                aVar.invoke();
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).B(new v1(aVar));
            return;
        }
        synchronized (this) {
            if (!this.f288751i) {
                this.f288752m.add(new y1(this, aVar));
                return;
            }
            if (x3.e()) {
                aVar.invoke();
            } else {
                ((rd5.t0) rd5.t0.f344539d).B(new v1(aVar));
            }
        }
    }
}
