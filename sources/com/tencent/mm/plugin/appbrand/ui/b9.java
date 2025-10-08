package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public final class b9 extends fc implements com.tencent.mm.plugin.appbrand.launching.y4, vc {
    public TextView A;
    public AppBrandCircleProgressView B;
    public ViewGroup C;
    public TextView D;
    public di5.a E;
    public Boolean F;
    public ViewStub G;
    public ViewStub H;
    public h21.q0 I;

    /* renamed from: J */
    public p9 f84345J;
    public FrameLayout K;
    public boolean L;
    public boolean M;
    public final Set N;
    public k9 P;

    /* renamed from: x */
    public AppBrandRuntime f84346x;

    /* renamed from: y */
    public int f84347y;

    /* renamed from: z */
    public ImageView f84348z;

    public b9(Context context) {
        super(context);
        this.I = h21.q0.f258333d;
        this.L = true;
        this.M = false;
        this.N = new LinkedHashSet();
        this.f84347y = 0;
        M();
    }

    public static void I(b9 b9Var) {
        b9Var.getClass();
        Set set = b9Var.N;
        LinkedList linkedList = new LinkedList(set);
        set.clear();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((di5.a) it.next()).invoke();
        }
    }

    public int getBgColor() {
        int iOrdinal = this.I.ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? getResources().getColor(R.color.c) : Color.parseColor("#191919") : getResources().getColor(R.color.an);
    }

    private cb1.i getCapsuleBarImplView() {
        View viewFindViewById = findViewById(R.id.a0n);
        if (viewFindViewById instanceof cb1.i) {
            return (cb1.i) viewFindViewById;
        }
        return null;
    }

    public int getNameTextColor() {
        int iOrdinal = this.I.ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? getResources().getColor(R.color.a0c) : Color.parseColor("#CCFFFFFF") : Color.parseColor("#E6000000");
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.hc
    public String G() {
        AppBrandRuntime appBrandRuntime = this.f84346x;
        return "AppBrandUILoadingSplash:" + (appBrandRuntime == null ? "null" : appBrandRuntime.f70470m);
    }

    public void L(AppBrandRuntime appBrandRuntime) {
        String str = appBrandRuntime.a0().f72849e;
        this.f84346x = appBrandRuntime;
        if (appBrandRuntime.U() != null) {
            Activity activityU = appBrandRuntime.U();
            if (getContext() instanceof MutableContextWrapper) {
                ((MutableContextWrapper) getContext()).setBaseContext(activityU);
                F(getBgColor(), !O(), true);
            }
        }
        R();
        N();
    }

    public final void M() {
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        LayoutInflater.from(getContext()).inflate(R.layout.eh, this);
        ImageView imageView = (ImageView) findViewById(R.id.yc);
        this.f84348z = imageView;
        imageView.setImageDrawable(sd.a());
        this.A = (TextView) findViewById(R.id.yh);
        AppBrandCircleProgressView appBrandCircleProgressView = (AppBrandCircleProgressView) findViewById(R.id.bwp);
        this.B = appBrandCircleProgressView;
        g7.a(this.f84348z, appBrandCircleProgressView, this.A);
        AppBrandCircleProgressView appBrandCircleProgressView2 = this.B;
        Context context = getContext();
        Object obj = u3.j.f369215a;
        appBrandCircleProgressView2.setCircleColor(u3.f.a(context, R.color.BW_0_Alpha_0_1));
        this.B.setDotWidth(getResources().getDimensionPixelSize(R.dimen.n7));
        this.B.setDotColor(u3.f.a(getContext(), R.color.m));
        this.B.setCircleStrokeWidth(getResources().getDimensionPixelSize(R.dimen.n6));
        this.B.setProgressColor(u3.f.a(getContext(), R.color.m));
        this.B.setProgressWidth(getResources().getDimensionPixelSize(R.dimen.n8));
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            this.B.setTransitionTimingMs(Integer.MAX_VALUE);
        }
        this.C = (ViewGroup) findViewById(R.id.yi);
        this.G = (ViewStub) findViewById(R.id.auf);
        this.H = (ViewStub) findViewById(R.id.hsm);
        this.K = (FrameLayout) findViewById(R.id.rc2);
        C(true);
        if (mt4.a.a(getContext()) != null) {
            WeakHashMap weakHashMap = g4.o1.f235921a;
            g4.b1.c(this);
        }
        FrameLayout frameLayout = this.K;
        if (frameLayout != null) {
            frameLayout.getViewTreeObserver().addOnPreDrawListener(new d9(this));
        }
        je.g.b("AppBrandUILoadingSplash setupRightButton", new c9(this));
        this.A.getLayoutParams().height = com.tencent.mm.plugin.appbrand.widget.b.a(getContext());
        if (this.f84346x != null) {
            R();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.id.yh));
        arrayList.add(Integer.valueOf(R.id.go));
        arrayList.add(Integer.valueOf(R.id.gn));
        t5.d(arrayList, getView());
        N();
    }

    public final void N() {
        if (findViewById(R.id.sdb) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUILoadingSplash", "initPlayabelView has inited", null);
            return;
        }
        if (wd.a.f390555a == null || this.f84346x == null) {
            return;
        }
        boolean z16 = true;
        try {
            lf0.e eVar = new lf0.e(qy1.d.g().j("clicfg_sns_playable_weapp_loading_view_config_android", "", true, true));
            String str = this.f84346x.f70470m;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUILoadingSplash", String.format("initPlayabelView allow list:%s appid:%s", eVar, str), null);
            int length = eVar.length();
            for (int i16 = 0; i16 < length; i16++) {
                if (com.tencent.mm.sdk.platformtools.x8.D0(eVar.getString(i16), str)) {
                    break;
                }
            }
        } catch (lf0.f e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandUILoadingSplash", "get clicfg_sns_playable_weapp_loading_view_config_android error" + e16.getMessage(), null);
        }
        z16 = false;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandUILoadingSplash", "initPlayabelView not match allow list", null);
            return;
        }
        View view = new View(getContext());
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-17548, -748993}));
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        view.setId(R.id.sdb);
        this.C.addView(view);
        this.K.bringToFront();
    }

    public final boolean O() {
        if (this.I == h21.q0.f258334e) {
            return false;
        }
        if (this.F == null) {
            ue.z zVar = ue.y.f372556b;
            this.F = Boolean.valueOf(zVar != null ? zVar.isDarkMode() : false);
        }
        return this.F.booleanValue();
    }

    public final void P(cb1.i iVar) {
        AppBrandRuntime appBrandRuntime = this.f84346x;
        Context context = (appBrandRuntime == null || appBrandRuntime.U() == null || this.f84346x.V() == null) ? iVar.getContext() : this.f84346x.V().b(this.f84346x.U(), rd1.b.class);
        if (!h21.r2.a(this.f84347y)) {
            iVar.getLayoutParams().height = context.getResources().getDimensionPixelSize(R.dimen.lv);
            iVar.setCapsuleContentAreaMarginEnd(context.getResources().getDimensionPixelSize(R.dimen.lt));
            return;
        }
        iVar.getLayoutParams().height = context.getResources().getDimensionPixelSize(R.dimen.lv);
        if (((cb1.h2) bv4.n0.c(cb1.h2.class)) != null) {
            cb1.d3.c(iVar, context, false);
            if (iVar.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) iVar.getParent();
                kotlin.jvm.internal.o.g(viewGroup, "<this>");
                cb1.d3.a(viewGroup, context, false);
            }
        }
    }

    public final void Q(Configuration configuration) {
        AppBrandRuntime appBrandRuntime = this.f84346x;
        if (appBrandRuntime != null && (appBrandRuntime.k0() instanceof com.tencent.mm.plugin.appbrand.platform.window.activity.r0)) {
            Activity activityR = ((com.tencent.mm.plugin.appbrand.platform.window.activity.r0) this.f84346x.k0()).r();
            if (h21.r2.a(this.f84347y)) {
                ma.g(activityR, true);
                return;
            }
            boolean z16 = configuration.orientation == 2;
            if ((z16 && activityR != null && activityR.isInMultiWindowMode() && activityR.getRequestedOrientation() == 1) || activityR == null) {
                return;
            }
            Window window = activityR.getWindow();
            View decorView = window.getDecorView();
            if (!z16) {
                ma.h(window, false, false);
            } else {
                window.addFlags(1024);
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 4 | 256);
            }
        }
    }

    public final void R() {
        nh5.a.d(null, this.f84346x);
        j9 j9Var = new j9(this);
        cb1.i capsuleBarImplView = getCapsuleBarImplView();
        if (capsuleBarImplView != null) {
            capsuleBarImplView.setStyleColor(O() ? -1 : -16777216);
            capsuleBarImplView.setHomeButtonOnClickListener(j9Var);
            P(capsuleBarImplView);
        }
    }

    public final void S(int i16) {
        if (this.D == null) {
            ViewStub viewStub = (ViewStub) findViewById(R.id.a32);
            if (viewStub == null) {
                return;
            } else {
                this.D = (TextView) viewStub.inflate();
            }
        }
        TextView textView = this.D;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        this.D.setText(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.vc
    public void f(di5.a aVar) {
        this.E = aVar;
    }

    public int getProgress() {
        return this.B.getProgress();
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public View getView() {
        return this;
    }

    @Override // s35.h, s35.k
    public void h6(int i16) {
        B(i16);
        Log.getStackTraceString(new Throwable());
        FrameLayout frameLayout = this.K;
        if (frameLayout != null) {
            frameLayout.setTranslationY(i16);
        }
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void m(String str, String str2) {
        wt0.d0.f417016a.b(this.f84348z, str, null, wt0.q0.f417042d);
        this.A.setText(str2);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void n(int i16) {
        this.C.setBackgroundColor(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.hc, s35.h, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        F(getBgColor(), !O(), true);
        this.B.f();
        try {
            Q(getContext().getResources().getConfiguration());
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public void onCancelPendingInputEvents() {
        super.onCancelPendingInputEvents();
        cb1.i capsuleBarImplView = getCapsuleBarImplView();
        if (capsuleBarImplView != null) {
            capsuleBarImplView.cancelPendingInputEvents();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            Q(configuration);
        } catch (Exception unused) {
        }
        if (this.f84345J != null) {
            try {
                this.f84345J.a(this.f84346x.k0().getOrientationHandler().a());
            } catch (Exception unused2) {
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.hc, android.view.View
    public final boolean post(Runnable runnable) {
        boolean z16 = false;
        if (runnable == null) {
            return false;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (!g4.a1.b(this)) {
            AppBrandRuntime appBrandRuntime = this.f84346x;
            if (appBrandRuntime != null && (appBrandRuntime instanceof ge.n) && ((ge.n) appBrandRuntime).x1()) {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.x3.h(runnable);
                return true;
            }
        }
        return super.post(runnable);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.hc, android.view.View
    public final boolean postDelayed(Runnable runnable, long j16) {
        boolean z16 = false;
        if (runnable == null) {
            return false;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (!g4.a1.b(this)) {
            AppBrandRuntime appBrandRuntime = this.f84346x;
            if (appBrandRuntime != null && (appBrandRuntime instanceof ge.n) && ((ge.n) appBrandRuntime).x1()) {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.x3.i(runnable, j16);
                return true;
            }
        }
        return super.postDelayed(runnable, j16);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.y4
    public void r(final int i16) {
        AppBrandRuntime appBrandRuntime = this.f84346x;
        if (appBrandRuntime == null) {
            return;
        }
        appBrandRuntime.g1(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.ui.b9$$a
            @Override // java.lang.Runnable
            public final void run() {
                b9 b9Var = this.f84349d;
                int i17 = i16;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUILoadingSplash", "onDataTransferState(%s) state=%d", b9Var.f84346x.f70470m, Integer.valueOf(i17));
                if (i17 == 3) {
                    b9Var.S(R.string.a0d);
                    b9Var.G.setVisibility(8);
                }
            }
        });
    }

    public void setActionBar(View view) {
        View viewFindViewById = this.K.findViewById(R.id.a0n);
        if (viewFindViewById != null) {
            this.K.removeView(viewFindViewById);
        }
        view.setId(R.id.a0n);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.C.getResources().getDimensionPixelSize(R.dimen.aw));
        layoutParams.gravity = 8388661;
        this.K.addView(view, layoutParams);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.fc, com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public void setAppServiceType(int i16) {
        if (i16 != this.f84347y) {
            this.f84347y = i16;
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (g4.a1.b(this)) {
                try {
                    Q(getContext().getResources().getConfiguration());
                } catch (Exception unused) {
                }
            }
            P(getCapsuleBarImplView());
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.fc, com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public void setCanShowHideAnimation(boolean z16) {
        this.L = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setLabelInjector(com.tencent.mm.plugin.appbrand.ui.k9 r14) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.ui.b9.setLabelInjector(com.tencent.mm.plugin.appbrand.ui.k9):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.fc, com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public void setProgress(int i16) {
        this.B.setProgress(i16);
    }

    public void setTheme(h21.q0 q0Var) {
        this.I = q0Var;
        this.C.setBackgroundColor(getBgColor());
        this.A.setTextColor(getNameTextColor());
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void y(di5.a aVar) {
        Object[] objArr = new Object[3];
        AppBrandRuntime appBrandRuntime = this.f84346x;
        objArr[0] = appBrandRuntime == null ? "null" : appBrandRuntime.f70470m;
        objArr[1] = Boolean.valueOf(this.L);
        objArr[2] = Boolean.valueOf(this.M);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUILoadingSplash", "animateHide appId[%s] mCanShowHideAnimation[%b], mIsHideInvoked[%b]", objArr);
        if (aVar != null) {
            this.N.add(aVar);
        }
        if (this.M) {
            return;
        }
        this.M = true;
        if (this.L) {
            post(new i9(this));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUILoadingSplash", "animateHide, start hide without animation", null);
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            post(new e9(this, parent));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUILoadingSplash", "animateHide, wrong ViewGroup", null);
        }
    }

    public b9(Context context, AppBrandRuntime appBrandRuntime) {
        super(context);
        this.I = h21.q0.f258333d;
        this.L = true;
        this.M = false;
        this.N = new LinkedHashSet();
        this.f84346x = appBrandRuntime;
        this.f84347y = appBrandRuntime.a0() instanceof AppBrandInitConfigLU ? ((AppBrandInitConfigLU) this.f84346x.a0()).f28816z : 0;
        M();
    }
}
