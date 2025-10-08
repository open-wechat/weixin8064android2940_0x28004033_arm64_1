package com.tencent.mm.plugin.appbrand.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.mm.autogen.mmdata.rpt.AppBrandLegacyBizStruct;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.AppBrandUIEnterAnimationCompleteEvent;
import com.tencent.mm.plugin.appbrand.ui.privacy.manage.LuggagePrivacyManageUI;
import com.tencent.mm.plugin.appbrand.ui.recents.RecentsFolderActivityContext;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import java.util.Locale;

@rg0.a2
/* loaded from: classes8.dex */
public final class AppBrandLauncherUI extends MMActivity implements qc1.a {

    /* renamed from: m */
    public static int f84135m = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a07);

    /* renamed from: f */
    public boolean f84137f;

    /* renamed from: g */
    public RecentsFolderActivityContext f84138g;

    /* renamed from: i */
    public com.tencent.mm.plugin.appbrand.appusage.o2 f84140i;

    /* renamed from: e */
    public int f84136e = -1;

    /* renamed from: h */
    public boolean f84139h = false;

    /* renamed from: com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI$5 */
    /* loaded from: classes6.dex */
    class AnonymousClass5 extends IListener<AppBrandUIEnterAnimationCompleteEvent> {
        public AnonymousClass5(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 551436157;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            AppBrandLauncherUI appBrandLauncherUI = AppBrandLauncherUI.this;
            appBrandLauncherUI.finish();
            appBrandLauncherUI.overridePendingTransition(0, 0);
            return false;
        }
    }

    public static abstract class Fragment extends HellAndroidXFragment {

        /* renamed from: d */
        public final com.tencent.mm.sdk.platformtools.q3 f84143d = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

        /* renamed from: e */
        public int f84144e;

        /* renamed from: f */
        public String f84145f;

        /* renamed from: g */
        public View f84146g;

        public void N(Intent intent, int i16) {
        }

        public void O() {
        }

        public final void P(Runnable runnable) {
            if (runnable != null) {
                this.f84143d.post(runnable);
            }
        }

        public final void S(Runnable runnable) {
            FragmentActivity activity = getActivity();
            if (activity == null || activity.isDestroyed()) {
                return;
            }
            activity.runOnUiThread(runnable);
        }

        public void T(int i16) {
            this.f84144e = i16;
        }

        public abstract int getLayoutId();

        public abstract void initView();

        @Override // androidx.fragment.app.Fragment
        public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            if (getLayoutId() < 0) {
                this.f84146g = new FrameLayout(viewGroup.getContext());
            } else {
                this.f84146g = layoutInflater.inflate(getLayoutId(), (ViewGroup) null);
            }
            initView();
            return this.f84146g;
        }

        @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onDestroy() {
            super.onDestroy();
            this.f84143d.removeCallbacksAndMessages(null);
        }
    }

    static {
        int i16 = com.tencent.mm.plugin.appbrand.aa.f70570a;
    }

    @Override // qc1.a
    public void D3(boolean z16) {
        com.tencent.mm.plugin.appbrand.appusage.o2 o2Var;
        RecentsFolderActivityContext recentsFolderActivityContext = this.f84138g;
        if (recentsFolderActivityContext != null) {
            recentsFolderActivityContext.D3(z16);
        }
        if (!z16 || (o2Var = this.f84140i) == null) {
            return;
        }
        o2Var.f72127a[4] = "1";
    }

    public final Fragment K6() {
        androidx.fragment.app.Fragment fragmentFindFragmentById = super.getSupportFragmentManager().findFragmentById(android.R.id.content);
        if (fragmentFindFragmentById == null || !(fragmentFindFragmentById instanceof Fragment)) {
            return null;
        }
        return (Fragment) fragmentFindFragmentById;
    }

    public final void L6() {
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = 1112;
        try {
            ViewGroup viewGroup = this.mWrappingFrame;
            if (viewGroup != null) {
                viewGroup.setVisibility(4);
                tw4.f.c(this, null);
            }
        } catch (NullPointerException unused) {
        }
        overridePendingTransition(0, 0);
        j11.w0 w0Var = new j11.w0();
        vc1.e eVar = new vc1.e(1, null);
        w0Var.f275965i = eVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLauncherUI", "openFakeNativeRecommendUI, wechatNativeExtraData=%s", eVar.a());
        com.tencent.mm.sdk.platformtools.r4 r4VarM = com.tencent.mm.sdk.platformtools.r4.M("AppBrandLauncherUIForceEntryConfig");
        kotlin.jvm.internal.o.f(r4VarM, "getSingleMMKV(...)");
        String string = r4VarM.getString("KEY_FORCE_WE_USE_FAKE_NATIVE_APPID", null);
        if (string == null) {
            string = "wxb6d22f922f37b35a";
        }
        w0Var.f275950a = "wxb6d22f922f37b35a".equals(string) ? "gh_b489f391e008@app" : "gh_9bd4ec2ab601@app";
        w0Var.f275952b = string;
        com.tencent.mm.sdk.platformtools.r4 r4VarM2 = com.tencent.mm.sdk.platformtools.r4.M("AppBrandLauncherUIForceEntryConfig");
        kotlin.jvm.internal.o.f(r4VarM2, "getSingleMMKV(...)");
        w0Var.f275954c = r4VarM2.getBoolean("KEY_FORCE_FAKE_NATIVE_DEBUG", false) ? 1 : 0;
        w0Var.f275956d = 0;
        w0Var.f275967k = appBrandStatObject.f82713f;
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(com.tencent.mm.sdk.platformtools.a3.f181960a, w0Var);
        new IListener<AppBrandUIEnterAnimationCompleteEvent>(this) { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI.5
            public AnonymousClass5(androidx.lifecycle.y this) {
                super(this);
                this.__eventId = 551436157;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                AppBrandLauncherUI appBrandLauncherUI = AppBrandLauncherUI.this;
                appBrandLauncherUI.finish();
                appBrandLauncherUI.overridePendingTransition(0, 0);
                return false;
            }
        }.alive();
        this.f84139h = true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (isFinishing()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        this.f84136e = i16;
        if (i17 == -1 && i16 == 1) {
            String stringExtra = intent.getStringExtra("key_session_id");
            int intExtra = intent.getIntExtra("ftsbizscene", 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLauncherUI", "onActivityResult oreh report weAppSearchClickStream(13929) statSessionId:%s, StatKeyWordId:%s", stringExtra, vt0.l.f385984a);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13929, stringExtra, vt0.l.f385984a, 2, Integer.valueOf(intExtra));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        if (getIntent() == null) {
            finish();
            return;
        }
        if (!com.tencent.mm.plugin.appbrand.appusage.r0.d()) {
            finish();
            return;
        }
        getLifecycle().a(com.tencent.mm.plugin.appbrand.report.k0.f82815d.a(this));
        getIntent().getIntExtra("extra_enter_scene", -1);
        boolean booleanExtra = getIntent().getBooleanExtra("extra_show_recents_from_task_bar", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLauncherUI", "onCreate showRecentListTagOnTop:%b", Boolean.valueOf(booleanExtra));
        com.tencent.mm.sdk.platformtools.r4 r4VarM = com.tencent.mm.sdk.platformtools.r4.M("AppBrandLauncherUIForceEntryConfig");
        kotlin.jvm.internal.o.f(r4VarM, "getSingleMMKV(...)");
        if (r4VarM.getBoolean("KEY_FORCE_WE_USE_FAKE_NATIVE", false) && !booleanExtra) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLauncherUI", "onCreate isForceOpenWeUseFakeNative=TRUE", null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEntranceReportLogic", "reportEntranceClick", null);
            com.tencent.mm.plugin.appbrand.appusage.s0.a(3, 1, true);
            L6();
            return;
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarM2 = com.tencent.mm.sdk.platformtools.r4.M("AppBrandLauncherUIForceEntryConfig");
        kotlin.jvm.internal.o.f(r4VarM2, "getSingleMMKV(...)");
        boolean z16 = r4VarM2.getBoolean("KEY_FORCE_NATIVE_LAUNCHER", false);
        this.f84137f = getIntent().getBooleanExtra("extra_show_recommend", false);
        boolean z17 = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_RECOMMEND_DATA_STATE_INT_SYNC, 0)).intValue() == 1;
        boolean zIsAccessibilityEnabled = AccUtil.INSTANCE.isAccessibilityEnabled();
        setTitleBarDoubleClickListener(new e5(this));
        setMMTitle(getResources().getString(R.string.lc));
        setBackBtn(new f5(this), R.raw.actionbar_icon_dark_back);
        if (!((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            addIconOptionMenu(0, R.string.jzr, R.raw.actionbar_icon_dark_search, new h5(this), new j5(this));
        }
        addIconOptionMenu(1, R.string.jzq, R.raw.actionbar_icon_dark_more, new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI$$a
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) throws ClassNotFoundException {
                int i16 = AppBrandLauncherUI.f84135m;
                AppBrandLauncherUI appBrandLauncherUI = this.f84141d;
                appBrandLauncherUI.getClass();
                int i17 = LuggagePrivacyManageUI.f84714e;
                j45.o0.d(appBrandLauncherUI, new Intent(appBrandLauncherUI, (Class<?>) LuggagePrivacyManageUI.class), null);
                return true;
            }
        });
        int color = getContext().getResources().getColor(R.color.a07);
        f84135m = color;
        setActionbarColor(color);
        findViewById(android.R.id.content).setBackgroundColor(f84135m);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLauncherUI", "mShowRecommend:%b, recommendDataState:%b, isForceOpenNativeLauncherUI:%b, isAccessibilityEnabled:%b", Boolean.valueOf(this.f84137f), Boolean.valueOf(z17), Boolean.valueOf(z16), Boolean.valueOf(zIsAccessibilityEnabled));
        boolean z18 = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a().getInt(".sysmsg.UpdateWxaUserSwitchNotify.DiscoveryEntranceUseFake", 0) == 1;
        if ((this.f84137f || z18) && !z16 && !booleanExtra && !zIsAccessibilityEnabled) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEntranceReportLogic", "reportEntranceClick", null);
            com.tencent.mm.plugin.appbrand.appusage.s0.a(3, 1, true);
            L6();
            return;
        }
        androidx.lifecycle.o lifecycle = getLifecycle();
        RecentsFolderActivityContext recentsFolderActivityContext = new RecentsFolderActivityContext(this);
        this.f84138g = recentsFolderActivityContext;
        lifecycle.a(recentsFolderActivityContext);
        AppBrandLegacyBizStruct appBrandLegacyBizStruct = new AppBrandLegacyBizStruct();
        appBrandLegacyBizStruct.f52484d = appBrandLegacyBizStruct.b("Desc", String.format("AppBrandLauncherUI|showRecommend:%b|enableFakeNative:%b|isForceOpenNativeLauncherUI:%b|showRecentListTagOnTop:%b|isAccessibilityEnabled:%b", Boolean.valueOf(this.f84137f), Boolean.valueOf(z18), Boolean.valueOf(z16), Boolean.valueOf(booleanExtra), Boolean.valueOf(zIsAccessibilityEnabled)), true);
        appBrandLegacyBizStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEntranceReportLogic", "reportEntranceClick", null);
        com.tencent.mm.plugin.appbrand.appusage.s0.a(3, 2, true);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(465L, 0L, 1L, false);
        if (!((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WXA_SEARCH_INPUT_HINT_UPDATE_TIME_LONG_SYNC, null);
            long jLongValue = (objM == null || !(objM instanceof Long)) ? 0L : ((Long) objM).longValue();
            String language = Locale.getDefault().getLanguage();
            Object objM2 = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WXA_SEARCH_INPUT_HINT_LANG_STRING_SYNC, null);
            if (jCurrentTimeMillis - jLongValue >= 3600000 || objM2 == null || !objM2.equals(language)) {
                rg0.j1.n().f345592b.g(new ha1.e());
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandSearchLogic", "do not need to update search input hint, shouldShowSearchEntrance is false", null);
        }
        ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).da();
        if (com.tencent.mm.plugin.appbrand.appusage.q2.a()) {
            this.f84140i = new com.tencent.mm.plugin.appbrand.appusage.o2();
        }
        if (rg0.j1.a() && com.tencent.mm.plugin.appbrand.appusage.q2.a()) {
            com.tencent.mm.plugin.appbrand.appusage.q2.c(false, 0L);
            com.tencent.mm.plugin.appbrand.appusage.q2.b(false, 0L, 0L);
            com.tencent.mm.plugin.appbrand.appusage.p2 p2Var = com.tencent.mm.plugin.appbrand.appusage.p2.f72131a;
            p2Var.b((String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_NEW_XML_MSG_ID_STRING, ""), ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_NEW_XML_PUSH_TIME_LONG, 0L)).longValue(), 2, p2Var.a());
        }
        if (rg0.j1.a()) {
            if (com.tencent.mm.plugin.appbrand.appusage.r0.e()) {
                boolean z19 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                g0Var.c(14112, 1, "", 0L, 2, 1);
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_SHOW_NEW_BOOLEAN, Boolean.FALSE);
        }
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.AppBrandLauncherUI)).sd(this, qq1.a.MiniProgramList);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        getWindow().setSoftInputMode(3);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.plugin.appbrand.appusage.f2[] f2VarArr = com.tencent.mm.plugin.appbrand.appusage.f2.f72023d;
        com.tencent.mm.plugin.appbrand.appusage.o2 o2Var = this.f84140i;
        if (o2Var != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14113, o2Var.f72127a);
            this.f84140i = null;
        }
        try {
            ((ViewGroup) getContentView()).removeAllViews();
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        int i16 = this.f84136e;
        if (i16 > 0) {
            int i17 = i16 == 1 ? 7 : i16 == 2 ? 6 : i16 == 3 ? 9 : i16 == 4 ? 12 : 4;
            this.f84136e = 0;
            Fragment fragment = (Fragment) super.getSupportFragmentManager().findFragmentById(android.R.id.content);
            if (fragment != null) {
                fragment.T(i17);
            }
        }
        super.onResume();
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        mh4.l2.o();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (this.f84139h) {
            finish();
            overridePendingTransition(0, 0);
        }
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence charSequence) {
        setMMTitle(charSequence);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i16, Bundle bundle) throws ClassNotFoundException {
        super.startActivityForResult(intent, i16, bundle);
        Fragment fragmentK6 = K6();
        if (fragmentK6 != null) {
            fragmentK6.N(intent, i16);
        }
    }

    @Override // android.app.Activity
    public void setTitle(int i16) {
        setMMTitle(i16);
    }
}
