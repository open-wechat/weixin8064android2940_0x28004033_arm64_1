package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandActionBarNavButtonContainerLayout;

/* loaded from: classes8.dex */
public class o implements rd1.e {

    /* renamed from: a, reason: collision with root package name */
    public final p5 f81830a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f81831b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f81832c;

    public o(p5 pageView) {
        kotlin.jvm.internal.o.g(pageView, "pageView");
        this.f81830a = pageView;
    }

    @Override // rd1.e
    public boolean a(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandActionBarHomeButtonStyle", "pageView click close button", null);
        p5 p5Var = this.f81830a;
        if (p5Var.H.f344379v) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandActionBarHomeButtonStyle", "pageView click close button, but nav area is hidden", null);
            return false;
        }
        g3 g3VarD0 = p5Var.getRuntime().d0();
        if (g3VarD0 == null) {
            return false;
        }
        g3VarD0.d0(new i4(g3VarD0, g3VarD0.f81548e.P().b(), true));
        return false;
    }

    @Override // rd1.e
    public int c() {
        return R.dimen.f36837lx;
    }

    @Override // rd1.e
    public void d(rd1.b actionBarThis, v55.n0 navButtonGetter, v55.n0 homeBtnGetter, View view) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(actionBarThis, "actionBarThis");
        kotlin.jvm.internal.o.g(navButtonGetter, "navButtonGetter");
        kotlin.jvm.internal.o.g(homeBtnGetter, "homeBtnGetter");
        this.f81832c = true;
        if (actionBarThis.f344380w || actionBarThis.f344379v) {
            return;
        }
        Context context = actionBarThis.getContext();
        p5 p5Var = this.f81830a;
        if (p5Var.getRuntime().d0().getPageCount() != 1) {
            ImageView imageView = (ImageView) navButtonGetter.b();
            if (imageView != null) {
                imageView.setVisibility(0);
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandActionBarNavButtonContainerLayout.LayoutParams");
                AppBrandActionBarNavButtonContainerLayout.LayoutParams layoutParams2 = (AppBrandActionBarNavButtonContainerLayout.LayoutParams) layoutParams;
                ((LinearLayout.LayoutParams) layoutParams2).leftMargin = context.getResources().getDimensionPixelOffset(R.dimen.f36837lx);
                ((LinearLayout.LayoutParams) layoutParams2).rightMargin = imageView.getContext().getResources().getDimensionPixelSize(R.dimen.f36390p);
                ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
                imageView.setLayoutParams(layoutParams2);
                return;
            }
            return;
        }
        ImageView imageView2 = (ImageView) navButtonGetter.d();
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        ImageView imageView3 = (ImageView) homeBtnGetter.b();
        if (imageView3 != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView3.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandActionBarNavButtonContainerLayout.LayoutParams");
            AppBrandActionBarNavButtonContainerLayout.LayoutParams layoutParams4 = (AppBrandActionBarNavButtonContainerLayout.LayoutParams) layoutParams3;
            int dimensionPixelOffset = imageView3.getContext().getResources().getDimensionPixelOffset(R.dimen.f36839lz);
            ((LinearLayout.LayoutParams) layoutParams4).height = dimensionPixelOffset;
            ((LinearLayout.LayoutParams) layoutParams4).width = dimensionPixelOffset;
            ((LinearLayout.LayoutParams) layoutParams4).gravity = 17;
            ((LinearLayout.LayoutParams) layoutParams4).leftMargin = context.getResources().getDimensionPixelOffset(R.dimen.f36837lx);
            ((LinearLayout.LayoutParams) layoutParams4).rightMargin = context.getResources().getDimensionPixelOffset(R.dimen.f36838ly);
            imageView3.setLayoutParams(layoutParams4);
            imageView3.clearColorFilter();
            Context context2 = imageView3.getContext();
            Object obj = u3.j.f369215a;
            imageView3.setImageDrawable(u3.e.b(context2, R.drawable.bd9));
            imageView3.setColorFilter(p5Var.H.getForegroundColor(), PorterDuff.Mode.SRC_ATOP);
        }
    }
}
