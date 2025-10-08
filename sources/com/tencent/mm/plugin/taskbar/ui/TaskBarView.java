package com.tencent.mm.plugin.taskbar.ui;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TingMusicRecommendStateChangedEvent;
import com.tencent.mm.dynamicbackground.view.DynamicBackgroundGLSurfaceView;
import com.tencent.mm.dynamicbackground.view.GradientColorBackgroundView;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandCommUseInfo;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopContainerView;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopView;
import com.tencent.mm.plugin.multitask.ui.bg.DynamicBgContainer;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import f74.j4;
import java.util.ArrayList;
import java.util.Iterator;
import sb0.e3;
import vj.u8;

/* loaded from: classes9.dex */
public class TaskBarView extends RecyclerView implements q, a2, c44.b, td1.o0, t {
    public static final /* synthetic */ int W2 = 0;
    public int A2;
    public boolean B2;
    public boolean C2;
    public int D2;
    public int E2;
    public boolean F2;
    public boolean G2;
    public final IListener H2;
    public final int I2;
    public float J2;
    public float K2;
    public float L2;
    public boolean M2;
    public boolean N2;
    public boolean O2;
    public boolean P2;
    public final Interpolator Q2;
    public final Runnable R2;
    public final Runnable S2;
    public int T2;
    public boolean U1;
    public boolean U2;
    public final d1 V1;
    public final t2 V2;
    public o2 W1;
    public q3 X1;
    public final ArrayList Y1;
    public TaskBarContainer Z1;

    /* renamed from: a2 */
    public Context f162618a2;

    /* renamed from: b2 */
    public LinearLayoutManager f162619b2;

    /* renamed from: c2 */
    public boolean f162620c2;

    /* renamed from: d2 */
    public String f162621d2;

    /* renamed from: e2 */
    public i44.n0 f162622e2;

    /* renamed from: f2 */
    public i44.o f162623f2;

    /* renamed from: g2 */
    public i44.m f162624g2;

    /* renamed from: h2 */
    public g44.e f162625h2;

    /* renamed from: i2 */
    public f44.j f162626i2;

    /* renamed from: j2 */
    public androidx.recyclerview.widget.c2 f162627j2;

    /* renamed from: k2 */
    public int f162628k2;

    /* renamed from: l2 */
    public Runnable f162629l2;

    /* renamed from: m2 */
    public boolean f162630m2;

    /* renamed from: n2 */
    public int f162631n2;

    /* renamed from: o2 */
    public boolean f162632o2;

    /* renamed from: p2 */
    public boolean f162633p2;

    /* renamed from: q2 */
    public boolean f162634q2;

    /* renamed from: r2 */
    public boolean f162635r2;

    /* renamed from: s2 */
    public boolean f162636s2;

    /* renamed from: t2 */
    public boolean f162637t2;

    /* renamed from: u2 */
    public boolean f162638u2;

    /* renamed from: v2 */
    public boolean f162639v2;

    /* renamed from: w2 */
    public boolean f162640w2;

    /* renamed from: x2 */
    public boolean f162641x2;

    /* renamed from: y2 */
    public boolean f162642y2;

    /* renamed from: z2 */
    public boolean f162643z2;

