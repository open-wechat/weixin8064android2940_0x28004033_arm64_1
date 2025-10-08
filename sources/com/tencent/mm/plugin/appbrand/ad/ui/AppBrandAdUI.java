package com.tencent.mm.plugin.appbrand.ad.ui;

import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.plugin.appbrand.ad.jsapi.m;
import com.tencent.mm.plugin.appbrand.ad.jsapi.s;
import com.tencent.mm.plugin.appbrand.fc;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.l;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.ui.ma;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.n9;
import com.tencent.mm.ui.nc;
import com.tencent.mm.ui.oj;
import g11.q;
import g11.r;
import java.util.Map;
import rd1.h0;
import s35.n;

/* loaded from: classes8.dex */
public class AppBrandAdUI extends MMBaseActivity {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f70606n = 0;

    /* renamed from: f, reason: collision with root package name */
    public k6 f70607f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f70608g;

    /* renamed from: h, reason: collision with root package name */
    public e f70609h;

    /* renamed from: i, reason: collision with root package name */
    public q f70610i;

    /* renamed from: m, reason: collision with root package name */
    public IListener f70611m = new IListener<AppBrandCloseAppBrandAdUIEvent>(b0.f50648d) { // from class: com.tencent.mm.plugin.appbrand.ad.ui.AppBrandAdUI.6
        {
            this.__eventId = -838435681;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            AppBrandCloseAppBrandAdUIEvent appBrandCloseAppBrandAdUIEvent = (AppBrandCloseAppBrandAdUIEvent) iEvent;
            k6 k6Var = AppBrandAdUI.this.f70607f;
            if (k6Var == null || x8.K0(k6Var.f70470m) || !AppBrandAdUI.this.f70607f.f70470m.equalsIgnoreCase(appBrandCloseAppBrandAdUIEvent.f70617g.f70632a)) {
                return false;
            }
            m2.j("MicroMsg.AppBrandAdUI[AppBrandSplashAd]", "receive close splash ad event, finish", null);
            AppBrandAdUI.this.finish();
            AppBrandAdUI.this.overridePendingTransition(nc.f196247c, nc.f196248d);
            return true;
        }
    };

