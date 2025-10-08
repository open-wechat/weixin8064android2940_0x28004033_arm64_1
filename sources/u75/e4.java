package u75;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.flutter.ui.FlutterPageInfo;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.flutter.ui.FlutterViewEngine;
import com.tencent.mm.plugin.voip.ui.VideoActivity;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import dz0.w6;
import io.flutter.embedding.engine.FlutterEngineCache;
import java.util.HashSet;

/* loaded from: classes12.dex */
public final class e4 implements zc4.a, bd0.r0, bd0.b1 {

    /* renamed from: d, reason: collision with root package name */
    public final VideoActivity f370930d;

    /* renamed from: e, reason: collision with root package name */
    public final String f370931e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f370932f;

    /* renamed from: g, reason: collision with root package name */
    public FlutterViewEngine f370933g;

    /* renamed from: h, reason: collision with root package name */
    public FlutterPageStyle f370934h;

    /* renamed from: i, reason: collision with root package name */
    public FlutterPageInfo f370935i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f370936m;

    public e4(VideoActivity videoActivity) {
        kotlin.jvm.internal.o.g(videoActivity, "videoActivity");
        this.f370930d = videoActivity;
        this.f370931e = "MicroMsg.ILinkVoipVideoActivityProxy-" + hashCode();
        this.f370932f = oh5.h.a(new d4(this));
    }

    @Override // bd0.r0
    public void L5(boolean z16) {
        SwipeBackLayout swipeBackLayout = this.f370930d.getSwipeBackLayout();
        if (swipeBackLayout != null) {
            swipeBackLayout.setEnableGesture(z16);
        }
    }

    @Override // bd0.r0
    public md0.u M1() {
        return null;
    }

    @Override // bd0.r0
    public ViewGroup O2() {
        return (FrameLayout) ((oh5.n) this.f370932f).getValue();
    }

    @Override // bd0.r0
    public FlutterPageStyle R3() {
        FlutterPageStyle flutterPageStyle = this.f370934h;
        kotlin.jvm.internal.o.d(flutterPageStyle);
        return flutterPageStyle;
    }

    @Override // bd0.b1
    public void Y3(bd0.b1 host) {
        kotlin.jvm.internal.o.g(host, "host");
        FlutterViewEngine flutterViewEngine = this.f370933g;
        if (flutterViewEngine != null) {
            flutterViewEngine.onDestroy();
        }
        this.f370933g = null;
    }

    @Override // zc4.a
    public void dealContentView(View view) {
        this.f370930d.setContentView(view);
    }

