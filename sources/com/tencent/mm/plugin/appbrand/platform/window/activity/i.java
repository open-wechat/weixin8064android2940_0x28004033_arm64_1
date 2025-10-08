package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class i extends nb1.b {

    /* renamed from: l, reason: collision with root package name */
    public final nb1.j f82500l;

    /* renamed from: m, reason: collision with root package name */
    public int f82501m;

    /* renamed from: n, reason: collision with root package name */
    public int f82502n;

    /* renamed from: o, reason: collision with root package name */
    public WindowManager.LayoutParams f82503o;

    /* renamed from: p, reason: collision with root package name */
    public nb1.m f82504p;

    public i(r0 r0Var, nb1.i iVar) {
        super(r0Var, iVar);
        this.f82502n = -1;
        this.f82500l = new h(this, r0Var);
    }

    @Override // nb1.k
    public nb1.m a() {
        return this.f82504p;
    }

    @Override // nb1.b, nb1.k
    public final void e(View view, int i16) {
        super.e(view, i16);
        Activity activityR = ((r0) this.f309606b).r();
        if (activityR != null) {
            ViewGroup viewGroup = (ViewGroup) activityR.getWindow().getDecorView();
            if (this.f309614j == null) {
                this.f82501m = viewGroup.getSystemUiVisibility();
            }
            if (eo.h.a(19)) {
                viewGroup.setSystemUiVisibility(2);
            } else {
                viewGroup.setSystemUiVisibility(4102);
            }
            if (this.f309614j == null) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                this.f82503o = layoutParams;
                layoutParams.copyFrom(activityR.getWindow().getAttributes());
            }
            activityR.getWindow().addFlags(1024);
            if (Build.VERSION.SDK_INT >= 28) {
                activityR.getWindow().getAttributes().layoutInDisplayCutoutMode = 2;
            }
            if (this.f309614j == null) {
                this.f82502n = activityR.getRequestedOrientation();
            }
            h(i16);
        } else {
            m2.e("Luggage.ActivityWindowFullscreenImpl", "enterFullscreen, get NULL activity", null);
            if (this.f309614j == null) {
                this.f82502n = -1;
                this.f82503o = null;
                this.f82501m = 0;
            }
        }
        Iterator it = this.f309613i.iterator();
        while (it.hasNext()) {
            ((nb1.c) it.next()).o();
        }
        this.f309614j = null;
    }

    @Override // nb1.b, nb1.k
    public boolean g() {
        boolean z16 = this.f309615k;
        try {
            if (!super.g()) {
                if (!z16) {
                    return false;
                }
                this.f309615k = false;
                i();
                return true;
            }
            Activity activityR = ((r0) this.f309606b).r();
            if (activityR == null || activityR.isFinishing() || activityR.isDestroyed()) {
                m2.e("Luggage.ActivityWindowFullscreenImpl", "exitFullscreen activity(%s) destroyed", activityR);
            } else {
                ((ViewGroup) activityR.getWindow().getDecorView()).setSystemUiVisibility(this.f82501m);
                activityR.getWindow().clearFlags(1024);
                if (this.f82503o != null) {
                    activityR.getWindow().setAttributes(this.f82503o);
                }
                nb1.j jVar = this.f82500l;
                ((h) jVar).f82498a.getOrientationHandler().b(nb1.m.d(this.f82502n), null);
                this.f82502n = -1;
            }
            i();
            return true;
        } finally {
            this.f82504p = null;
        }
    }

    @Override // nb1.k
    public void h(int i16) {
        this.f309615k = true;
        if (i16 == -90) {
            this.f82504p = nb1.m.d(8);
        } else if (i16 == 0) {
            this.f82504p = nb1.m.d(1);
        } else if (i16 != 90) {
            this.f82504p = nb1.m.d(9);
        } else {
            this.f82504p = nb1.m.d(0);
        }
        nb1.j jVar = this.f82500l;
        ((h) jVar).f82498a.getOrientationHandler().b(this.f82504p, null);
    }
}
