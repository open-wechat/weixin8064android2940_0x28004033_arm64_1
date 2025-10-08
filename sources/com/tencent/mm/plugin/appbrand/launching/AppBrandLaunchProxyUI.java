package com.tencent.mm.plugin.appbrand.launching;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.modelappbrand.LaunchParamsOptional;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.weishi.AppBrandWeishiUIReadyEvent;
import com.tencent.mm.plugin.secdata.ui.MMSecDataFragmentActivity;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.oj;

@rg0.a2
@tw4.a(7)
/* loaded from: classes8.dex */
public final class AppBrandLaunchProxyUI extends MMSecDataFragmentActivity implements s35.k {

    /* renamed from: s */
    public static final /* synthetic */ int f79475s = 0;

    /* renamed from: i */
    public com.tencent.mm.plugin.appbrand.launching.precondition.y f79476i;

    /* renamed from: m */
    public View f79477m;

    /* renamed from: n */
    public final com.tencent.mm.sdk.platformtools.q3 f79478n = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: o */
    public final Runnable f79479o = new b0(this);

    /* renamed from: p */
    public int f79480p = 0;

    /* renamed from: q */
    public com.tencent.mm.ui.v9 f79481q = null;

    /* renamed from: r */
    public final IListener f79482r = new IListener<AppBrandWeishiUIReadyEvent>(this) { // from class: com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI.2
        public AnonymousClass2(androidx.lifecycle.y this) {
            super(this);
            this.__eventId = -1339599398;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            if (((AppBrandWeishiUIReadyEvent) iEvent) == null) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLaunchProxyUI", "[weishi] video play, close launch proxy ui", null);
            AppBrandLaunchProxyUI.this.finish();
            return false;
        }
    };

    /* renamed from: com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI$2 */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 extends IListener<AppBrandWeishiUIReadyEvent> {
        public AnonymousClass2(androidx.lifecycle.y this) {
            super(this);
            this.__eventId = -1339599398;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            if (((AppBrandWeishiUIReadyEvent) iEvent) == null) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLaunchProxyUI", "[weishi] video play, close launch proxy ui", null);
            AppBrandLaunchProxyUI.this.finish();
            return false;
        }
    }