    /* renamed from: com.tencent.mm.plugin.taskbar.ui.TaskBarView$1 */
    public class AnonymousClass1 extends IListener<TingMusicRecommendStateChangedEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -160835806;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            int i16 = TaskBarView.W2;
            TaskBarView taskBarView = TaskBarView.this;
            Runnable runnable = taskBarView.S2;
            taskBarView.removeCallbacks(runnable);
            taskBarView.post(runnable);
            return false;
        }
    }

    public TaskBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.U1 = false;
        this.V1 = new d1();
        this.X1 = new q3(Looper.getMainLooper());
        this.Y1 = new ArrayList();
        this.f162619b2 = null;
        this.f162620c2 = false;
        this.f162621d2 = "";
        this.f162628k2 = 0;
        this.f162629l2 = null;
        this.f162630m2 = false;
        this.f162631n2 = 0;
        this.f162632o2 = false;
        this.f162633p2 = false;
        this.f162634q2 = true;
        this.f162635r2 = false;
        this.f162636s2 = false;
        this.f162637t2 = false;
        this.f162638u2 = false;
        this.f162639v2 = false;
        this.f162640w2 = false;
        this.f162641x2 = false;
        this.f162642y2 = false;
        this.f162643z2 = false;
        this.A2 = 0;
        this.B2 = false;
        this.C2 = false;
        this.D2 = 0;
        this.E2 = 0;
        this.F2 = false;
        this.G2 = false;
        this.H2 = new IListener<TingMusicRecommendStateChangedEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.taskbar.ui.TaskBarView.1
            public AnonymousClass1(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = -160835806;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16 = TaskBarView.W2;
                TaskBarView taskBarView = TaskBarView.this;
                Runnable runnable = taskBarView.S2;
                taskBarView.removeCallbacks(runnable);
                taskBarView.post(runnable);
                return false;
            }
        };
        this.I2 = ViewConfiguration.get(a3.f181960a).getScaledTouchSlop();
        this.J2 = 0.0f;
        this.K2 = 0.0f;
        this.L2 = 0.0f;
        this.M2 = false;
        this.N2 = false;
        this.O2 = false;
        this.P2 = false;
        this.Q2 = new DecelerateInterpolator();
        this.R2 = new r1(this);
        this.S2 = new s1(this);
        this.T2 = -1;
        this.U2 = false;
        this.V2 = new m1(this);
        o1(context);
    }

    public static void f1(TaskBarView taskBarView, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "checkDidReAppear CommonUsedDataUpdated:%b, dataRefreshType:%d", Boolean.valueOf(taskBarView.W1.f162763m), Integer.valueOf(i16));
        o2 o2Var = taskBarView.W1;
        if (o2Var.f162763m) {
            int i17 = taskBarView.E2;
            boolean z16 = true;
            if ((i17 == 0 && i16 == 1) || i16 == 2) {
                if (i16 == 1) {
                    taskBarView.E2 = i17 + 1;
                    z16 = false;
                }
                o2Var.f162763m = false;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "onDidReAppear dataRefreshType:%d, isBackFromDesktop:%b", Integer.valueOf(i16), Boolean.valueOf(z16));
                o2Var.f162762l = i16;
                z34.a aVar = o2Var.f162770t;
                aVar.getClass();
                aVar.f441393a = System.currentTimeMillis();
                o2Var.l(z16, 0);
                o2Var.m();
                o2Var.f();
            }
        }
    }

    public static void g1(TaskBarView taskBarView) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "onDidCloseHeader %b", Boolean.valueOf(taskBarView.f162632o2));
        if (taskBarView.f162632o2) {
            return;
        }
        taskBarView.setupMultiTaskScroll(true);
        taskBarView.f162634q2 = true;
        taskBarView.post(taskBarView.R2);
        taskBarView.l1();
        if (taskBarView.f162624g2 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "updateTitleSize to 14f", null);
            int dimensionPixelSize = taskBarView.f162618a2.getResources().getDimensionPixelSize(R.dimen.j4);
            taskBarView.f162624g2.g(dimensionPixelSize);
            i44.n0 n0Var = taskBarView.f162622e2;
            if (n0Var != null) {
                n0Var.g(dimensionPixelSize);
            }
            g44.e eVar = taskBarView.f162625h2;
            if (eVar != null) {
                eVar.g(dimensionPixelSize);
            }
            f44.j jVar = taskBarView.f162626i2;
            if (jVar != null) {
                jVar.g(dimensionPixelSize);
            }
            taskBarView.f162624g2.r(false);
        }
        if (taskBarView.C2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "ljd checkUpdateCacheWhenCloseHeader", null);
            taskBarView.C2 = false;
            ((com.tencent.mm.feature.appbrand.support.c0) ((yr.j) bv4.n0.c(yr.j.class))).getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "notifyCommonUsedAppCacheUpdate", null);
            com.tencent.mm.plugin.appbrand.appusage.l0 l0Var = (com.tencent.mm.plugin.appbrand.appusage.l0) h9.Ma(com.tencent.mm.plugin.appbrand.appusage.l0.class);
            l0Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppStorage", "ljd notifyCommonUsedAppCacheUpdate db", null);
            l0Var.doNotify("batch", 3, 0);
            com.tencent.mm.plugin.appbrand.appusage.j0.f72069h = false;
        }
    }

    public AppBrandDesktopContainerView getDesktopContainer() {
        return this.Z1.getDesktopContainerView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getEmptyViewTopMargin() throws Resources.NotFoundException {
        i44.m mVar;
        i44.o oVar;
        i44.n0 n0Var;
        ArrayList arrayList = this.Y1;
        byte b16 = arrayList.size() - (arrayList.contains(5) ? 1 : 0) == 1;
        int iF = is4.a.f(getContext(), R.dimen.dl);
        if (b16 == true) {
            return (getHeight() - (arrayList.contains(5) ? iF : 0)) / 3;
        }
        int height = getHeight();
        if (arrayList.contains(5)) {
            height -= iF;
        }
        if (arrayList.contains(1) && (n0Var = this.f162622e2) != null) {
            height -= n0Var.getHeight();
        }
        if (arrayList.contains(2) && (oVar = this.f162623f2) != null) {
            height -= oVar.getHeight();
        }
        if (arrayList.contains(7) && (mVar = this.f162624g2) != null) {
            height -= mVar.getHeight();
        }
        return Math.max(height / 3, is4.a.f(getContext(), R.dimen.cn));
    }

    public static void i1(TaskBarView taskBarView, int i16, LocalUsageInfo localUsageInfo, int i17, boolean z16) {
        taskBarView.getClass();
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = i16;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(z16 ? "2:" : "1:");
        sb6.append(i17);
        appBrandStatObject.f82714g = sb6.toString();
        if (localUsageInfo != null) {
            taskBarView.f162641x2 = true;
            taskBarView.t1();
            taskBarView.postDelayed(new k1(taskBarView, localUsageInfo, i16, appBrandStatObject), x34.j0.b() ? ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_android_appbrand_pulldown_launch_remove_delay_millis, 0L) : 0L);
        }
    }

    private void setupMultiTaskScroll(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "setupMultiTaskScroll %b", Boolean.valueOf(z16));
        Context context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((MultiTaskUIC) zVar.a((AppCompatActivity) context).a(MultiTaskUIC.class)).G3(z16);
    }

    @Override // td1.o0
    public void B() {
    }

    @Override // td1.o0
    public void E(int i16) {
        z zVar = this.Z1.f162596d;
        if (zVar != null) {
            zVar.b(0L, i16, false);
        }
    }

    @Override // td1.o0
    public boolean a() {
        return !((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() && this.W1.f162759i.size() > 0;
    }

    @Override // td1.o0
    public void b(LocalUsageInfo localUsageInfo, int i16, int i17) {
        o2 o2Var = this.W1;
        if (o2Var == null) {
            return;
        }
        o2Var.k(localUsageInfo, i16, i17, false);
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.q
    public void c() {
        k();
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00d4  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.taskbar.ui.TaskBarView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public RecyclerView getRecyclerView() {
        return this;
    }

    public int getTaskBarContainerBottom() {
        return getBottom();
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        return 0.0f;
    }

    @Override // td1.o0
    public void i(int i16, td1.n0 n0Var, boolean z16) {
        int i17;
        Integer numValueOf = Integer.valueOf(i16);
        String str = n0Var.f363664a.f71958h;
        int i18 = n0Var.f363665b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "launchAppBrandWithCheck, %d %s %d %b", numValueOf, str, Integer.valueOf(i18), Boolean.valueOf(this.f162637t2));
        if (this.f162637t2) {
            return;
        }
        this.W1.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "checkLaunchAppBrand checkOk: %b", Boolean.TRUE);
        this.f162639v2 = false;
        this.f162640w2 = false;
        int i19 = 2;
        if (i18 == 2) {
            i1(this, 1104, n0Var.f363664a, i16, z16);
        } else if (i18 == 7) {
            i1(this, 1271, n0Var.f363664a, i16, z16);
        } else {
            i1(this, com.tencent.mm.plugin.appbrand.jsapi.bluetooth.z.CTRL_INDEX, n0Var.f363664a, i16, z16);
        }
        o2 o2Var = this.W1;
        o2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "reportOnItemClicked appId:%s,pos:%d,viewType:%d,desktop:%b", n0Var.f363664a.f71955e, Integer.valueOf(i16), Integer.valueOf(i18), Boolean.valueOf(z16));
        LocalUsageInfo localUsageInfo = n0Var.f363664a;
        String strB = com.tencent.mm.plugin.multitask.s0.b(localUsageInfo.f71955e, localUsageInfo.f71956f);
        String extra_data = "";
        if (i18 == 2) {
            i17 = 3;
        } else if (i18 == 7) {
            AppBrandCommUseInfo appBrandCommUseInfo = n0Var.f363664a.f71968u;
            if (appBrandCommUseInfo != null && !x8.K0(appBrandCommUseInfo.f71932f)) {
                extra_data = n0Var.f363664a.f71968u.f71932f;
                kotlin.jvm.internal.o.f(extra_data, "extra_data");
            }
            i17 = 14;
        } else {
            i17 = 1;
        }
        o2Var.f162774x = i17;
        if (!z16) {
            i19 = 1;
        } else if (i18 == 2) {
            i19 = 3;
        }
        o2Var.f162770t.e(i17, i16, strB, i19, null, extra_data, o2Var.f162762l, n0Var.f363664a.f71954d);
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.q
    public void k() {
        di1.n1 n1Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "[onOpenHeader]", null);
        if (!this.f162633p2) {
            ArrayList arrayList = this.Y1;
            if (arrayList.size() > 1 && arrayList.contains(3)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "other tips show[speard], mark", null);
                rg0.j1.u().d().x(y2.USERINFO_TASKBAR_HAS_SHOWED_EMPTY_OTHER_TIPS_BOOLEAN_SYNC, Boolean.TRUE);
            }
            if (n1() && arrayList.contains(4) && rg0.j1.u().d().o(y2.USERINFO_TASKBAR_HAS_SHOWED_EMPTY_OTHER_TIPS_BOOLEAN_SYNC, false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "other tips hide[speard], mark disabled", null);
                rg0.j1.u().d().x(y2.USERINFO_TASKBAR_SHOULD_NOT_SHOW_EMPTY_OTHER_TIPS_BOOLEAN_SYNC, Boolean.TRUE);
            }
            this.f162643z2 = false;
            setupMultiTaskScroll(false);
            Object objM = rg0.j1.u().d().m(y2.USERINFO_WXA_SEARCH_FROM_DESKTOP_INPUT_HINT_CONTENT_STRING_SYNC, null);
            if (objM instanceof String) {
                String str = (String) objM;
                String str2 = this.f162621d2;
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = str2;
                }
                this.f162621d2 = str;
            }
            o2 o2Var = this.W1;
            o2Var.f162763m = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "onOpenHeader commonUsedDataUpdated:" + o2Var.f162763m, null);
            ((com.tencent.mm.feature.appbrand.support.x) ((yr.f) bv4.n0.c(yr.f.class))).getClass();
            com.tencent.mm.plugin.appbrand.report.v0.f83322b = com.tencent.mm.plugin.appbrand.report.v0.a();
            this.f162633p2 = true;
            this.f162634q2 = false;
            this.f162639v2 = true;
            this.f162640w2 = true;
            this.E2 = 0;
            ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
            mh4.l2.o();
            ((sb0.w1) ((mh4.v0) bv4.n0.c(mh4.v0.class))).Ka(42, 262208);
            o2 o2Var2 = this.W1;
            o2Var2.getClass();
            ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).getClass();
            bi1.r0 r0Var = bi1.r0.f16282a;
            bi1.r0.f16285d = System.currentTimeMillis();
            String strJ = rg0.j1.b().j();
            int iD = hi5.e.f262034d.d(100);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(bi1.r0.f16285d);
            sb6.append('_');
            sb6.append(strJ.hashCode());
            sb6.append('_');
            sb6.append(iD);
            bi1.r0.f16286e = sb6.toString();
            z34.a aVar = o2Var2.f162770t;
            aVar.getClass();
            ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).getClass();
            aVar.f441393a = bi1.r0.f16285d;
            ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).getClass();
            String str3 = bi1.r0.f16286e;
            aVar.f441394b = str3;
            com.tencent.mm.sdk.platformtools.m2.j("TaskBarReporter", "open mOpenSession:%s", str3);
            long jCurrentTimeMillis = System.currentTimeMillis();
            o2Var2.f162771u = jCurrentTimeMillis;
            o2Var2.f162774x = 0;
            o2Var2.f162762l = 0;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "onDidAppear lastStartTime:%d", Long.valueOf(jCurrentTimeMillis));
            o2Var2.l(false, 0);
            o2Var2.f();
            ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).getClass();
            if (bi1.r0.f16284c) {
                bi1.a0 a0Var = bi1.a.f16232b;
                a0Var.f16241u = true;
                ((j4) ((u8) bv4.n0.c(u8.class))).fa(false);
                a0Var.q2(false);
                if (bi1.r0.f16284c && (n1Var = bi1.r0.f16283b) != null) {
                    n1Var.a();
                }
                di1.n1 n1Var2 = bi1.r0.f16283b;
                if (n1Var2 != null) {
                    n1Var2.c();
                }
            }
            Bundle bundle = new Bundle();
            ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).getClass();
            bundle.putString("session_id", bi1.r0.f16286e);
            yr.j jVar = (yr.j) bv4.n0.c(yr.j.class);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            y1 y1Var = new y1(this, 1);
            ((com.tencent.mm.feature.appbrand.support.c0) jVar).getClass();
            com.tencent.mm.plugin.appbrand.appusage.c1.G0().t0(jCurrentTimeMillis2, true, bundle, 6, 0, -1, -1L, null, y1Var);
            h4 h4Var = (h4) bv4.n0.c(h4.class);
            r5 r5Var = r5.f83591o;
            h4Var.ng(r5Var);
            h4Var.p7(r5Var);
            h4Var.I8();
            o2 o2Var3 = this.W1;
            if (o2Var3 != null) {
                o2Var3.i(this.f162622e2, 1);
                this.W1.i(this.f162623f2, 2);
                this.W1.i(this.f162624g2, 7);
            }
        }
        setLayoutFrozen(false);
        postDelayed(new f1(this), 100L);
    }

    public void k1(int i16) {
        postDelayed(new e1(this, i16), D0() ? 200L : 0L);
    }

    @Override // td1.o0
    public void l(boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "notifyDesktopClosed isBack:%b, isDataChange:%b", Boolean.valueOf(z16), Boolean.valueOf(z17));
        this.f162636s2 = false;
        this.Z1.f162602m.setImportantForAccessibility(2);
        if (z16) {
            if (!z17) {
                this.W1.l(true, 0);
                return;
            }
            Bundle bundle = new Bundle();
            ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).getClass();
            bundle.putString("session_id", bi1.r0.f16286e);
            yr.j jVar = (yr.j) bv4.n0.c(yr.j.class);
            boolean z18 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            y1 y1Var = new y1(this, 2);
            ((com.tencent.mm.feature.appbrand.support.c0) jVar).getClass();
            com.tencent.mm.plugin.appbrand.appusage.c1.G0().t0(jCurrentTimeMillis, true, bundle, 11, 0, -1, -1L, null, y1Var);
        }
    }

    public void l1() {
        Object[] objArr = new Object[7];
        objArr[0] = Boolean.valueOf(this.f162636s2);
        objArr[1] = Boolean.valueOf(this.f162638u2);
        objArr[2] = Boolean.valueOf(this.f162635r2);
        objArr[3] = Boolean.valueOf(this.f162634q2);
        objArr[4] = Boolean.valueOf(!this.f162637t2);
        objArr[5] = Boolean.valueOf(this.W1.f162766p == 0);
        objArr[6] = Boolean.valueOf(!this.f162632o2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "checkReloadData isInSecondaryPage[%b],isStopped[%b] | shouldReloadOnAppear[%b] isHeaderDidClose[%b] !isPaused[%b] isOnMainTab[%b] !isHeaderStartOpen[%b]", objArr);
        if (!this.f162636s2 && (!this.f162638u2 || this.f162634q2)) {
            if (!this.f162635r2 || !this.f162634q2 || this.f162637t2) {
                return;
            }
            if (!(this.W1.f162766p == 0) || this.f162632o2) {
                return;
            }
        }
        Runnable runnable = this.S2;
        removeCallbacks(runnable);
        post(runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004d  */
    @Override // td1.o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m(boolean r17, td1.n0 r18, int r19, boolean r20, int r21) {
        /*
            r16 = this;
            r0 = r18
            r1 = r16
            com.tencent.mm.plugin.taskbar.ui.o2 r2 = r1.W1
            r2.getClass()
            java.lang.String r3 = "item"
            kotlin.jvm.internal.o.g(r0, r3)
            com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo r3 = r0.f363664a
            java.lang.String r3 = r3.f71955e
            java.lang.Integer r4 = java.lang.Integer.valueOf(r19)
            int r5 = r0.f363665b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r6}
            java.lang.String r4 = "MicroMsg.TaskBarViewPresenter"
            java.lang.String r6 = "reportOnItemManualAddDeleteMyWeApp appId:%s,pos:%d, viewType:%d"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r6, r3)
            com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo r3 = r0.f363664a
            java.lang.String r4 = r3.f71955e
            int r3 = r3.f71956f
            java.lang.String r10 = com.tencent.mm.plugin.multitask.s0.b(r4, r3)
            r3 = 2
            r4 = 1
            r6 = 7
            if (r5 != r3) goto L3a
            r7 = 3
            goto L3e
        L3a:
            if (r5 != r6) goto L40
            r7 = 14
        L3e:
            r9 = r7
            goto L41
        L40:
            r9 = r4
        L41:
            if (r17 == 0) goto L45
            r7 = r4
            goto L46
        L45:
            r7 = r3
        L46:
            if (r17 == 0) goto L4a
            r3 = 6
            goto L4b
        L4a:
            r3 = r6
        L4b:
            if (r5 != r6) goto L4f
            r3 = 8
        L4f:
            r8 = r3
            z34.a r6 = r2.f162770t
            r11 = 0
            r13 = 0
            r14 = 0
            com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo r0 = r0.f363664a
            java.lang.String r15 = r0.f71954d
            r12 = r21
            r6.c(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.taskbar.ui.TaskBarView.m(boolean, td1.n0, int, boolean, int):void");
    }

    public void m1() throws Resources.NotFoundException {
        i44.m mVar = this.f162624g2;
        if (mVar == null || !mVar.p()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "updateTitleSize to 12f", null);
        int dimensionPixelSize = this.f162618a2.getResources().getDimensionPixelSize(R.dimen.ja);
        this.f162624g2.g(dimensionPixelSize);
        i44.n0 n0Var = this.f162622e2;
        if (n0Var != null) {
            n0Var.g(dimensionPixelSize);
        }
        g44.e eVar = this.f162625h2;
        if (eVar != null) {
            eVar.g(dimensionPixelSize);
        }
        f44.j jVar = this.f162626i2;
        if (jVar != null) {
            jVar.g(dimensionPixelSize);
        }
        if (this.f162624g2.p()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "need restrictMoreViewWidget", null);
            this.f162624g2.r(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x01d6  */
    @Override // com.tencent.mm.plugin.taskbar.ui.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(int r23, int r24) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.taskbar.ui.TaskBarView.n(int, int):void");
    }

    public final boolean n1() {
        boolean zO = rg0.j1.u().d().o(y2.USERINFO_TASKBAR_SHOULD_NOT_SHOW_EMPTY_OTHER_TIPS_BOOLEAN_SYNC, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "enableOthersWording %b", Boolean.valueOf(!zO));
        return !zO;
    }

    public final void o1(Context context) {
        this.f162618a2 = context;
        setItemAnimator(this.V1);
        N(new x1(this, null));
        setVerticalFadingEdgeEnabled(false);
        setNestedScrollingEnabled(true);
        setBackground(null);
        o1 o1Var = new o1(this, context);
        this.f162619b2 = o1Var;
        setLayoutManager(o1Var);
        setOverScrollMode(2);
        f(this.V2);
        androidx.recyclerview.widget.c2 w1Var = new w1(this);
        this.f162627j2 = w1Var;
        setAdapter(w1Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "TaskBarView init %d", Integer.valueOf(hashCode()));
        this.H2.alive();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        View rootView = getRootView();
        if (rootView == null) {
            return;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.N2) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        TaskBarContainer taskBarContainer = this.Z1;
        if (taskBarContainer == null || this.f162628k2 == taskBarContainer.getViewHeight()) {
            return;
        }
        int viewHeight = this.Z1.getViewHeight();
        this.f162628k2 = viewHeight;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "onMeasure fixedViewHeight: %d, measuredHeight: %d", Integer.valueOf(viewHeight), Integer.valueOf(this.Z1.getMeasuredHeight()));
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i16) {
        TaskBarContainer taskBarContainer;
        super.onVisibilityChanged(view, i16);
        if (i16 == 8 || i16 == 4) {
            if (this.f162641x2 && (taskBarContainer = this.Z1) != null) {
                int i17 = this.A2;
                z zVar = taskBarContainer.f162596d;
                if (zVar != null) {
                    zVar.b(100L, i17, true);
                }
                this.A2 = 0;
                this.f162641x2 = false;
            }
            if (this.f162630m2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "onVisibilityChanged needRefresh", null);
                this.f162630m2 = false;
                Runnable runnable = this.f162629l2;
                if (runnable != null) {
                    removeCallbacks(runnable);
                }
                n1 n1Var = new n1(this);
                this.f162629l2 = n1Var;
                postDelayed(n1Var, 1000L);
            }
        }
    }

    public final boolean p1() {
        i44.o oVar;
        i44.m mVar;
        i44.n0 n0Var = this.f162622e2;
        return (n0Var != null && n0Var.f266824m.W1) || ((oVar = this.f162623f2) != null && oVar.f266824m.W1) || ((mVar = this.f162624g2) != null && mVar.f266824m.W1);
    }

    @Override // android.view.View
    public boolean post(Runnable runnable) {
        synchronized (this) {
            q3 q3Var = this.X1;
            if (q3Var == null) {
                return false;
            }
            return q3Var.post(runnable);
        }
    }

    @Override // android.view.View
    public boolean postDelayed(Runnable runnable, long j16) {
        synchronized (this) {
            q3 q3Var = this.X1;
            if (q3Var == null) {
                return false;
            }
            return q3Var.postDelayed(runnable, j16);
        }
    }

    public void q1() {
        this.f162639v2 = false;
        this.f162640w2 = false;
        this.f162641x2 = false;
        if (((mh4.w0) bv4.n0.c(mh4.w0.class)) != null) {
            this.f162636s2 = true;
            mh4.d2 d2Var = new mh4.d2();
            d2Var.f305076b = 42;
            d2Var.f305077c = 262208;
            boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_weapp_mainframe_search_style, 0) == 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "onSearchClick isSupportSearchStyle:%b", Boolean.valueOf(z16));
            d2Var.C = z16;
            d2Var.D = a();
            d2Var.A = true ^ ((sb0.a2) ((tb0.v0) bv4.n0.c(tb0.v0.class))).aa(42, 262208);
            ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).fa(this.f162618a2, d2Var);
            ((sb0.w1) ((mh4.v0) bv4.n0.c(mh4.v0.class))).Fa(42, 262208);
        }
        t(12, false, false, null);
    }

    public void r1() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "onTeenModeStatusChanged", null);
        this.W1.b(true, 300L);
        final AppBrandDesktopView appBrandDesktopView = (AppBrandDesktopView) getDesktopContainer().f85819f;
        appBrandDesktopView.getClass();
        if (((rd5.t0) rd5.t0.f344539d).f344541a.get()) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: td1.l$$a
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                int i16 = AppBrandDesktopView.X0;
                AppBrandDesktopView appBrandDesktopView2 = appBrandDesktopView;
                appBrandDesktopView2.n1();
                appBrandDesktopView2.m1();
                appBrandDesktopView2.l1(is4.a.B(appBrandDesktopView2.getContext()));
            }
        });
    }

    @Override // android.view.View
    public boolean removeCallbacks(Runnable runnable) {
        synchronized (this) {
            q3 q3Var = this.X1;
            if (q3Var == null) {
                return false;
            }
            q3Var.removeCallbacks(runnable);
            return true;
        }
    }

    public void s1(td1.n0 n0Var, int i16) {
        if (n0Var.f363665b == 7) {
            this.W1.h(n0Var, i16, 2, 9);
        } else {
            this.W1.h(n0Var, i16, 2, 7);
        }
    }

    public void setHeaderContainer(TaskBarContainer taskBarContainer) {
        this.Z1 = taskBarContainer;
        getDesktopContainer().setCallback(this);
    }

    @Override // td1.o0
    public void t(int i16, boolean z16, boolean z17, String str) {
        o2 o2Var = this.W1;
        if (o2Var == null) {
            return;
        }
        o2Var.f162774x = i16;
        int i17 = !z16 ? 1 : z17 ? 3 : 2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "reportOnItemClicked type:%d", Integer.valueOf(i16));
        o2Var.f162770t.e(i16, 0, "", i17, str, "", o2Var.f162762l, "");
    }

    public final void t1() {
        if (this.Z1 == null || !x34.j0.b()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "switchToGradientBackgroundView", null);
        Object parent = this.Z1.getParent();
        if (parent instanceof View) {
            ((View) parent).setBackgroundColor(this.f162618a2.getResources().getColor(R.color.a9e));
        }
        DynamicBgContainer backgroundGLSurfaceContainer = this.Z1.getBackgroundGLSurfaceContainer();
        if (backgroundGLSurfaceContainer != null) {
            synchronized (backgroundGLSurfaceContainer) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DynamicBgContainer.", "pause", null);
                GradientColorBackgroundView gradientBgView = backgroundGLSurfaceContainer.getGradientBgView();
                if (gradientBgView != null) {
                    gradientBgView.setVisibility(0);
                }
                GradientColorBackgroundView gradientBgView2 = backgroundGLSurfaceContainer.getGradientBgView();
                if (gradientBgView2 != null) {
                    gradientBgView2.setAlpha(1.0f);
                }
                DynamicBackgroundGLSurfaceView dynamicBackgroundGLSurfaceView = backgroundGLSurfaceContainer.dynamicBgSurfaceView;
                if (dynamicBackgroundGLSurfaceView != null) {
                    dynamicBackgroundGLSurfaceView.b();
                }
            }
            this.F2 = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0076  */
    @Override // td1.o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void u(td1.n0 r17, boolean r18, boolean r19, boolean r20, int r21) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            if (r19 != 0) goto Ld
            boolean r3 = r0.f162636s2
            if (r3 == 0) goto Ld
            return
        Ld:
            if (r19 == 0) goto L87
            com.tencent.mm.plugin.taskbar.ui.o2 r3 = r0.W1
            r3.getClass()
            java.lang.String r4 = "item"
            kotlin.jvm.internal.o.g(r1, r4)
            com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo r4 = r1.f363664a
            java.lang.String r5 = r4.f71955e
            int r4 = r4.f71956f
            java.lang.String r9 = com.tencent.mm.plugin.multitask.s0.b(r5, r4)
            com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo r4 = r1.f363664a
            java.lang.String r4 = r4.f71955e
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r20)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r18)
            int r7 = r1.f363665b
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r9, r5, r6, r8}
            java.lang.String r5 = "MicroMsg.TaskBarViewPresenter"
            java.lang.String r6 = "reportOnItemAppear appId:%s,multiTaskId:%s loadMore:%b isMy:%b, viewType:%d"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r4)
            r4 = 3
            r5 = 2
            java.lang.String r6 = ""
            if (r7 != r5) goto L4a
            r8 = r4
            goto L68
        L4a:
            r8 = 7
            if (r7 != r8) goto L6a
            com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo r7 = r1.f363664a
            com.tencent.mm.plugin.appbrand.appusage.AppBrandCommUseInfo r7 = r7.f71968u
            r8 = 14
            if (r7 == 0) goto L68
            java.lang.String r7 = r7.f71932f
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r7 != 0) goto L68
            com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo r6 = r1.f363664a
            com.tencent.mm.plugin.appbrand.appusage.AppBrandCommUseInfo r6 = r6.f71968u
            java.lang.String r6 = r6.f71932f
            java.lang.String r7 = "extra_data"
            kotlin.jvm.internal.o.f(r6, r7)
        L68:
            r12 = r6
            goto L6d
        L6a:
            r7 = 1
            r12 = r6
            r8 = r7
        L6d:
            if (r2 == 0) goto L71
            r10 = r4
            goto L72
        L71:
            r10 = r5
        L72:
            if (r20 == 0) goto L76
            r7 = r4
            goto L77
        L76:
            r7 = r5
        L77:
            z34.a r6 = r3.f162770t
            java.lang.String r11 = ""
            int r14 = r3.f162762l
            com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo r1 = r1.f363664a
            java.lang.String r15 = r1.f71954d
            r13 = r21
            r6.d(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            goto L8e
        L87:
            com.tencent.mm.plugin.taskbar.ui.o2 r3 = r0.W1
            r4 = r21
            r3.j(r1, r2, r4)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.taskbar.ui.TaskBarView.u(td1.n0, boolean, boolean, boolean, int):void");
    }

    public final void u1() {
        int i16;
        this.U1 = ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).ya();
        ArrayList arrayList = this.Y1;
        arrayList.clear();
        if (this.U1) {
            if (((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).ga() == 2) {
                arrayList.add(8);
            } else {
                arrayList.add(6);
            }
            ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).getClass();
            Object[] objArr = new Object[1];
            di1.n1 n1Var = bi1.r0.f16283b;
            objArr[0] = n1Var != null ? Integer.valueOf(n1Var.hashCode()) : null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AudioPanelTaskBarController", "attachTaskBarController view: %s", objArr);
            if (bi1.r0.f16283b != null) {
                bi1.r0.f16284c = true;
            }
        } else {
            ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).getClass();
            if (bi1.r0.f16284c) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AudioPanelTaskBarController", "detachTaskBarController", null);
                bi1.r0.f16284c = false;
            }
        }
        boolean z16 = this.W1.f162757g.size() > 0 && !c44.k.f19554e.a(1);
        boolean z17 = this.W1.f162758h.size() > 0 && !c44.k.f19554e.a(1);
        boolean z18 = this.W1.f162759i.size() > 0 && !c44.k.f19554e.a(1);
        if (z16) {
            arrayList.add(1);
            i16 = 1;
        } else {
            i16 = 0;
        }
        if (z17 && !z18) {
            i16++;
            arrayList.add(2);
        }
        if (z18) {
            i16++;
            arrayList.add(7);
        }
        if (this.W1.a(4).f19558c.size() > 0) {
            arrayList.add(4);
        }
        if (arrayList.size() == i16 && (i16 == 0 || n1())) {
            arrayList.add(3);
        }
        Object[] objArr2 = new Object[1];
        StringBuilder sb6 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb6.append(((Integer) it.next()).intValue());
            sb6.append(",");
        }
        objArr2[0] = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "update section: %s", objArr2);
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.q
    public void v(int i16) {
        n(i16, 0);
    }

    @Override // td1.o0
    public void x(boolean z16, int i16) {
        o2 o2Var = this.W1;
        o2Var.getClass();
        boolean zB = x34.j0.b();
        z34.a aVar = o2Var.f162770t;
        int i17 = !z16 ? i16 : 0;
        int i18 = z16 ? i16 : 0;
        aVar.b(2, zB ? 1 : 0, i17, 0, 0, 0, 0, 0, i18, 0, 0, z16 ? 3 : 2, 0, o2Var.f162762l);
    }

    public TaskBarView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.U1 = false;
        this.V1 = new d1();
        this.X1 = new q3(Looper.getMainLooper());
        this.Y1 = new ArrayList();
        this.f162619b2 = null;
        this.f162620c2 = false;
        this.f162621d2 = "";
        this.f162628k2 = 0;
        this.f162629l2 = null;
        this.f162630m2 = false;
        this.f162631n2 = 0;
        this.f162632o2 = false;
        this.f162633p2 = false;
        this.f162634q2 = true;
        this.f162635r2 = false;
        this.f162636s2 = false;
        this.f162637t2 = false;
        this.f162638u2 = false;
        this.f162639v2 = false;
        this.f162640w2 = false;
        this.f162641x2 = false;
        this.f162642y2 = false;
        this.f162643z2 = false;
        this.A2 = 0;
        this.B2 = false;
        this.C2 = false;
        this.D2 = 0;
        this.E2 = 0;
        this.F2 = false;
        this.G2 = false;
        this.H2 = new IListener<TingMusicRecommendStateChangedEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.taskbar.ui.TaskBarView.1
            public AnonymousClass1(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = -160835806;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i162 = TaskBarView.W2;
                TaskBarView taskBarView = TaskBarView.this;
                Runnable runnable = taskBarView.S2;
                taskBarView.removeCallbacks(runnable);
                taskBarView.post(runnable);
                return false;
            }
        };
        this.I2 = ViewConfiguration.get(a3.f181960a).getScaledTouchSlop();
        this.J2 = 0.0f;
        this.K2 = 0.0f;
        this.L2 = 0.0f;
        this.M2 = false;
        this.N2 = false;
        this.O2 = false;
        this.P2 = false;
        this.Q2 = new DecelerateInterpolator();
        this.R2 = new r1(this);
        this.S2 = new s1(this);
        this.T2 = -1;
        this.U2 = false;
        this.V2 = new m1(this);
        o1(context);
    }
}