    public final void F6() {
        k6 k6Var;
        View decorView = getWindow().getDecorView();
        decorView.requestApplyInsets();
        if (getResources().getConfiguration().orientation == 2) {
            ma.g(this, true);
            q qVar = this.f70610i;
            if (qVar != null) {
                qVar.setBarTopMargin(0);
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            decorView.setSystemUiVisibility(1296);
        } else {
            decorView.setSystemUiVisibility(1280);
        }
        q qVar2 = this.f70610i;
        if (qVar2 == null || (k6Var = this.f70607f) == null) {
            return;
        }
        qVar2.setBarTopMargin(k6Var.k0().getStatusBar() != null ? this.f70607f.k0().getStatusBar().f309620a : 0);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        if (isFinishing()) {
            overridePendingTransition(nc.f196247c, nc.f196248d);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        F6();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        c0 c0Var;
        r rVar;
        super.onCreate(bundle);
        n.e(getWindow());
        n9.c(getWindow(), true);
        FrameLayout frameLayout = new FrameLayout(this);
        this.f70608g = frameLayout;
        frameLayout.setBackgroundColor(0);
        setContentView(this.f70608g);
        String stringExtra = getIntent().getStringExtra("appId");
        if (x8.K0(stringExtra)) {
            m2.e("MicroMsg.AppBrandAdUI[AppBrandSplashAd]", "onCreate, appId is null", null);
            finish();
            return;
        }
        k6 k6VarB = l.b(stringExtra);
        this.f70607f = k6VarB;
        if (k6VarB == null || k6VarB.q0()) {
            m2.e("MicroMsg.AppBrandAdUI[AppBrandSplashAd]", "onCreate, runtime is null", null);
            finish();
            return;
        }
        if (((c0) this.f70607f.f70473p) != null && (rVar = (c0Var = (c0) this.f70607f.f70473p).V) != null) {
            rVar.i();
            c0Var.V = null;
        }
        q qVar = new q(this, this.f70607f);
        this.f70610i = qVar;
        this.f70607f.f70490x = qVar;
        qVar.b();
        this.f70610i.setActionBarFullscreenMode(true);
        g11.b bVar = this.f70610i.f235071g;
        if (bVar != null) {
            bVar.f234985d.m(true);
        }
        g11.b bVar2 = this.f70610i.f235071g;
        if (bVar2 != null) {
            bVar2.a(true, h0.PageConfig);
        }
        g11.b bVar3 = this.f70610i.f235071g;
        if (bVar3 != null) {
            rd1.b bVar4 = bVar3.f234985d;
            bVar4.f344372o.setVisibility(0);
            bVar4.requestLayout();
        }
        this.f70610i.setTitle(getResources().getString(R.string.f46011j5));
        if (oj.C()) {
            this.f70610i.setBackgroundColor(-16777216);
            this.f70610i.setForegroundStyle(false);
        } else {
            this.f70610i.setBackgroundColor(-1);
            this.f70610i.setForegroundStyle(true);
        }
        this.f70610i.setBackButtonClickListener(new f(this));
        this.f70610i.setCloseButtonClickListener(new g(this));
        this.f70610i.setOptionButtonClickListener(new h(this));
        this.f70610i.setOnHideListener(new i(this));
        g11.j.c(this.f70610i);
        q qVar2 = this.f70610i;
        qVar2.getClass();
        if (x3.e()) {
            qVar2.setVisibility(0);
            qVar2.bringToFront();
        } else {
            x3.h(new g11.k(qVar2));
        }
        q qVar3 = this.f70610i;
        if (qVar3 != null && qVar3.getContentContainer() != null) {
            this.f70610i.getContentContainer().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.tencent.mm.plugin.appbrand.ad.ui.AppBrandAdUI$$a
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
                    int i36 = AppBrandAdUI.f70606n;
                    final AppBrandAdUI appBrandAdUI = this.f70612d;
                    appBrandAdUI.getClass();
                    Map map = g11.j.f235055a;
                    if ((i16 == i26 && i17 == i27 && i18 == i28 && i19 == i29) ? false : true) {
                        final int height = appBrandAdUI.f70610i.getContentContainer().getHeight();
                        final int width = appBrandAdUI.f70610i.getContentContainer().getWidth();
                        k6 k6Var = appBrandAdUI.f70607f;
                        if (k6Var != null) {
                            k6Var.f79171s2.d(new fc() { // from class: com.tencent.mm.plugin.appbrand.ad.ui.AppBrandAdUI$$b
                                @Override // com.tencent.mm.plugin.appbrand.fc
                                public final void a(com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var2, oh5.l lVar, String str) {
                                    AppBrandAdUI appBrandAdUI2 = appBrandAdUI;
                                    int i37 = width;
                                    int i38 = height;
                                    int i39 = AppBrandAdUI.f70606n;
                                    appBrandAdUI2.getClass();
                                    s sVar = new s();
                                    sVar.f70605i = "menu";
                                    sVar.x((c0) appBrandAdUI2.f70607f.f70473p, c0Var2, new int[]{i37, i38});
                                }
                            });
                        }
                    }
                }
            });
        }
        this.f70608g.addView(this.f70610i, new ViewGroup.LayoutParams(-1, -1));
        F6();
        this.f70611m.alive();
        this.f70607f.f79171s2.d(new j(this));
        overridePendingTransition(nc.f196245a, nc.f196246b);
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        c0 c0Var;
        r rVar;
        super.onDestroy();
        m2.j("MicroMsg.AppBrandAdUI[AppBrandSplashAd]", "onDestroy", null);
        IListener iListener = this.f70611m;
        if (iListener != null) {
            iListener.dead();
            this.f70611m = null;
        }
        e eVar = this.f70609h;
        if (eVar != null) {
            try {
                eVar.f70624b.t();
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandAdActionSheet", "hide exception = %s", e16);
            }
        }
        q qVar = this.f70610i;
        if (qVar != null) {
            if (x3.e()) {
                qVar.a(false, "menu", null);
            } else {
                x3.h(new g11.l(qVar, false, "menu", null));
            }
            if (this.f70610i.getParent() instanceof ViewGroup) {
                ((ViewGroup) this.f70610i.getParent()).removeView(this.f70610i);
            }
            this.f70610i = null;
        }
        k6 k6Var = this.f70607f;
        if (k6Var != null) {
            k6Var.f70490x = null;
            if (((c0) k6Var.f70473p) == null || (rVar = (c0Var = (c0) this.f70607f.f70473p).V) == null) {
                return;
            }
            rVar.i();
            c0Var.V = null;
        }
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.AppBrandAdUI[AppBrandSplashAd]", "onPause", null);
        e eVar = this.f70609h;
        if (eVar != null) {
            try {
                eVar.f70624b.t();
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandAdActionSheet", "hide exception = %s", e16);
            }
        }
        if (this.f70607f != null) {
            com.tencent.mm.plugin.appbrand.ad.jsapi.k kVar = new com.tencent.mm.plugin.appbrand.ad.jsapi.k();
            kVar.f70595i = "menu";
            kVar.x((c0) this.f70607f.f70473p);
        }
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.AppBrandAdUI[AppBrandSplashAd]", "onResume", null);
        if (this.f70607f != null) {
            m mVar = new m();
            mVar.f70599i = "menu";
            mVar.x((c0) this.f70607f.f70473p);
        }
    }
}
