package com.tencent.mm.framework.app;

import a15.c0;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.kinda.framework.R;
import com.tencent.kinda.framework.animate.KindaAnimatorWatch;
import com.tencent.kinda.framework.app.MainFragment;
import com.tencent.kinda.framework.boot.KindaApp;
import com.tencent.kinda.framework.module.impl.KindaCacheServiceImpl;
import com.tencent.kinda.framework.widget.base.BaseFrActivity;
import com.tencent.kinda.framework.widget.base.BaseFragment;
import com.tencent.kinda.framework.widget.base.FrLifeController;
import com.tencent.kinda.framework.widget.base.IEventFragment;
import com.tencent.kinda.framework.widget.tools.ActivityController;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.kinda.framework.widget.tools.KindaBackContextObject;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.VoidBoolStringI32StringCallback;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.mm.autogen.events.KindaActivityPauseEvent;
import com.tencent.mm.autogen.events.KindaActivityStopEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.c2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.wallet_core.ui.r1;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tenpay.android.wechat.TenpaySecureEditText;
import iw1.d0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import mq4.h0;
import oa.b;
import od0.c;
import od0.f;
import oq4.l;
import oy1.e;
import p55.d;
import pb0.p3;
import qb0.f0;
import qo4.l1;
import sg4.i;
import tg4.k;
import tw4.a;
import v55.c1;
import v55.y;
import vr.b2;
import xc3.r;

@c2
@a(7)
@d(0)
/* loaded from: classes10.dex */
public class UIPageFragmentActivity extends BaseFrActivity implements IEventFragment, w3, i7 {

    /* renamed from: v */
    public static final /* synthetic */ int f64153v = 0;

    /* renamed from: f */
    public boolean f64155f;

    /* renamed from: g */
    public FrLifeController f64156g;

    /* renamed from: n */
    public boolean f64160n;

    /* renamed from: o */
    public boolean f64161o;

    /* renamed from: p */
    public z3 f64162p;

    /* renamed from: e */
    public boolean f64154e = true;

    /* renamed from: h */
    public VoidBoolStringI32StringCallback f64157h = null;

    /* renamed from: i */
    public VoidCallback f64158i = null;

    /* renamed from: m */
    public final KindaCacheServiceImpl f64159m = new KindaCacheServiceImpl();

    /* renamed from: q */
    public int f64163q = 0;

    /* renamed from: r */
    public boolean f64164r = false;

    /* renamed from: s */
    public final AtomicInteger f64165s = new AtomicInteger(5);

    /* renamed from: t */
    public final HashMap f64166t = new HashMap();

    /* renamed from: u */
    public boolean f64167u = false;

    public void K6(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        BaseFragment baseFragmentResolveFragment = ActivityController.resolveFragment(bundle);
        if (baseFragmentResolveFragment instanceof MainFragment) {
            this.f64154e = false;
        }
        if (baseFragmentResolveFragment == null) {
            super.onBackPressed();
            return;
        }
        boolean z16 = bundle.getBoolean(ConstantsKinda.INTENT_WEBVIEW, false);
        boolean z17 = bundle.getBoolean(ConstantsKinda.INTENT_TINYAPP, false);
        if (bundle.getBoolean(ConstantsKinda.INTENT_LITEAPP, false) && (baseFragmentResolveFragment instanceof MainFragment)) {
            KindaAnimatorWatch.didViewCreated(baseFragmentResolveFragment.hashCode());
            this.f64156g.startLiteAppUIPage(bundle, (MainFragment) baseFragmentResolveFragment);
        } else if (z16 && (baseFragmentResolveFragment instanceof MainFragment)) {
            KindaAnimatorWatch.didViewCreated(baseFragmentResolveFragment.hashCode());
            this.f64156g.startWebViewUIPage(bundle, (MainFragment) baseFragmentResolveFragment);
        } else {
            if (!z17 || !(baseFragmentResolveFragment instanceof MainFragment)) {
                this.f64156g.addFragment(baseFragmentResolveFragment);
                return;
            }
            KindaAnimatorWatch.didViewCreated(baseFragmentResolveFragment.hashCode());
            this.f64156g.startTinyAppUIPage(bundle, (MainFragment) baseFragmentResolveFragment);
        }
    }

