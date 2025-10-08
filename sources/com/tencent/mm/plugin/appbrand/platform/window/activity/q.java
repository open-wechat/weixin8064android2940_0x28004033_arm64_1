package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.app.Activity;
import android.app.PictureInPictureParams;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.util.Rational;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class q implements j {

    /* renamed from: a */
    public final r0 f82541a;

    /* renamed from: b */
    public final oh5.g f82542b;

    /* renamed from: c */
    public final Activity f82543c;

    public q(r0 windowActivity) {
        kotlin.jvm.internal.o.g(windowActivity, "windowActivity");
        this.f82541a = windowActivity;
        this.f82542b = oh5.h.a(new l(this));
        this.f82543c = windowActivity.r();
    }

    @Override // nb1.n
    public nb1.m a() {
        Display defaultDisplay;
        if (this.f82543c != null) {
            return c().a();
        }
        Context context = this.f82541a.f82549d;
        Object obj = u3.j.f369215a;
        WindowManager windowManager = (WindowManager) u3.f.b(context, WindowManager.class);
        Integer numValueOf = (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) ? null : Integer.valueOf(defaultDisplay.getRotation());
        if ((numValueOf != null && numValueOf.intValue() == 0) || (numValueOf != null && numValueOf.intValue() == 2)) {
            return nb1.m.PORTRAIT;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return nb1.m.LANDSCAPE_LEFT;
        }
        if (numValueOf != null && numValueOf.intValue() == 3) {
            return nb1.m.LANDSCAPE_RIGHT;
        }
        return null;
    }

    @Override // nb1.n
    public void b(nb1.m mVar, nb1.l lVar) {
        Activity activity = this.f82543c;
        if (activity == null) {
            if (lVar != null) {
                lVar.a(a(), false);
                return;
            }
            return;
        }
        if (activity.isFinishing() || activity.isDestroyed()) {
            m2.e("Luggage.WXA.ActivityWindowOrientationHandlerProxyImpl", "requestDeviceOrientation but activity(" + activity + ") destroyed", null);
            if (lVar != null) {
                lVar.a(c().a(), false);
                return;
            }
            return;
        }
        int i16 = Build.VERSION.SDK_INT;
        r0 r0Var = this.f82541a;
        if (i16 < 26 || !activity.isInPictureInPictureMode()) {
            Window window = activity.getWindow();
            View decorView = window != null ? window.getDecorView() : null;
            if (decorView != null) {
                ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                    if (mVar != null) {
                        mVar.name();
                    }
                    r0Var.getClass();
                    c().b(mVar, new p(atomicBoolean, decorView, lVar, this));
                    atomicBoolean.set(false);
                    return;
                }
            }
            c().b(mVar, lVar);
            return;
        }
        if (mVar != null) {
            mVar.name();
        }
        r0Var.getClass();
        int i17 = mVar == null ? -1 : k.f82507a[mVar.ordinal()];
        if (i17 == -1) {
            if (lVar != null) {
                lVar.a(c().a(), false);
            }
        } else {
            if (i17 != 1) {
                activity.enterPictureInPictureMode(new PictureInPictureParams.Builder().setAspectRatio(new Rational(16, 9)).build());
                if (lVar != null) {
                    lVar.a(mVar, true);
                    return;
                }
                return;
            }
            activity.enterPictureInPictureMode(new PictureInPictureParams.Builder().setAspectRatio(new Rational(9, 16)).build());
            if (lVar != null) {
                lVar.a(mVar, true);
            }
        }
    }

    public final j c() {
        Object value = ((oh5.n) this.f82542b).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (j) value;
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.j
    public void onConfigurationChanged(Configuration configuration) {
        c().onConfigurationChanged(configuration);
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.j
    public void onPause() {
        c().onPause();
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.j
    public void onResume() {
        c().onResume();
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.j
    public void release() {
        Activity activity = this.f82543c;
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            c().release();
        }
        r0 r0Var = this.f82541a;
        if (kotlin.jvm.internal.o.b(r0Var.f82551f, this)) {
            r0Var.f82551f = null;
        }
    }
}
