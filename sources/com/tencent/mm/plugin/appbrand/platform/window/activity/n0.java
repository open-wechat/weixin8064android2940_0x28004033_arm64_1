package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.ck;
import com.tencent.mm.ui.n9;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public class n0 implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f82511a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f82512b = this;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f82513c;

    /* renamed from: d, reason: collision with root package name */
    public Configuration f82514d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f82515e;

    /* renamed from: f, reason: collision with root package name */
    public final WindowInsets[] f82516f;

    /* renamed from: g, reason: collision with root package name */
    public g f82517g;

    public n0(Activity activity) {
        this.f82513c = Build.VERSION.SDK_INT >= 28 ? Handler.createAsync(Looper.getMainLooper()) : new Handler(Looper.getMainLooper());
        boolean z16 = false;
        this.f82515e = false;
        this.f82516f = new WindowInsets[4];
        this.f82511a = activity;
        this.f82514d = new Configuration(activity.getResources().getConfiguration());
        View decorView = activity.getWindow() == null ? null : activity.getWindow().getDecorView();
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(a());
        objArr[1] = activity.getLocalClassName();
        if (decorView != null && decorView.isAttachedToWindow()) {
            z16 = true;
        }
        objArr[2] = Boolean.valueOf(z16);
        m2.j("Luggage.WXA.WindowAndroidActivityCutoutHandlerApi28", "<init> hasCutOut[%b] activity[%s], isDecorViewAttached[%b]", objArr);
        if (decorView == null || decorView.isAttachedToWindow()) {
            return;
        }
        decorView.post(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.platform.window.activity.n0$$a
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                this.f82518d.a();
            }
        });
    }

    public static boolean e(WindowInsets windowInsets) {
        DisplayCutout displayCutout;
        List<Rect> boundingRects;
        return (windowInsets == null || (displayCutout = windowInsets.getDisplayCutout()) == null || (boundingRects = displayCutout.getBoundingRects()) == null || boundingRects.size() <= 0) ? false : true;
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.m0
    public boolean a() throws InterruptedException {
        WindowInsets windowInsets;
        final View decorView = this.f82511a.getWindow().getDecorView();
        final int rotation = a.a(this.f82511a).getRotation();
        synchronized (this.f82512b) {
            windowInsets = this.f82516f[rotation];
        }
        if (windowInsets != null) {
            boolean zE = e(windowInsets);
            this.f82515e = zE;
            return zE;
        }
        if (!decorView.isAttachedToWindow()) {
            ck ckVarC = ck.c(this.f82511a, true);
            ckVarC.a(new o0(this, rotation, decorView, ckVarC));
        } else if (x3.e()) {
            WindowInsets rootWindowInsets = decorView.getRootWindowInsets();
            synchronized (this.f82512b) {
                this.f82516f[rotation] = rootWindowInsets;
                this.f82515e = e(rootWindowInsets);
            }
        } else {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final WindowInsets[] windowInsetsArr = {null};
            this.f82513c.postAtFrontOfQueue(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.platform.window.activity.n0$$d
                @Override // java.lang.Runnable
                public final void run() {
                    n0 n0Var = this.f82521d;
                    WindowInsets[] windowInsetsArr2 = windowInsetsArr;
                    View view = decorView;
                    int i16 = rotation;
                    CountDownLatch countDownLatch2 = countDownLatch;
                    n0Var.getClass();
                    windowInsetsArr2[0] = view.getRootWindowInsets();
                    synchronized (n0Var.f82512b) {
                        n0Var.f82516f[i16] = windowInsetsArr2[0];
                        n0Var.f82515e = n0.e(windowInsetsArr2[0]);
                    }
                    countDownLatch2.countDown();
                }
            });
            try {
                countDownLatch.await(500L, TimeUnit.MILLISECONDS);
            } catch (Exception e16) {
                m2.e("Luggage.WXA.WindowAndroidActivityCutoutHandlerApi28", "hasCutout await main thread failed, %s", e16);
            }
        }
        return this.f82515e;
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.m0
    public void b(WindowManager.LayoutParams layoutParams) {
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.m0
    public int c() {
        Activity activity = this.f82511a;
        if (activity == null) {
            return 0;
        }
        ue.z zVar = ue.y.f372556b;
        return zVar != null ? zVar.c(activity) : n9.b(activity);
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.m0
    public void d(Configuration configuration) {
        Configuration configuration2 = this.f82514d;
        if ((configuration2 != null && configuration != null && configuration2.screenWidthDp == configuration.screenWidthDp && configuration2.screenHeightDp == configuration.screenHeightDp && configuration2.smallestScreenWidthDp == configuration.smallestScreenWidthDp) ? false : true) {
            g gVar = this.f82517g;
            if (gVar != null) {
                gVar.a();
            } else {
                this.f82517g = new g(new di5.a() { // from class: com.tencent.mm.plugin.appbrand.platform.window.activity.n0$$b
                    @Override // di5.a
                    public final Object invoke() {
                        Window window = this.f82519d.f82511a.getWindow();
                        if (window == null) {
                            return null;
                        }
                        return window.getDecorView();
                    }
                }, new Runnable() { // from class: com.tencent.mm.plugin.appbrand.platform.window.activity.n0$$c
                    @Override // java.lang.Runnable
                    public final void run() {
                        n0 n0Var = this.f82520d;
                        n0Var.getClass();
                        boolean zE = x3.e();
                        synchronized (n0Var.f82512b) {
                            for (int i16 = 0; i16 <= 3; i16++) {
                                n0Var.f82516f[i16] = null;
                            }
                        }
                        if (zE) {
                            try {
                                ck ckVarC = ck.c(n0Var.f82511a, true);
                                ckVarC.a(new p0(n0Var, ckVarC));
                                n0Var.f82511a.getWindow().getDecorView().requestApplyInsets();
                            } catch (Exception e16) {
                                m2.n("Luggage.WXA.WindowAndroidActivityCutoutHandlerApi28", e16, "resetCache", new Object[0]);
                            }
                        }
                    }
                });
            }
            this.f82517g.b();
        }
        this.f82514d = new Configuration(configuration);
    }
}
