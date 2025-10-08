package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.view.View;
import androidx.slidingpanelayout.widget.SlidingPaneLayout;

/* loaded from: classes8.dex */
public final class x extends p9 {
    public static final /* synthetic */ int L = 0;

    /* renamed from: J */
    public final gb1.e f82128J;
    public boolean K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f82128J = new gb1.e(new MutableContextWrapper(context));
        R0(false, gb1.b.f237070d);
    }

    public final void R0(boolean z16, gb1.b fixedSizeMode) {
        kotlin.jvm.internal.o.g(fixedSizeMode, "fixedSizeMode");
        if (Z()) {
            gb1.e eVar = this.f82128J;
            eVar.setEnableFixSize(z16);
            eVar.setFixedSizeMode(fixedSizeMode);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void U(int i16, int i17) {
        if (Z()) {
            try {
                setWebContentsSize(i16, i17);
            } finally {
                this.B = true;
            }
        }
        if (this.K) {
            gb1.a.a("MicroMsg.AppBrandFixSizeWebView", "setAppBrandWebViewContentsSize width:" + i16 + " height:" + i17);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p9, com.tencent.mm.plugin.appbrand.page.za
    public void f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (getContext() instanceof MutableContextWrapper) {
            MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) getContext();
            if (mutableContextWrapper.getBaseContext() != context) {
                mutableContextWrapper.setBaseContext(context);
            }
        }
        Context context2 = this.f82128J.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.content.MutableContextWrapper");
        ((MutableContextWrapper) context2).setBaseContext(context);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p9, com.tencent.mm.plugin.appbrand.page.za
    public /* bridge */ /* synthetic */ p5 getPageView() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p9, com.tencent.mm.plugin.appbrand.page.za
    public View getWrapperView() {
        View wrapperView = super.getWrapperView();
        gb1.e eVar = this.f82128J;
        if (eVar.getChildAt(0) != wrapperView) {
            eVar.removeAllViews();
            eVar.addView(wrapperView);
            eVar.setLayoutParams(new SlidingPaneLayout.LayoutParams(-1, -1));
        }
        return eVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p9, com.tencent.mm.plugin.appbrand.page.za
    public void setAppBrandWebViewContentsSizeLogEnabled(boolean z16) {
        this.K = z16;
    }

    public final void setContentsMaxVisibleHeightProvider(gb1.c cVar) {
        if (Z()) {
            this.f82128J.setMaxVisibleScreenHeightProvider(cVar);
        }
    }

    public final void setFixSizeEnable(boolean z16) {
        R0(z16, gb1.b.f237070d);
    }
}
