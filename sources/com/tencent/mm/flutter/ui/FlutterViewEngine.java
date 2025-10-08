package com.tencent.mm.flutter.ui;

import android.graphics.Point;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.l0;
import androidx.lifecycle.n;
import androidx.lifecycle.x;
import bd0.j0;
import bd0.n0;
import bd0.p1;
import bd0.r0;
import dz0.z8;
import ie0.a;
import io.flutter.Log;
import io.flutter.embedding.android.FlutterActivityLaunchConfigs;
import io.flutter.embedding.android.FlutterView;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;
import io.flutter.embedding.engine.renderer.RenderSurface;
import io.flutter.embedding.engine.systemchannels.LifecycleChannel;
import io.flutter.plugin.platform.PlatformPlugin;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.x0;
import md0.f;
import md0.g;
import md0.j;
import md0.k;
import md0.m;
import md0.p;
import md0.r;
import md0.s;
import md0.t;
import md0.u;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0003J\b\u0010\u0004\u001a\u00020\u0002H\u0003J\b\u0010\u0005\u001a\u00020\u0002H\u0003J\b\u0010\u0006\u001a\u00020\u0002H\u0003J\b\u0010\u0007\u001a\u00020\u0002H\u0007\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/flutter/ui/FlutterViewEngine;", "Landroidx/lifecycle/x;", "Loh5/f0;", "onStart", "onResume", "onPause", "onStop", "onDestroy", "Lbd0/r0;", "pageContainer", "<init>", "(Lbd0/r0;)V", "md0/f", "mm_foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FlutterViewEngine implements x {
    public boolean A;
    public FlutterUiDisplayListener B;
    public long C;
    public final String D;

    /* renamed from: d, reason: collision with root package name */
    public final r0 f64132d;

    /* renamed from: e, reason: collision with root package name */
    public final String f64133e;

    /* renamed from: f, reason: collision with root package name */
    public final String f64134f;

    /* renamed from: g, reason: collision with root package name */
    public final p1 f64135g;

    /* renamed from: h, reason: collision with root package name */
    public final FlutterEngine f64136h;

    /* renamed from: i, reason: collision with root package name */
    public RenderSurface f64137i;

    /* renamed from: m, reason: collision with root package name */
    public final AppCompatActivity f64138m;

    /* renamed from: n, reason: collision with root package name */
    public final u f64139n;

    /* renamed from: o, reason: collision with root package name */
    public final FlutterView f64140o;

    /* renamed from: p, reason: collision with root package name */
    public View f64141p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f64142q;

    /* renamed from: r, reason: collision with root package name */
    public final g f64143r;

    /* renamed from: s, reason: collision with root package name */
    public PlatformPlugin f64144s;

    /* renamed from: t, reason: collision with root package name */
    public n f64145t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f64146u;

    /* renamed from: v, reason: collision with root package name */
    public final x0 f64147v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f64148w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f64149x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f64150y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f64151z;

    /* JADX WARN: Removed duplicated region for block: B:36:0x0214  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public FlutterViewEngine(bd0.r0 r25) {
        /*
            Method dump skipped, instructions count: 722
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.flutter.ui.FlutterViewEngine.<init>(bd0.r0):void");
    }

    public static final void a(FlutterViewEngine flutterViewEngine, f fVar) {
        flutterViewEngine.getClass();
        if (j0.f14307g) {
            return;
        }
        Log.i(flutterViewEngine.D, "removeSnapshot, snapshotView:" + flutterViewEngine.f64141p + ", reason:" + fVar);
        View view = flutterViewEngine.f64141p;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/flutter/ui/FlutterViewEngine", "removeSnapshot", "(Lcom/tencent/mm/flutter/ui/FlutterViewEngine$RemoveSnapshotReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/flutter/ui/FlutterViewEngine", "removeSnapshot", "(Lcom/tencent/mm/flutter/ui/FlutterViewEngine$RemoveSnapshotReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        flutterViewEngine.c().post(new m(flutterViewEngine));
    }

    @l0(androidx.lifecycle.m.ON_PAUSE)
    private final void onPause() {
        FlutterRenderer attachedRenderer;
        FlutterEngine flutterEngine;
        String str = "onPause:" + this.f64146u;
        String str2 = this.D;
        Log.i(str2, str);
        if (this.f64138m != null) {
            n nVar = this.f64145t;
            n nVar2 = n.STARTED;
            if (nVar != nVar2) {
                this.f64145t = nVar2;
            }
        }
        t tVarA = t.f303922f.a(this.f64133e);
        if (tVarA != null) {
            int iHashCode = hashCode();
            Log.i("MicroMsg.FlutterViewEngine.Stack", "viewPause hash:" + iHashCode + ", ViewStack.size:" + tVarA.f303924a.size() + ", currentAppState:" + tVarA.f303928e);
            r rVarA = tVarA.a();
            if (rVarA != null && (flutterEngine = (FlutterEngine) rVarA.f303917b.get()) != null && rVarA.f303916a == iHashCode) {
                Log.i("MicroMsg.FlutterViewEngine.Stack", "viewPause: called");
                flutterEngine.getLifecycleChannel().appIsInactive();
                tVarA.f303928e = 1;
            }
        }
        bd0.l0 l0Var = n0.f14352c;
        String str3 = this.f64134f;
        n0 n0VarA = l0Var.a(str3);
        if (n0VarA != null) {
            n0VarA.a("HybridNavPageState.WillDisappear");
        }
        n0 n0VarA2 = l0Var.a(str3);
        if (n0VarA2 != null) {
            n0VarA2.a("HybridNavPageState.Inactive");
        }
        if (f() && e() == RenderMode.texture) {
            boolean z16 = false;
            FlutterView flutterView = this.f64140o;
            if (flutterView != null && (attachedRenderer = flutterView.getAttachedRenderer()) != null && attachedRenderer.isDisplayingFlutterUi()) {
                z16 = true;
            }
            if (z16) {
                Log.i(str2, "try resumeToTextureView");
                j();
            }
        }
        this.f64148w = true;
    }

    @l0(androidx.lifecycle.m.ON_RESUME)
    private final void onResume() {
        PlatformPlugin platformPlugin;
        LifecycleChannel lifecycleChannel;
        WeakReference weakReference;
        Log.i(this.D, "onResume, isPausedRender:" + this.f64146u);
        i();
        if (this.f64138m != null) {
            n nVar = this.f64145t;
            n nVar2 = n.RESUMED;
            if (nVar != nVar2) {
                this.f64145t = nVar2;
            }
        }
        t tVarA = t.f303922f.a(this.f64133e);
        if (tVarA != null) {
            FlutterEngine engine = this.f64136h;
            RenderSurface renderSurface = this.f64137i;
            o.g(engine, "engine");
            synchronized (tVarA.f303924a) {
                int iHashCode = hashCode();
                Log.i("MicroMsg.FlutterViewEngine.Stack", "viewResume hash:" + iHashCode + ", ViewStack.size:" + tVarA.f303924a.size() + ", currentAppState:" + tVarA.f303928e);
                Object obj = null;
                if (tVarA.f303924a.isEmpty()) {
                    engine.getLifecycleChannel().appIsResumed();
                    tVarA.f303928e = 0;
                } else {
                    r rVar = (r) ph5.n0.i0(tVarA.f303924a);
                    if (((rVar == null || (weakReference = rVar.f303917b) == null) ? null : (FlutterEngine) weakReference.get()) != null) {
                        r rVar2 = (r) ph5.n0.i0(tVarA.f303924a);
                        Integer numValueOf = rVar2 != null ? Integer.valueOf(rVar2.f303916a) : null;
                        if (numValueOf != null && numValueOf.intValue() == iHashCode) {
                            engine.getLifecycleChannel().appIsResumed();
                            tVarA.f303928e = 0;
                        }
                        if (tVarA.f303924a.size() > 1 && (numValueOf == null || iHashCode != numValueOf.intValue())) {
                            FlutterEngine flutterEngine = (FlutterEngine) tVarA.f303927d.get(Integer.valueOf(iHashCode));
                            if (flutterEngine != null && (lifecycleChannel = flutterEngine.getLifecycleChannel()) != null) {
                                lifecycleChannel.appIsResumed();
                            }
                        }
                    }
                    tVarA.f303927d.remove(Integer.valueOf(iHashCode));
                }
                Iterator it = tVarA.f303924a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((r) next).f303916a == iHashCode) {
                        obj = next;
                        break;
                    }
                }
                r rVar3 = (r) obj;
                if (rVar3 == null) {
                    r rVar4 = new r(iHashCode, new WeakReference(engine), renderSurface, false, false, 24, null);
                    tVarA.f303924a.add(rVar4);
                    rVar3 = rVar4;
                }
                rVar3.f303920e = true;
                tVarA.f303925b.remove(Integer.valueOf(iHashCode));
                tVarA.f303926c = iHashCode;
            }
        }
        if (d().f64130q && (platformPlugin = this.f64144s) != null) {
            platformPlugin.updateSystemUiOverlays();
        }
        FlutterView flutterView = this.f64140o;
        if (flutterView != null) {
            flutterView.tryRefreshViewportMetrics();
        }
        z8 z8Var = (z8) this.f64135g.j(z8.class);
        if (z8Var != null && z8Var.f217556m == 0) {
            Log.i("MicroMsg.FlutterAPMPlugin", "updateFirstOnResumeTime:" + System.currentTimeMillis());
            z8Var.f217556m = System.currentTimeMillis();
        }
        bd0.l0 l0Var = n0.f14352c;
        n0 n0VarA = l0Var.a(this.f64134f);
        if (n0VarA != null) {
            n0VarA.a("HybridNavPageState.DidAppear");
        }
        n0 n0VarA2 = l0Var.a(this.f64134f);
        if (n0VarA2 != null) {
            n0VarA2.a("HybridNavPageState.Resumed");
        }
        if (f() && e() == RenderMode.texture && this.f64148w) {
            Log.i(this.D, "try switchToSurfaceView");
            k();
        }
        this.f64148w = false;
    }

    @l0(androidx.lifecycle.m.ON_START)
    private final void onStart() {
        n0 n0VarA = n0.f14352c.a(this.f64134f);
        if (n0VarA != null) {
            n0VarA.a("HybridNavPageState.WillAppear");
        }
    }

    @l0(androidx.lifecycle.m.ON_STOP)
    private final void onStop() {
        Log.i(this.D, "onStop");
        if (this.f64138m == null || bd0.r.f14420a.i() != null) {
            this.f64142q = false;
        } else {
            this.f64142q = true;
        }
        if (this.f64145t.a(n.STARTED)) {
            this.f64145t = n.CREATED;
        }
        t tVarA = t.f303922f.a(this.f64133e);
        if (tVarA != null) {
            int iHashCode = hashCode();
            Log.i("MicroMsg.FlutterViewEngine.Stack", "viewStop hash:" + iHashCode + ", ViewStack.size:" + tVarA.f303924a.size() + ", currentAppState:" + tVarA.f303928e);
            r rVarA = tVarA.a();
            if (rVarA != null) {
                rVarA.f303920e = false;
            }
            if (rVarA != null) {
                FlutterEngine flutterEngine = (FlutterEngine) rVarA.f303917b.get();
                int i16 = rVarA.f303916a;
                if (flutterEngine != null && i16 == iHashCode) {
                    Log.i("MicroMsg.FlutterViewEngine.Stack", "viewStop: called");
                    flutterEngine.getLifecycleChannel().appIsPaused();
                    tVarA.f303927d.put(Integer.valueOf(iHashCode), flutterEngine);
                    tVarA.f303928e = 2;
                }
            }
            synchronized (tVarA.f303924a) {
                if (tVarA.f303924a.size() > 2) {
                    List<r> listSubList = tVarA.f303924a.subList(0, (r3.size() - 2) - 1);
                    o.f(listSubList, "subList(...)");
                    for (r rVar : listSubList) {
                        if (!tVarA.f303925b.contains(Integer.valueOf(rVar.f303916a)) && rVar.f303916a != tVarA.f303926c) {
                            Log.i("MicroMsg.FlutterViewEngine.Stack", "recycle engine view:" + rVar.f303916a);
                            tVarA.f303925b.add(Integer.valueOf(rVar.f303916a));
                        }
                    }
                }
            }
        }
        bd0.l0 l0Var = n0.f14352c;
        n0 n0VarA = l0Var.a(this.f64134f);
        if (n0VarA != null) {
            n0VarA.a("HybridNavPageState.DidDisappear");
        }
        n0 n0VarA2 = l0Var.a(this.f64134f);
        if (n0VarA2 != null) {
            n0VarA2.a("HybridNavPageState.Paused");
        }
    }

    public final void b() {
        Object next;
        t tVarA = t.f303922f.a(this.f64133e);
        if (tVarA != null) {
            int iHashCode = hashCode();
            synchronized (tVarA.f303924a) {
                Log.i("MicroMsg.FlutterViewEngine.Stack", "viewFinish hash:" + iHashCode + ", ViewStack.size:" + tVarA.f303924a.size());
                Iterator it = tVarA.f303924a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (((r) next).f303916a == iHashCode) {
                            break;
                        }
                    }
                }
                r rVar = (r) next;
                if (rVar != null) {
                    rVar.f303919d = true;
                }
            }
        }
    }

    public final ViewGroup c() {
        return this.f64132d.O2();
    }

    public final FlutterPageStyle d() {
        return this.f64132d.R3();
    }

    public final RenderMode e() {
        return d().f64122f == FlutterActivityLaunchConfigs.BackgroundMode.transparent ? RenderMode.texture : RenderMode.surface;
    }

    public final boolean f() {
        return d().f64129p && d().f64120d == 0 && e() == RenderMode.texture;
    }

    public final void g() {
        Display.Mode mode;
        String str = this.D;
        Log.i(str, "onCreate");
        this.f64146u = false;
        z8 z8Var = (z8) this.f64135g.j(z8.class);
        if (z8Var != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z8Var.f217557n == 0) {
                Log.i("MicroMsg.FlutterAPMPlugin", "setPageEnterMills:" + jCurrentTimeMillis);
                z8Var.f217557n = jCurrentTimeMillis;
            }
        }
        bd0.l0 l0Var = n0.f14352c;
        String str2 = this.f64134f;
        n0 n0VarA = l0Var.a(str2);
        if (n0VarA != null) {
            n0VarA.a("HybridNavPageState.ViewReady");
        }
        n0 n0VarA2 = l0Var.a(str2);
        if (n0VarA2 != null) {
            n0VarA2.a("HybridNavPageState.PageEnter");
        }
        r0 r0Var = this.f64132d;
        r0Var.p6().a(this);
        FlutterEngine flutterEngine = this.f64136h;
        AppCompatActivity appCompatActivity = this.f64138m;
        if (appCompatActivity != null) {
            flutterEngine.getActivityControlSurface().attachToActivity(new j(this), r0Var.p6());
        }
        if (appCompatActivity != null) {
            this.f64144s = new PlatformPlugin(appCompatActivity, flutterEngine.getPlatformChannel());
        }
        FlutterView flutterView = this.f64140o;
        if (flutterView != null) {
            flutterView.attachToFlutterEngine(flutterEngine);
        }
        flutterEngine.getRenderer().resumeScheduleFrame();
        if (appCompatActivity != null && Build.VERSION.SDK_INT >= 30) {
            Display display = appCompatActivity.getDisplay();
            Display.Mode mode2 = null;
            Display.Mode[] supportedModes = display != null ? display.getSupportedModes() : null;
            if (supportedModes == null) {
                Log.i(str, "cannot get support display mode");
            } else {
                Log.i(str, "support display mode size:" + supportedModes.length);
                Point point = new Point();
                Display display2 = appCompatActivity.getDisplay();
                if (display2 != null) {
                    display2.getRealSize(point);
                }
                Display display3 = appCompatActivity.getDisplay();
                Float fValueOf = (display3 == null || (mode = display3.getMode()) == null) ? null : Float.valueOf(mode.getRefreshRate());
                Log.i(str, "current refreshRate:" + fValueOf);
                for (Display.Mode mode3 : supportedModes) {
                    Log.i(str, "refreshRate:" + mode3.getRefreshRate());
                    if (point.x == mode3.getPhysicalWidth() && point.y == mode3.getPhysicalHeight() && (mode2 == null || mode3.getRefreshRate() > mode2.getRefreshRate())) {
                        mode2 = mode3;
                    }
                }
                if (mode2 != null) {
                    WindowManager.LayoutParams attributes = appCompatActivity.getWindow().getAttributes();
                    if (fValueOf == null || mode2.getRefreshRate() > fValueOf.floatValue()) {
                        Log.i(str, "refresh rate diff, try set:" + mode2.getRefreshRate());
                        attributes.preferredDisplayModeId = mode2.getModeId();
                        appCompatActivity.getWindow().setAttributes(attributes);
                    }
                }
            }
        }
        u uVar = this.f64139n;
        if (uVar != null) {
            uVar.a(new k(this));
        }
        bd0.r.f14420a.f(this.f64143r);
    }

    public final void h() {
        RenderSurface attachedRenderSurface;
        n0 n0VarA = n0.f14352c.a(this.f64134f);
        if (n0VarA != null) {
            n0VarA.a("HybridNavPageState.PageExit");
        }
        this.f64136h.getActivityControlSurface().detachFromActivity();
        this.f64132d.p6().c(this);
        this.f64145t = n.DESTROYED;
        PlatformPlugin platformPlugin = this.f64144s;
        if (platformPlugin != null) {
            platformPlugin.destroy();
        }
        this.f64144s = null;
        FlutterView flutterView = this.f64140o;
        if (!(flutterView != null && flutterView.isAttachedToFlutterEngine())) {
            Log.i(this.D, "flutterView renderer not attach engine now, just detach platform bridge");
            if (flutterView != null) {
                flutterView.detachPlatformBridges();
            }
            FlutterEngine flutterEngine = this.f64136h;
            flutterEngine.getRenderer().stopRenderingToSurface((flutterView == null || (attachedRenderSurface = flutterView.getAttachedRenderSurface()) == null) ? null : attachedRenderSurface.getRenderSurface());
            flutterEngine.getRenderer().setSemanticsEnabled(false);
        } else if (flutterView != null) {
            flutterView.detachFromFlutterEngine();
        }
        t tVarA = t.f303922f.a(this.f64133e);
        if (tVarA != null) {
            int iHashCode = hashCode();
            synchronized (tVarA.f303924a) {
                FlutterEngine flutterEngine2 = tVarA.f303924a.isEmpty() ^ true ? (FlutterEngine) ((r) ph5.n0.g0(tVarA.f303924a)).f303917b.get() : null;
                ArrayList arrayList = tVarA.f303924a;
                s sVar = new s(iHashCode);
                o.g(arrayList, "<this>");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((Boolean) sVar.invoke(it.next())).booleanValue()) {
                        it.remove();
                    }
                }
                tVarA.f303927d.remove(Integer.valueOf(iHashCode));
                Log.i("MicroMsg.FlutterViewEngine.Stack", "viewDestroy hash:" + iHashCode + ", ViewStack.size:" + tVarA.f303924a.size() + ", currentAppState:" + tVarA.f303928e + ", topEngine:" + flutterEngine2);
                if (tVarA.f303924a.isEmpty() && flutterEngine2 != null) {
                    if (tVarA.f303928e < 1) {
                        Log.i("MicroMsg.FlutterViewEngine.Stack", "checkSendAppState, add missing inactive state");
                        flutterEngine2.getLifecycleChannel().appIsInactive();
                        tVarA.f303928e = 1;
                    }
                    if (tVarA.f303928e < 2) {
                        Log.i("MicroMsg.FlutterViewEngine.Stack", "checkSendAppState, add missing paused state");
                        flutterEngine2.getLifecycleChannel().appIsPaused();
                        tVarA.f303928e = 2;
                    }
                    flutterEngine2.getLifecycleChannel().appIsDetached();
                    tVarA.f303928e = 3;
                    tVarA.f303926c = 0;
                    tVarA.f303925b.clear();
                }
            }
        }
        l.d(this.f64147v, null, null, new md0.l(this, null), 3, null);
    }

    public final void i() {
        if (this.f64146u) {
            String str = this.D;
            Log.i(str, "do resumeRending");
            FlutterEngine flutterEngine = this.f64136h;
            if (!flutterEngine.getRenderer().isDisplayingFlutterUi()) {
                Log.i(str, "do resumeRending origin renderer already detach");
                RenderSurface renderSurface = this.f64137i;
                if (renderSurface != null) {
                    renderSurface.attachToRenderer(flutterEngine.getRenderer());
                }
            }
            flutterEngine.getRenderer().resumeScheduleFrame();
            this.f64146u = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j() {
        /*
            r5 = this;
            bd0.r r0 = bd0.r.f14420a
            boolean r0 = r0.c()
            java.lang.String r1 = r5.D
            if (r0 == 0) goto L1c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "blockResumeTextureView "
            r0.<init>(r2)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            io.flutter.Log.i(r1, r0)
            return
        L1c:
            io.flutter.embedding.engine.renderer.FlutterUiDisplayListener r0 = r5.B
            io.flutter.embedding.android.FlutterView r2 = r5.f64140o
            if (r0 == 0) goto L35
            if (r2 == 0) goto L32
            io.flutter.embedding.engine.renderer.FlutterRenderer r0 = r2.getAttachedRenderer()
            if (r0 == 0) goto L32
            io.flutter.embedding.engine.renderer.FlutterUiDisplayListener r3 = r5.B
            kotlin.jvm.internal.o.d(r3)
            r0.removeIsDisplayingFlutterUiListener(r3)
        L32:
            r0 = 0
            r5.B = r0
        L35:
            r0 = 0
            if (r2 == 0) goto L40
            boolean r3 = r2.isInSwapSurface()
            r4 = 1
            if (r3 != r4) goto L40
            goto L41
        L40:
            r4 = r0
        L41:
            if (r4 == 0) goto L4d
            java.lang.String r3 = "do resumeToTextureView"
            io.flutter.Log.i(r1, r3)
            if (r2 == 0) goto L4d
            r2.switchSurface(r0)
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.flutter.ui.FlutterViewEngine.j():void");
    }

    public final void k() {
        boolean z16 = this.f64151z;
        String str = this.D;
        if (!z16) {
            Log.i(str, "switchToSurfaceView wait isTextureViewUpdated");
            this.A = true;
            return;
        }
        boolean z17 = false;
        this.A = false;
        if (this.f64150y) {
            Log.i(str, "switchToSurfaceView isWaitingAnimEnd");
            return;
        }
        if (e() == RenderMode.texture) {
            FlutterView flutterView = this.f64140o;
            if (flutterView != null && !flutterView.isInSwapSurface()) {
                z17 = true;
            }
            if (z17) {
                Log.i(str, "do switchToSurfaceView, previousPause:" + this.f64148w + ", isWaitingSwitchSurfaceView:" + this.f64149x);
                FlutterRenderer attachedRenderer = flutterView != null ? flutterView.getAttachedRenderer() : null;
                if (attachedRenderer == null) {
                    Log.e(str, "do switchToSurfaceView renderer is null");
                    return;
                }
                this.f64149x = true;
                p pVar = new p(this, attachedRenderer);
                if (attachedRenderer.isDisplayingFlutterUi()) {
                    Log.i(str, "switchToSurfaceView flutter already displayed");
                    pVar.invoke();
                    return;
                }
                if (this.f64148w) {
                    pVar.invoke();
                    return;
                }
                Log.i(str, "switchToSurfaceView flutter not displayed");
                FlutterUiDisplayListener flutterUiDisplayListener = this.B;
                if (flutterUiDisplayListener != null) {
                    o.d(flutterUiDisplayListener);
                    attachedRenderer.removeIsDisplayingFlutterUiListener(flutterUiDisplayListener);
                    this.B = null;
                }
                md0.n nVar = new md0.n(this, attachedRenderer, pVar);
                this.B = nVar;
                attachedRenderer.addIsDisplayingFlutterUiListener(nVar);
            }
        }
    }

    @l0(androidx.lifecycle.m.ON_DESTROY)
    public final void onDestroy() {
        FlutterRenderer attachedRenderer;
        Log.i(this.D, "onDestroy");
        bd0.r.f14420a.e(this.f64143r);
        if (this.B != null) {
            FlutterView flutterView = this.f64140o;
            if (flutterView != null && (attachedRenderer = flutterView.getAttachedRenderer()) != null) {
                FlutterUiDisplayListener flutterUiDisplayListener = this.B;
                o.d(flutterUiDisplayListener);
                attachedRenderer.removeIsDisplayingFlutterUiListener(flutterUiDisplayListener);
            }
            this.B = null;
        }
        if (this.f64145t != n.DESTROYED) {
            h();
        }
    }
}
