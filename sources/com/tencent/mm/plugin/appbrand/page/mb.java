package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.capsulebar.AppBrandCapsuleBarPlaceHolderView;

/* loaded from: classes8.dex */
public final class mb implements db1.a {

    /* renamed from: a, reason: collision with root package name */
    public final p5 f81788a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f81789b;

    public mb(p5 page) {
        kotlin.jvm.internal.o.g(page, "page");
        this.f81788a = page;
    }

    public final void a(rd1.b bVar) throws Resources.NotFoundException {
        Context context = bVar.getContext();
        AppBrandCapsuleBarPlaceHolderView capsuleView = bVar.getCapsuleView();
        if (capsuleView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams = capsuleView.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int dimensionPixelSize = this.f81788a.Y.getOrientationHandler().a() == nb1.m.PORTRAIT ? context.getResources().getDimensionPixelSize(R.dimen.f36833lt) : context.getResources().getDimensionPixelSize(R.dimen.f36834lu);
            if (marginLayoutParams.rightMargin != dimensionPixelSize || marginLayoutParams.getMarginEnd() != dimensionPixelSize) {
                marginLayoutParams.rightMargin = dimensionPixelSize;
                marginLayoutParams.setMarginEnd(dimensionPixelSize);
                com.tencent.mm.sdk.platformtools.m2.j("MPPageViewActionBarExtensionImpl", "[applyActionBarSizeProperty] reset capsule rightMargin:" + dimensionPixelSize, null);
                capsuleView.requestLayout();
            }
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        rd1.e navResetStyleListener = bVar.getNavResetStyleListener();
        int iC = navResetStyleListener != null ? navResetStyleListener.c() : R.dimen.f36840m0;
        bVar.i();
        bVar.setNavContainerMinimumWidth(context.getResources().getDimensionPixelOffset(iC));
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.f36835lv);
        bVar.setActionBarHeight(dimensionPixelOffset);
        com.tencent.mm.sdk.platformtools.m2.j("MPPageViewActionBarExtensionImpl", "[applyActionBarSizeProperty] ActionBar height=" + dimensionPixelOffset + "  density=" + context.getResources().getDisplayMetrics().density, null);
    }

    @Override // db1.c
    public void b() throws Resources.NotFoundException {
        this.f81789b = true;
        rd1.b bVar = this.f81788a.H;
        kotlin.jvm.internal.o.f(bVar, "getActionBar(...)");
        a(bVar);
    }

    @Override // db1.c
    public void c() {
        this.f81789b = false;
    }

    @Override // db1.c
    public void onConfigurationChanged(Configuration newConfig) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        if (this.f81789b) {
            rd1.b bVar = this.f81788a.H;
            kotlin.jvm.internal.o.f(bVar, "getActionBar(...)");
            a(bVar);
        }
    }

    @Override // db1.c
    public void onDestroy() {
        this.f81789b = false;
    }
}
