package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.view.View;
import android.view.WindowInsets;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ck;

/* loaded from: classes8.dex */
public class p0 implements View.OnApplyWindowInsetsListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ck f82539d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f82540e;

    public p0(n0 n0Var, ck ckVar) {
        this.f82540e = n0Var;
        this.f82539d = ckVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        WindowInsets rootWindowInsets;
        boolean zE;
        try {
            try {
                View decorView = this.f82540e.f82511a.getWindow().getDecorView();
                int rotation = a.a(this.f82540e.f82511a).getRotation();
                synchronized (this.f82540e.f82512b) {
                    WindowInsets[] windowInsetsArr = this.f82540e.f82516f;
                    rootWindowInsets = decorView.getRootWindowInsets();
                    windowInsetsArr[rotation] = rootWindowInsets;
                    n0 n0Var = this.f82540e;
                    zE = n0.e(windowInsets);
                    n0Var.f82515e = zE;
                }
                m2.j("Luggage.WXA.WindowAndroidActivityCutoutHandlerApi28", "resetCache-onApplyWindowInsets, notch:%b, windowInsets:%s", Boolean.valueOf(zE), rootWindowInsets);
            } catch (Exception e16) {
                m2.n("Luggage.WXA.WindowAndroidActivityCutoutHandlerApi28", e16, "resetCache-onApplyWindowInsets", new Object[0]);
            }
            return windowInsets;
        } finally {
            this.f82539d.d(this);
        }
    }
}
