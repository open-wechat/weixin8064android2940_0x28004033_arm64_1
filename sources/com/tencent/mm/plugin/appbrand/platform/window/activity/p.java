package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class p implements nb1.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f82535a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f82536b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ nb1.l f82537c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f82538d;

    public p(AtomicBoolean atomicBoolean, View view, nb1.l lVar, q qVar) {
        this.f82535a = atomicBoolean;
        this.f82536b = view;
        this.f82537c = lVar;
        this.f82538d = qVar;
    }

    @Override // nb1.l
    public final void a(nb1.m mVar, boolean z16) {
        m2.j("Luggage.WXA.ActivityWindowOrientationHandlerProxyImpl", "requestDeviceOrientation, callback from AppBrandDeviceOrientationHandler, orientation:" + mVar + ", success:" + z16, null);
        o oVar = new o(mVar, z16, this.f82537c, this.f82538d);
        if (!z16 || this.f82535a.get()) {
            oVar.a("syncReturn");
            return;
        }
        m mVar2 = new m(oVar);
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        View view = this.f82536b;
        view.getViewTreeObserver().addOnGlobalLayoutListener(new r(f0Var, 2, view, mVar2));
        view.postDelayed(new n(oVar), 100L);
    }
}