    public boolean L6() {
        FrLifeController frLifeController = this.f64156g;
        if (frLifeController == null) {
            m2.j("MicroMsg.UIPageFragmentActivity", "shouldFinish, controller is null!", null);
        } else {
            m2.j("MicroMsg.UIPageFragmentActivity", "shouldFinish, fragment size: ", Integer.valueOf(frLifeController.getFragmentListSize()));
        }
        FrLifeController frLifeController2 = this.f64156g;
        return frLifeController2 != null && frLifeController2.getFragmentListSize() == 0;
    }

    @Override // com.tencent.kinda.framework.widget.base.IEventFragment
    public boolean addFragment(BaseFragment baseFragment) {
        m2.j("MicroMsg.UIPageFragmentActivity", "addFragment: " + baseFragment, null);
        if (baseFragment instanceof MainFragment) {
            this.f64154e = false;
        }
        return this.f64156g.addFragment(baseFragment);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean convertActivityFromTranslucent() {
        return false;
    }

    @Override // com.tencent.kinda.framework.widget.base.BaseFrActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        m2.o("MicroMsg.UIPageFragmentActivity", "[finish] %s, onlyModal:%s \uff0cstack: ", this, Boolean.valueOf(this.f64154e));
        if (this.f64154e) {
            super.overridePendingTransition(0, 0);
            return;
        }
        int intExtra = getIntent().getIntExtra(ConstantsKinda.INTENT_EXIT_ANIMATION, -1);
        if (intExtra != -1) {
            overridePendingTransition(0, intExtra);
        }
    }

