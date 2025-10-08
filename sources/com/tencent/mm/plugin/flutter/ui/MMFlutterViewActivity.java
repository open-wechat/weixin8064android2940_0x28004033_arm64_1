package com.tencent.mm.plugin.flutter.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.b;
import bd0.b1;
import bd0.r0;
import com.tencent.mm.R;
import com.tencent.mm.flutter.ui.FlutterPageInfo;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.flutter.ui.FlutterViewEngine;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.component.UIComponentActivity;
import com.tencent.mm.ui.nc;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import di5.l;
import fw4.c;
import gc.x;
import io.flutter.Log;
import io.flutter.embedding.android.FlutterView;
import io.flutter.embedding.engine.FlutterEngineCache;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import md0.u;
import mr2.f;
import mr2.i;
import mr2.j;
import mr2.k;
import mr2.m;
import oh5.g;
import oh5.h;
import oh5.n;
import rd5.t0;
import tw4.a;

@a(32)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/flutter/ui/MMFlutterViewActivity;", "Lcom/tencent/mm/ui/vas/VASActivity;", "Lbd0/r0;", "", "Lbd0/b1;", "Lgc/x;", "<init>", "()V", "flutter-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class MMFlutterViewActivity extends VASActivity implements r0, b1, x {

    /* renamed from: g */
    public FlutterViewEngine f129112g;

    /* renamed from: h */
    public FlutterPageStyle f129113h;

    /* renamed from: m */
    public FlutterPageInfo f129115m;

    /* renamed from: n */
    public boolean f129116n;

    /* renamed from: o */
    public boolean f129117o;

    /* renamed from: p */
    public boolean f129118p;

    /* renamed from: r */
    public GestureDetector f129120r;

    /* renamed from: s */
    public long f129121s;

    /* renamed from: t */
    public long f129122t;

    /* renamed from: u */
    public vq2.a f129123u;

    /* renamed from: e */
    public final String f129110e = "MicroMsg.MMFlutterViewActivity@" + hashCode();

    /* renamed from: f */
    public final g f129111f = h.a(new j(this));

    /* renamed from: i */
    public final g f129114i = h.a(new i(this));

    /* renamed from: q */
    public boolean f129119q = true;

    @Override // bd0.r0
    public void L5(boolean z16) {
        if (isSupportNavigationSwipeBack()) {
            this.f129119q = z16;
            SwipeBackLayout swipeBackLayout = getSwipeBackLayout();
            if (swipeBackLayout != null) {
                swipeBackLayout.setEnableGesture(z16);
            }
        }
    }

    public FrameLayout L6() {
        return (FrameLayout) ((n) this.f129111f).getValue();
    }

    @Override // bd0.r0
    public u M1() {
        fw4.a activityAnimLifecycle = getActivityAnimLifecycle();
        mr2.h hVar = activityAnimLifecycle instanceof mr2.h ? (mr2.h) activityAnimLifecycle : null;
        if (hVar != null) {
            return (f) ((n) hVar.f306330f).getValue();
        }
        return null;
    }

    public boolean M6() {
        return false;
    }

    public final void N6() {
        FlutterViewEngine flutterViewEngine;
        FlutterRenderer attachedRenderer;
        FlutterViewEngine flutterViewEngine2 = this.f129112g;
        boolean z16 = false;
        if (flutterViewEngine2 != null) {
            FlutterView flutterView = flutterViewEngine2.f64140o;
            if ((flutterView == null || (attachedRenderer = flutterView.getAttachedRenderer()) == null || !attachedRenderer.isDisplayingFlutterUi()) ? false : true) {
                z16 = true;
            }
        }
        if (!z16 || (flutterViewEngine = this.f129112g) == null) {
            return;
        }
        flutterViewEngine.j();
    }

    public ViewGroup O2() {
        return L6();
    }

    public final void O6() {
        if (!this.f129117o) {
            m2.j(this.f129110e, "switchToSurfaceView not resumed", null);
            FlutterPageStyle flutterPageStyle = this.f129113h;
            this.f129118p = (flutterPageStyle == null || flutterPageStyle.f64129p) ? false : true;
            return;
        }
        FlutterViewEngine flutterViewEngine = this.f129112g;
        if (flutterViewEngine != null) {
            FlutterView flutterView = flutterViewEngine.f64140o;
            if (flutterView != null) {
                flutterView.setEnableSwitchSurface(true);
            }
            flutterViewEngine.k();
        }
    }

    public final void P6() {
        this.f129118p = false;
        FlutterViewEngine flutterViewEngine = this.f129112g;
        if (flutterViewEngine != null) {
            flutterViewEngine.j();
        }
    }

    @Override // bd0.r0
    public FlutterPageStyle R3() {
        FlutterPageStyle flutterPageStyle = this.f129113h;
        o.d(flutterPageStyle);
        return flutterPageStyle;
    }

    public void Y3(b1 host) {
        o.g(host, "host");
        FlutterViewEngine flutterViewEngine = this.f129112g;
        if (flutterViewEngine != null) {
            flutterViewEngine.onDestroy();
        }
        this.f129112g = null;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean convertActivityFromTranslucent() {
        FlutterPageStyle flutterPageStyle = this.f129113h;
        return flutterPageStyle != null && flutterPageStyle.f64120d == 0;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity
    public c createVASAnimLifecycle() {
        return new mr2.h();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        GestureDetector gestureDetector = this.f129120r;
        if (gestureDetector == null) {
            o.o("gestureDetector");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(ev5);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/flutter/ui/MMFlutterViewActivity", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/flutter/ui/MMFlutterViewActivity", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        if ((ev5.getAction() == 0) && this.f129121s == 0) {
            this.f129121s = System.currentTimeMillis();
        }
        return super.dispatchTouchEvent(ev5);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        int i16;
        super.finish();
        FlutterPageStyle flutterPageStyle = this.f129113h;
        if (flutterPageStyle != null) {
            o.d(flutterPageStyle);
            if (flutterPageStyle.f64120d == 1 || (i16 = flutterPageStyle.f64121e) == -1) {
                overridePendingTransition(-1, -1);
            } else if (i16 == 1) {
                overridePendingTransition(-1, R.anim.dd);
            }
        }
        FlutterViewEngine flutterViewEngine = this.f129112g;
        if (flutterViewEngine != null) {
            flutterViewEngine.b();
        }
    }

    @Override // bd0.r0
    public AppCompatActivity getActivity() {
        return this;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean isSupportNavigationSwipeBack() {
        FlutterPageStyle flutterPageStyle = (FlutterPageStyle) ((n) this.f129114i).getValue();
        return flutterPageStyle != null && flutterPageStyle.f64120d == 0;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean needResetStatusBarColorOnActivityCreate() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean noActionBar() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        FlutterViewEngine flutterViewEngine = this.f129112g;
        if (flutterViewEngine != null && flutterViewEngine.f64138m != null && flutterViewEngine.f64140o != null) {
            flutterViewEngine.f64136h.getActivityControlSurface().onActivityResult(i16, i17, intent);
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m2.j(this.f129110e, "onBackPressed", null);
        Iterator it = UIComponentActivity.activeUIComponents$default(this, false, 1, null).iterator();
        while (it.hasNext()) {
            if (((UIComponent) it.next()).onBackPressed()) {
                return;
            }
        }
        FlutterViewEngine flutterViewEngine = this.f129112g;
        if (flutterViewEngine != null) {
            flutterViewEngine.f64136h.getNavigationChannel().popRoute();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        l lVar;
        o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        vq2.a aVar = this.f129123u;
        if (aVar == null || (lVar = aVar.f385501a) == null) {
            return;
        }
        lVar.invoke(newConfig);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        FlutterPageStyle flutterPageStyle;
        int i16;
        String str2 = this.f129110e;
        m2.j(str2, "onCreate", null);
        this.f129115m = (FlutterPageInfo) getIntent().getParcelableExtra("page_info");
        this.f129113h = (FlutterPageStyle) ((n) this.f129114i).getValue();
        FlutterEngineCache flutterEngineCache = FlutterEngineCache.getInstance();
        FlutterPageInfo flutterPageInfo = this.f129115m;
        if (flutterPageInfo == null || (str = flutterPageInfo.f64116d) == null) {
            str = "";
        }
        if (flutterEngineCache.get(str) == null) {
            StringBuilder sb6 = new StringBuilder("launch with cached engine id ");
            FlutterPageInfo flutterPageInfo2 = this.f129115m;
            sb6.append(flutterPageInfo2 != null ? flutterPageInfo2.f64116d : null);
            sb6.append(", but it has been destroyed");
            m2.e(str2, sb6.toString(), null);
            super.onCreate(bundle);
            finish();
            return;
        }
        if (!M6() && (flutterPageStyle = this.f129113h) != null) {
            if (flutterPageStyle.f64123g) {
                overridePendingTransition(nc.f196245a, nc.f196246b);
            }
            if (flutterPageStyle.f64120d == 1 || (i16 = flutterPageStyle.f64121e) == -1) {
                overridePendingTransition(-1, -1);
            } else if (i16 == 1) {
                overridePendingTransition(R.anim.df, R.anim.q);
            }
        }
        super.onCreate(bundle);
        FlutterViewEngine flutterViewEngine = new FlutterViewEngine(this);
        this.f129112g = flutterViewEngine;
        flutterViewEngine.g();
        getWindow().getDecorView().setSystemUiVisibility(1280);
        getWindow().setStatusBarColor(0);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setNavigationBarColor(0);
        b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.w(new ColorDrawable(0));
            supportActionBar.o();
        }
        FlutterPageStyle flutterPageStyle2 = this.f129113h;
        if ((flutterPageStyle2 != null ? flutterPageStyle2.f64126m : null) != null) {
            Integer num = flutterPageStyle2 != null ? flutterPageStyle2.f64126m : null;
            o.d(num);
            int iIntValue = num.intValue();
            if (eo.h.c(21)) {
                getWindow().setNavigationBarColor(iIntValue);
            }
        } else {
            int color = getResources().getColor(R.color.a);
            if (eo.h.c(21)) {
                getWindow().setNavigationBarColor(color);
            }
            boolean z16 = !oj.E(getResources());
            if (eo.h.c(30)) {
                if (z16) {
                    WindowInsetsController windowInsetsController = getWindow().getDecorView().getWindowInsetsController();
                    if (windowInsetsController != null) {
                        windowInsetsController.setSystemBarsAppearance(16, 16);
                    }
                } else {
                    WindowInsetsController windowInsetsController2 = getWindow().getDecorView().getWindowInsetsController();
                    if (windowInsetsController2 != null) {
                        windowInsetsController2.setSystemBarsAppearance(0, 16);
                    }
                }
            }
            boolean z17 = !oj.E(getResources());
            if (eo.h.c(30)) {
                if (z17) {
                    WindowInsetsController windowInsetsController3 = getWindow().getDecorView().getWindowInsetsController();
                    if (windowInsetsController3 != null) {
                        windowInsetsController3.setSystemBarsAppearance(8, 8);
                    }
                } else {
                    WindowInsetsController windowInsetsController4 = getWindow().getDecorView().getWindowInsetsController();
                    if (windowInsetsController4 != null) {
                        windowInsetsController4.setSystemBarsAppearance(0, 8);
                    }
                }
            } else if (eo.h.c(21)) {
                if (z17) {
                    getWindow().clearFlags(67108864);
                    getWindow().addFlags(Integer.MIN_VALUE);
                    getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() | 8192);
                } else {
                    getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() & (-8193));
                }
            }
        }
        SwipeBackLayout swipeBackLayout = getSwipeBackLayout();
        if (swipeBackLayout != null) {
            swipeBackLayout.setDragListener(new k(this));
        }
        this.f129120r = new GestureDetector(this, new mr2.l(this));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j(this.f129110e, "onDestroy", null);
        super.onDestroy();
        this.f129112g = null;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        this.f129117o = false;
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        FlutterViewEngine flutterViewEngine = this.f129112g;
        if (flutterViewEngine != null && flutterViewEngine.f64138m != null && flutterViewEngine.f64140o != null) {
            flutterViewEngine.f64136h.getActivityControlSurface().onRequestPermissionsResult(i16, permissions, grantResults);
        }
        super.onRequestPermissionsResult(i16, permissions, grantResults);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SwipeBackLayout swipeBackLayout;
        this.f129116n = true;
        super.onResume();
        if (isSupportNavigationSwipeBack() && !this.f129119q && (swipeBackLayout = getSwipeBackLayout()) != null) {
            swipeBackLayout.setEnableGesture(this.f129119q);
        }
        this.f129116n = false;
        this.f129117o = true;
        ((t0) t0.f344539d).B(new m(this));
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, y45.o2
    public void onSwipe(float f16) {
        super.onSwipe(f16);
        if (this.f129116n) {
            return;
        }
        if (!(f16 == 1.0f)) {
            FlutterViewEngine flutterViewEngine = this.f129112g;
            if (flutterViewEngine != null) {
                flutterViewEngine.i();
                return;
            }
            return;
        }
        FlutterViewEngine flutterViewEngine2 = this.f129112g;
        if (flutterViewEngine2 == null || flutterViewEngine2.f64146u) {
            return;
        }
        Log.i(flutterViewEngine2.D, "do pauseRendering");
        flutterViewEngine2.f64136h.getRenderer().pauseScheduleFrame();
        flutterViewEngine2.f64146u = true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onUserLeaveHint() {
        FlutterViewEngine flutterViewEngine = this.f129112g;
        if (flutterViewEngine != null && flutterViewEngine.f64138m != null && flutterViewEngine.f64140o != null) {
            flutterViewEngine.f64136h.getActivityControlSurface().onUserLeaveHint();
        }
        super.onUserLeaveHint();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity
    public void onVASBackPressedDispatcherCallback() {
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public View provideCustomActivityContentView() {
        return L6();
    }

    @Override // bd0.r0
    public FlutterPageInfo z5() {
        FlutterPageInfo flutterPageInfo = this.f129115m;
        o.d(flutterPageInfo);
        return flutterPageInfo;
    }
}