    @Override // zc4.a
    public void finish() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f370931e, "finish: ", null);
        VideoActivity context = this.f370930d;
        context.L6();
        context.overridePendingTransition(R.anim.f34573p, R.anim.f34800g5);
        FlutterViewEngine flutterViewEngine = this.f370933g;
        if (flutterViewEngine != null) {
            flutterViewEngine.b();
        }
        if (this.f370936m) {
            ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Intent intent = new Intent();
            intent.putExtra("KEY_NEED_ANIM", true);
            j0Var.Kd(context, intent);
        }
    }

    @Override // bd0.r0
    public AppCompatActivity getActivity() {
        return this.f370930d;
    }

    @Override // zc4.a
    public int getForceOrientation() {
        return 1;
    }

    @Override // zc4.a
    public int getLayoutId() {
        return -1;
    }

    @Override // zc4.a
    public void importUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
    }

    @Override // zc4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
        FlutterViewEngine flutterViewEngine = this.f370933g;
        if (flutterViewEngine == null || flutterViewEngine.f64138m == null || flutterViewEngine.f64140o == null) {
            return;
        }
        flutterViewEngine.f64136h.getActivityControlSurface().onActivityResult(i16, i17, intent);
    }

    @Override // zc4.a
    public boolean onBackPressed() {
        FlutterViewEngine flutterViewEngine = this.f370933g;
        if (flutterViewEngine == null) {
            return true;
        }
        flutterViewEngine.f64136h.getNavigationChannel().popRoute();
        return true;
    }

    @Override // zc4.a
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // zc4.a
    public void onCreate(Bundle bundle) {
        String str;
        WindowInsetsController insetsController;
        VideoActivity videoActivity = this.f370930d;
        videoActivity.overridePendingTransition(R.anim.f34799g4, R.anim.f34573p);
        this.f370935i = (FlutterPageInfo) videoActivity.getIntent().getParcelableExtra("page_info");
        this.f370934h = (FlutterPageStyle) videoActivity.getIntent().getParcelableExtra("page_style");
        this.f370936m = videoActivity.getIntent().getBooleanExtra("EXTRA_VOIP_FROM_FINDER", false);
        StringBuilder sb6 = new StringBuilder("onCreate ");
        FlutterPageInfo flutterPageInfo = this.f370935i;
        sb6.append(flutterPageInfo != null ? flutterPageInfo.f64116d : null);
        String string = sb6.toString();
        String str2 = this.f370931e;
        com.tencent.mm.sdk.platformtools.m2.j(str2, string, null);
        FlutterEngineCache flutterEngineCache = FlutterEngineCache.getInstance();
        FlutterPageInfo flutterPageInfo2 = this.f370935i;
        if (flutterPageInfo2 == null || (str = flutterPageInfo2.f64116d) == null) {
            str = "";
        }
        if (flutterEngineCache.get(str) == null) {
            StringBuilder sb7 = new StringBuilder("launch with cached engine id ");
            FlutterPageInfo flutterPageInfo3 = this.f370935i;
            sb7.append(flutterPageInfo3 != null ? flutterPageInfo3.f64116d : null);
            sb7.append(", but it has been destroyed");
            com.tencent.mm.sdk.platformtools.m2.e(str2, sb7.toString(), null);
            videoActivity.M6(bundle);
            finish();
            return;
        }
        videoActivity.setTheme(R.style.f49891l9);
        videoActivity.supportRequestWindowFeature(1);
        videoActivity.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        videoActivity.M6(bundle);
        FlutterViewEngine flutterViewEngine = new FlutterViewEngine(this);
        this.f370933g = flutterViewEngine;
        flutterViewEngine.g();
        videoActivity.getWindow().getDecorView().setSystemUiVisibility(1280);
        videoActivity.getWindow().setStatusBarColor(0);
        videoActivity.getWindow().addFlags(Integer.MIN_VALUE);
        videoActivity.getWindow().setNavigationBarColor(0);
        androidx.appcompat.app.b supportActionBar = videoActivity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.w(new ColorDrawable(0));
            supportActionBar.o();
        }
        if (Build.VERSION.SDK_INT >= 30 && (insetsController = videoActivity.getWindow().getInsetsController()) != null) {
            insetsController.setSystemBarsBehavior(2);
        }
        FlutterPageStyle flutterPageStyle = this.f370934h;
        if ((flutterPageStyle != null ? flutterPageStyle.f64126m : null) != null) {
            Integer num = flutterPageStyle != null ? flutterPageStyle.f64126m : null;
            kotlin.jvm.internal.o.d(num);
            int iIntValue = num.intValue();
            if (eo.h.c(21)) {
                videoActivity.getWindow().setNavigationBarColor(iIntValue);
            }
        }
    }

    @Override // zc4.a
    public void onDestroy() {
        StringBuilder sb6 = new StringBuilder("onDestroy: ");
        FlutterPageInfo flutterPageInfo = this.f370935i;
        sb6.append(flutterPageInfo != null ? flutterPageInfo.f64116d : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f370931e, sb6.toString(), null);
        this.f370933g = null;
    }

    @Override // zc4.a
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        return false;
    }

    @Override // zc4.a
    public void onNewIntent(Intent intent) {
        FlutterPageInfo flutterPageInfo;
        String str = this.f370931e;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onNewIntent: " + intent, null);
        if (intent == null || (flutterPageInfo = (FlutterPageInfo) intent.getParcelableExtra("page_info")) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "pageInfo: " + flutterPageInfo + "\uff0c " + flutterPageInfo.f64116d, null);
    }

    @Override // zc4.a
    public void onPause() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f370931e, "onPause: ", null);
    }

    @Override // zc4.a
    public void onPostResume() {
    }

    @Override // zc4.a
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        FlutterViewEngine flutterViewEngine = this.f370933g;
        if (flutterViewEngine == null || flutterViewEngine.f64138m == null || flutterViewEngine.f64140o == null) {
            return;
        }
        flutterViewEngine.f64136h.getActivityControlSurface().onRequestPermissionsResult(i16, permissions, grantResults);
    }

    @Override // zc4.a
    public void onResume() {
        String str = this.f370931e;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onResume: ", null);
        boolean zKc = ((s95.o) bv4.n0.c(s95.o.class)).E8() ? ((s95.o) bv4.n0.c(s95.o.class)).Kc() : ((s95.m) bv4.n0.c(s95.m.class)).a1();
        if (!zKc || this.f370933g != null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "onResume, flutterViewEngine is not null or isInVoip " + zKc, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "onResume, reattach FlutterViewEngine", null);
        oh5.g gVar = this.f370932f;
        ((FrameLayout) ((oh5.n) gVar).getValue()).removeAllViews();
        FlutterViewEngine flutterViewEngine = new FlutterViewEngine(this);
        this.f370933g = flutterViewEngine;
        flutterViewEngine.g();
        ((FrameLayout) ((oh5.n) gVar).getValue()).requestApplyInsets();
    }

    @Override // zc4.a
    public void onStart() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f370931e, "onStart: ", null);
    }

    @Override // zc4.a
    public void onStop() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f370931e, "onStop: ", null);
    }

    @Override // zc4.a
    public void onSwipeBackFinish() {
        t2 t2Var = t2.f371180d;
        kotlinx.coroutines.l.d(t2.f371188o, null, null, new k2(null), 3, null);
    }

    @Override // zc4.a
    public void onTrimMemory(int i16) {
    }

    @Override // zc4.a
    public boolean onUserLeaveHint() {
        FlutterViewEngine flutterViewEngine = this.f370933g;
        if (flutterViewEngine == null || flutterViewEngine.f64138m == null || flutterViewEngine.f64140o == null) {
            return false;
        }
        flutterViewEngine.f64136h.getActivityControlSurface().onUserLeaveHint();
        return false;
    }

    @Override // bd0.r0
    public androidx.lifecycle.o p6() {
        androidx.lifecycle.o lifecycle = this.f370930d.getLifecycle();
        kotlin.jvm.internal.o.f(lifecycle, "getLifecycle(...)");
        return lifecycle;
    }

    @Override // bd0.r0
    public void pop() {
        this.f370930d.finish();
    }

    @Override // zc4.a
    public View provideCustomActivityContentView() {
        return (FrameLayout) ((oh5.n) this.f370932f).getValue();
    }

    @Override // bd0.r0
    public FlutterPageInfo z5() {
        FlutterPageInfo flutterPageInfo = this.f370935i;
        kotlin.jvm.internal.o.d(flutterPageInfo);
        return flutterPageInfo;
    }
}