    @Override // com.tencent.kinda.framework.widget.base.IEventFragment
    public void fixOnResume(BaseFragment baseFragment) {
        FrLifeController frLifeController = this.f64156g;
        if (frLifeController != null) {
            frLifeController.fixOnResume(baseFragment);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.main_fragment_activity_layout;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (this.f64167u && str != null && str.equals(b.LOCATION)) {
            return null;
        }
        return super.getSystemService(str);
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        boolean z17;
        boolean z18;
        List<Fragment> fragmentList = this.f64156g.getFragmentList();
        ListIterator<Fragment> listIterator = fragmentList.listIterator(fragmentList.size());
        if (i16 > 0 && this.f64163q <= 0) {
            this.f64163q = i16;
            m2.j("MicroMsg.UIPageFragmentActivity", "show keyboard %s", Integer.valueOf(i16));
            z17 = true;
            z18 = true;
        } else if (i16 > 0 || this.f64163q <= 0) {
            z17 = false;
            z18 = true;
        } else {
            this.f64163q = i16;
            m2.j("MicroMsg.UIPageFragmentActivity", "hide keyboard %s", Integer.valueOf(i16));
            z18 = false;
            z17 = true;
        }
        if (z17) {
            while (listIterator.hasPrevious()) {
                BaseFragment baseFragment = (BaseFragment) listIterator.previous();
                if (baseFragment instanceof BaseFragment) {
                    if (z18) {
                        baseFragment.onKeyboardShow(true, is4.a.c(getContext(), i16));
                    } else {
                        baseFragment.onKeyboardShow(false, is4.a.c(getContext(), i16));
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        Boolean bool;
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.UIPageFragmentActivity", "onActivityResult requestCode: " + i16 + ", resultCode: " + i17 + ", data: " + intent, null);
        boolean z16 = false;
        if (i16 != 4 || intent == null) {
            FrLifeController frLifeController = this.f64156g;
            if (frLifeController != null && frLifeController.processCallback(i16) && L6()) {
                finish();
                return;
            }
        } else {
            int intExtra = intent.getIntExtra("err_code", 0);
            int intExtra2 = intent.getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            int intExtra3 = intent.getIntExtra("countFace", 0);
            long longExtra = intent.getLongExtra("totalTime", 0L);
            int intExtra4 = intent.getIntExtra("err_type", 6);
            m2.j("MicroMsg.UIPageFragmentActivity", "errCode\uff1a " + intExtra, null);
            m2.j("MicroMsg.UIPageFragmentActivity", "scene\uff1a " + intExtra2, null);
            m2.j("MicroMsg.UIPageFragmentActivity", "countFace\uff1a " + intExtra3, null);
            m2.j("MicroMsg.UIPageFragmentActivity", "totalTime\uff1a " + longExtra, null);
            m2.j("MicroMsg.UIPageFragmentActivity", "errorType\uff1a " + intExtra4, null);
            boolean zNa = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_face_check_cross_switch, false);
            boolean z17 = c1.f378898a.i(y.RepairerConfig_Pay_FaceCheckCross_Int, 0) == 1;
            m2.j("MicroMsg.UIPageFragmentActivity", "isOpenFaceCrossSwitch: %s, %s", Boolean.valueOf(zNa), Boolean.valueOf(z17));
            if (z17) {
                zNa = true;
            }
            if (zNa) {
                attachOnlyActivity();
            }
            if (i17 == -1) {
                m2.j("MicroMsg.UIPageFragmentActivity", "resultCode\uff1aRESULT_OK", null);
                if (this.f64157h != null && intent.getExtras() != null) {
                    this.f64157h.call(false, intent.getExtras().getString("token"), intExtra, "");
                    this.f64157h = null;
                }
            } else {
                if (this.f64157h != null && intent.getExtras() != null) {
                    String string = intent.getExtras().getString("click_other_verify_btn");
                    if (!x8.K0(string) && string.equalsIgnoreCase("yes")) {
                        z16 = true;
                    }
                    m2.j("MicroMsg.UIPageFragmentActivity", "isClickOtherVerify: %s", string);
                    if (z16) {
                        m2.j("MicroMsg.UIPageFragmentActivity", "check face failed, click other verify", null);
                        this.f64157h.call(true, "", intExtra, "");
                        this.f64157h = null;
                    }
                }
                if (i17 == 0) {
                    m2.j("MicroMsg.UIPageFragmentActivity", "resultCode\uff1aRESULT_CANCELED", null);
                    VoidCallback voidCallback = this.f64158i;
                    if (voidCallback != null) {
                        voidCallback.call();
                        this.f64158i = null;
                    }
                }
            }
            z16 = true;
        }
        FrLifeController frLifeController2 = this.f64156g;
        if (frLifeController2 != null && frLifeController2.getFragmentListSize() <= 0) {
            finish();
            return;
        }
        if (z16) {
            return;
        }
        f fVar = (f) this.f64166t.get(Integer.valueOf(i16));
        if (fVar != null) {
            fVar.handle(i17, intent);
            bool = Boolean.TRUE;
        } else {
            bool = Boolean.FALSE;
        }
        bool.booleanValue();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m2.j("MicroMsg.UIPageFragmentActivity", "onBackPressed", null);
        if (this.f64156g.getCurrent().onBackPressed()) {
            return;
        }
        popFragment(null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        boolean zNa = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_android_foldscreent_event_backup_context_switch, false);
        boolean z16 = oj.A() || oj.Q();
        m2.j("FixKindaContext", "[onConfigurationChanged] isallow: " + zNa + "isPadOrFoldableDevice: " + z16, null);
        if (zNa && z16) {
            m2.j("FixKindaContext", "backup context.", null);
            KindaContext.backupStack();
            Iterator<KindaBackContextObject> it = KindaContext.getBackupContextStack().iterator();
            while (it.hasNext()) {
                WeakReference<Context> context = it.next().getContext();
                m2.j("FixKindaContext", "backup context" + (context.get() instanceof Activity ? ((Activity) context.get()).getComponentName().getClassName() : ""), null);
            }
        }
    }

    @Override // com.tencent.kinda.framework.widget.base.BaseFrActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean zC = false;
        this.f64160n = getIntent().getBooleanExtra(ConstantsKinda.CHEEK_WALLET_LOCK, false);
        g0.INSTANCE.y(782, 37);
        this.f64161o = oj.C();
        m2.j("MicroMsg.UIPageFragmentActivity", "[onCreate] fragment\uff1a%s\uff0cisDarkMode:%s", this, Boolean.valueOf(oj.C()));
        this.f64156g = new FrLifeController(this);
        this.f64155f = getIntent().getBooleanExtra("key_support_swipe_back", true);
        l1.f(this);
        super.onCreate(bundle);
        if (bundle != null) {
            boolean z16 = bundle.getBoolean("pageHasRestored", false);
            boolean zKa = ((p3) ((f0) n0.c(f0.class))).Ka(z16, "1", "kinda");
            m2.j("MicroMsg.UIPageFragmentActivity", "[onCreate] is restore status\uff1f: %s\uff0cneedFinish\uff1f\uff1a%s", Boolean.valueOf(z16), Boolean.valueOf(zKa));
            if (zKa) {
                Map map = h0.f306266a;
                AppCompatActivity context = getContext();
                if (context == null) {
                    m2.e("MicroMsg.WxPayUtil", "[jumpToLaunchUI] context is null", null);
                } else {
                    Intent intent = new Intent();
                    intent.addFlags(67108864);
                    intent.addFlags(536870912);
                    intent.putExtra("preferred_tab", 0);
                    l.u(context, "com.tencent.mm.ui.LauncherUI", intent, null);
                }
                finish();
                return;
            }
        }
        getWindow().getDecorView().setSystemUiVisibility(1280);
        hideTitleView();
        getController().H0(0);
        if (getWindow() != null && Build.VERSION.SDK_INT >= 28) {
            getWindow().setNavigationBarDividerColor(0);
        }
        if (this.f64159m != null) {
            m2.j("MicroMsg.UIPageFragmentActivity", "force kindaShowingDialog is false", null);
            this.f64159m.setBool("kindaShowingDialog", false, 0L);
        }
        if (this.f64160n) {
            m2.j("MicroMsg.UIPageFragmentActivity", "need check lock", null);
            zC = ((i) ((k) n0.c(k.class))).aa().c(this, null);
        }
        if (!zC) {
            m2.j("MicroMsg.UIPageFragmentActivity", "not show lock", null);
            K6(getIntent().getBundleExtra(ConstantsKinda.INTENT_BUNDLE));
        }
        setTenpayKBStateCallBackListener(new c(this));
        z3 z3Var = new z3(getContext());
        this.f64162p = z3Var;
        z3Var.f197543b = this;
    }

    @Override // com.tencent.kinda.framework.widget.base.BaseFrActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.UIPageFragmentActivity", "[onDestroy] %s", this);
        this.f64156g.onActivityDestroy();
        g0.INSTANCE.y(782, 44);
        r.INSTANCE.la(false);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        m2.j("MicroMsg.UIPageFragmentActivity", "onNewIntent", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        m2.j("MicroMsg.UIPageFragmentActivity", "onPause", null);
        super.onPause();
        g0.INSTANCE.y(782, 42);
        new KindaActivityPauseEvent().e();
        z3 z3Var = this.f64162p;
        if (z3Var != null) {
            z3Var.d();
        }
        ((c0) ((b2) n0.c(b2.class))).fa(getContext(), this);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        boolean z16 = bundle.getBoolean("key_dark_mode_state");
        boolean zNa = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_kinda_darkmode_change_adaptation, true);
        m2.j("MicroMsg.UIPageFragmentActivity", "onRestoreInstanceState\uff0clastDarkMode:%s  nowDarkMode:%s,svgconfig:%s", Boolean.valueOf(z16), Boolean.valueOf(oj.C()), Boolean.valueOf(zNa));
        if (zNa && (z16 ^ oj.C())) {
            finish();
        }
        super.onRestoreInstanceState(bundle);
    }

    @Override // com.tencent.kinda.framework.widget.base.BaseFrActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        m2.j("MicroMsg.UIPageFragmentActivity", "onResume", null);
        super.onResume();
        g0.INSTANCE.y(782, 40);
        FrLifeController frLifeController = this.f64156g;
        if (frLifeController != null && frLifeController.processCallback(3) && L6()) {
            finish();
        } else {
            TenpaySecureEditText.setSalt(r1.D());
        }
        z3 z3Var = this.f64162p;
        if (z3Var != null) {
            z3Var.e();
        }
        this.f64156g.setTinyCallbackTag(true);
        ((c0) ((b2) n0.c(b2.class))).aa(getContext(), this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("key_dark_mode_state", this.f64161o);
        bundle.putBoolean("pageHasRestored", true);
        m2.j("MicroMsg.UIPageFragmentActivity", "[onSaveInstanceState] isDarkMode:%s", Boolean.valueOf(this.f64161o));
        super.onSaveInstanceState(bundle);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        m2.j("MicroMsg.UIPageFragmentActivity", "onStop", null);
        super.onStop();
        new KindaActivityStopEvent().e();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, y45.o2
    public void onSwipe(float f16) {
        m2.j("MicroMsg.UIPageFragmentActivity", "onSwipe %s", Float.valueOf(f16));
        super.onSwipe(f16);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        if (this.f64155f) {
            super.onSwipeBack();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        z3 z3Var = this.f64162p;
        if (z3Var == null || !z16) {
            return;
        }
        z3Var.e();
    }

    @Override // com.tencent.kinda.framework.widget.base.IEventFragment
    public boolean popFragment(BaseFragment baseFragment) {
        if (this.f64156g.popFragment(baseFragment)) {
            m2.j("MicroMsg.UIPageFragmentActivity", "popFragment, There is still Fragment, and UIPageFragmentActivity hold.", null);
            return true;
        }
        m2.j("MicroMsg.UIPageFragmentActivity", "popFragment, finish the UIPageFragmentActivity.", null);
        finish();
        return false;
    }

    @Override // com.tencent.kinda.framework.widget.base.IEventFragment
    public boolean removeModal(BaseFragment baseFragment) {
        if (this.f64156g.removeModal(baseFragment)) {
            m2.j("MicroMsg.UIPageFragmentActivity", "removeModal, There is still Fragment, and UIPageFragmentActivity hold.", null);
            return true;
        }
        Boolean boolValueOf = Boolean.valueOf(this.f64156g.hasOpenH5OrTinyApp());
        KindaCacheServiceImpl kindaCacheServiceImpl = this.f64159m;
        m2.j("MicroMsg.UIPageFragmentActivity", "removeModal, hasOpenH5OrTinyApp: %b, kindaShowingDialog: %b", boolValueOf, Boolean.valueOf(kindaCacheServiceImpl.getBool("kindaShowingDialog")));
        if (this.f64156g.hasOpenH5OrTinyApp() || kindaCacheServiceImpl.getBool("kindaShowingDialog")) {
            return false;
        }
        m2.j("MicroMsg.UIPageFragmentActivity", "removeModal, finish the UIPageFragmentActivity.", null);
        finish();
        return false;
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        m2.j("MicroMsg.UIPageFragmentActivity", "onScreenShot", null);
        KindaApp.appKinda().takeScreenshot();
    }

    @Override // com.tencent.kinda.framework.widget.base.BaseFrActivity
    public BaseFragment topShowFragment() {
        FrLifeController frLifeController = this.f64156g;
        if (frLifeController == null) {
            return null;
        }
        return BaseFrActivity.topShowFragmentOf(frLifeController.getFragmentList());
    }
}
