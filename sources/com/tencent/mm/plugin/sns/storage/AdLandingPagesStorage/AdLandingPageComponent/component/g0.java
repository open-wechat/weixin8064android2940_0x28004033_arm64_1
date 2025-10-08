package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class g0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f155467d;

    public g0(k0 k0Var) {
        this.f155467d = k0Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        k0 k0Var = this.f155467d;
        SnsMethodCalculate.markStartTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$VOnGlobalLayoutListener");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatWebView", "viewTreeObserver OnGlobalLayoutListener is called", null);
            View view = k0Var.f155313n;
            if (view != null && view.getViewTreeObserver().isAlive()) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                View rootView = view.getRootView();
                if (rootView != null) {
                    view = rootView;
                }
                View viewFindViewById = view.findViewById(R.id.oxo);
                if ((viewFindViewById instanceof ViewGroup) && ((ViewGroup) viewFindViewById).getChildCount() > 0) {
                    View childAt = ((ViewGroup) viewFindViewById).getChildAt(0);
                    if (childAt == null) {
                        SnsMethodCalculate.markEndTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$VOnGlobalLayoutListener");
                        return;
                    }
                    View viewFindViewById2 = childAt.findViewById(R.id.chi);
                    if ((viewFindViewById2 instanceof ViewGroup) && ((ViewGroup) viewFindViewById2).getChildCount() > 0) {
                        View childAt2 = ((ViewGroup) viewFindViewById2).getChildAt(0);
                        if (!pw3.l0.m()) {
                            int i16 = 0;
                            for (int i17 = 0; i17 < ((ViewGroup) viewFindViewById2).getChildCount(); i17++) {
                                View childAt3 = ((ViewGroup) viewFindViewById2).getChildAt(i17);
                                if (childAt3 != null) {
                                    int height = childAt3.getHeight();
                                    i16 += height;
                                    com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatWebView", "OnGlobalLayoutListener rv: child: " + i17 + " height: " + height, null);
                                }
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatWebView", "OnGlobalLayoutListener rv:  " + viewFindViewById2.getHeight(), null);
                            if (childAt2 != null) {
                                k0.N(k0Var, childAt2.getWidth(), i16);
                            }
                        } else if (childAt2 != null) {
                            k0.N(k0Var, childAt2.getWidth(), childAt2.getHeight());
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$VOnGlobalLayoutListener");
    }
}