    public static boolean V6(Context context, String str, String str2, String str3, int i16, int i17, AppBrandStatObject appBrandStatObject, AppBrandLaunchReferrer appBrandLaunchReferrer, LaunchParamsOptional launchParamsOptional) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) && com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return false;
        }
        return ((a) com.tencent.mm.plugin.appbrand.launching.precondition.x.f80161a).b(context, str, str2, str3, i16, i17, appBrandStatObject, appBrandLaunchReferrer, launchParamsOptional);
    }

    @Override // com.tencent.mm.plugin.mvvmbase.BaseMvvmFragmentActivity
    /* renamed from: S6 */
    public boolean getF143230h() {
        return false;
    }

    public final void T6(String str) {
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(hashCode());
        objArr[2] = Boolean.valueOf(isDestroyed() || isFinishing());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLaunchProxyUI", "onLifecycle:%s, instance:%d, finishing:%b", objArr);
    }

    public void U6() {
        T6("revealProgressLayoutImmediately");
        com.tencent.mm.plugin.appbrand.launching.precondition.y yVar = this.f79476i;
        if (yVar == null || !yVar.b() || isFinishing()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f79478n;
        Runnable runnable = this.f79479o;
        q3Var.removeCallbacks(runnable);
        q3Var.post(runnable);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (isFinishing()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (isFinishing() || isDestroyed()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandLaunchProxyUI", "AppBrandLaunchProxyUI finish() already finishing", null);
        } else {
            T6("finish");
            super.finish();
        }
    }

    @Override // s35.k
    public void h6(int i16) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        this.f79480p = i16;
        View view = this.f79477m;
        if (view == null || !(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) this.f79477m.getLayoutParams()).topMargin = i16;
        this.f79477m.requestLayout();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public void initActivityCloseAnimation() {
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public void initActivityOpenAnimation(Intent intent) {
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean isSupportNavigationSwipeBack() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.ui.v9 v9Var = this.f79481q;
        if (v9Var != null) {
            v9Var.mmOnActivityResult(i16, i17, intent);
        }
        this.f79481q = null;
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        setTheme(R.style.m2);
        super.onCreate(bundle);
        if (getIntent() == null) {
            finish();
            return;
        }
        T6("onCreate-start");
        if (com.tencent.mm.sdk.platformtools.c2.c(getIntent(), "extra_launch_use_default_color_as_background", false)) {
            View decorView = getWindow().getDecorView();
            Object obj = u3.j.f369215a;
            int iA = u3.f.a(this, R.color.jf);
            decorView.setBackgroundColor(iA);
            boolean z16 = Color.red(iA) > 200 && Color.blue(iA) > 200 && Color.green(iA) > 200;
            oj.g0(this);
            oj.f0(getWindow(), z16);
            getWindow().setNavigationBarColor(iA);
            oj.e0(getWindow(), z16);
            getWindow().setBackgroundDrawable(new ColorDrawable(iA));
        } else {
            try {
                if (getIntent().hasExtra("extra_from_activity_status_bar_color")) {
                    getWindow().setStatusBarColor(getIntent().getIntExtra("extra_from_activity_status_bar_color", 0));
                }
                if (getIntent().hasExtra("extra_from_activity_navigation_bar_color")) {
                    getWindow().setNavigationBarColor(getIntent().getIntExtra("extra_from_activity_navigation_bar_color", 0));
                }
                oj.g0(this);
                getWindow().setBackgroundDrawable(new ColorDrawable(0));
            } catch (Exception unused) {
            }
        }
        if (com.tencent.mm.sdk.platformtools.c2.c(getIntent(), "extra_add_wmpf_voip_window_flags", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WMPFVoip.WmpfVoipWindowFlags", "add, activity: " + this, null);
            Window window = getWindow();
            if (window != null) {
                window.addFlags(6815744);
            }
        }
        if (getSupportActionBar() != null) {
            getSupportActionBar().o();
        }
        this.f79476i = !getIntent().getBooleanExtra("extra_from_mm", true) ? new com.tencent.mm.plugin.appbrand.launching.precondition.r(this, false) : new com.tencent.mm.plugin.appbrand.launching.precondition.w(this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLaunchProxyUI", "onCreate, instance:%d, uiDelegate %s", Integer.valueOf(hashCode()), this.f79476i.getClass().getCanonicalName());
        this.f79476i.a(getIntent(), bundle);
        if (!isFinishing() && this.f79476i.b()) {
            this.f79478n.postDelayed(this.f79479o, 500L);
        }
        this.f79482r.alive();
        T6("onCreate-end");
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.AppBrandUI)).sd(this, qq1.a.MiniProgram);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        T6("onDestroy");
        this.f79478n.removeCallbacksAndMessages(null);
        com.tencent.mm.plugin.appbrand.launching.precondition.y yVar = this.f79476i;
        if (yVar != null) {
            yVar.onDestroy();
            if (this.f79476i.b()) {
                try {
                    ViewGroup viewGroup = (ViewGroup) findViewById(android.R.id.content);
                    viewGroup.setVisibility(4);
                    viewGroup.removeAllViews();
                } catch (NullPointerException unused) {
                }
            }
        }
        IListener iListener = this.f79482r;
        if (iListener != null) {
            iListener.dead();
        }
        ServiceConnection serviceConnection = l91.c.f296784h;
        if (serviceConnection != null) {
            try {
                unbindService(serviceConnection);
                l91.c.f296784h = null;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLaunchProxyUI", "onDestroy: unbindService", null);
            } catch (Exception unused2) {
            }
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        T6("onPause");
        com.tencent.mm.plugin.appbrand.launching.precondition.y yVar = this.f79476i;
        if (yVar != null) {
            yVar.onPause();
        } else {
            super.finish();
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        T6("onResume");
        com.tencent.mm.plugin.appbrand.launching.precondition.y yVar = this.f79476i;
        if (yVar != null) {
            yVar.onResume();
        } else {
            super.finish();
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        T6("onStart");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        T6("onStop");
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i16, Bundle bundle) {
        if (intent != null) {
            try {
                intent.putExtra("key_appbrand_source_android_task_id", getTaskId());
            } catch (Exception unused) {
            }
        }
        super.startActivityForResult(intent, i16, bundle);
    }
}
