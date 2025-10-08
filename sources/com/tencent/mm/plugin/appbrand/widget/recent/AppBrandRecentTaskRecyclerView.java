package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class AppBrandRecentTaskRecyclerView extends AppBrandTaskRecyclerView {
    public AppBrandRecentTaskRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.AppBrandTaskRecyclerView
    public void f1(Context context, int i16) {
        float f16;
        int iF = this.V1;
        if (-1 == iF) {
            iF = is4.a.f(context, R.dimen.f36550dv);
        }
        int i17 = iF;
        z0 z0Var = a1.f86665a;
        float f17 = i16;
        float f18 = 3;
        float f19 = 2;
        float fB = ((f17 - (z0Var.b(getContext()) * f18)) - (f19 * 0.0f)) / 2.0f;
        if (fB <= is4.a.f(getContext(), R.dimen.f36462bl)) {
            float fH = is4.a.h(getContext(), R.dimen.f36550dv);
            fB = ((f17 - (f18 * z0Var.b(getContext()))) - (f19 * fH)) / 2.0f;
            f16 = fH;
        } else {
            f16 = 0.0f;
        }
        float f26 = f17 / 3.0f;
        float fB2 = z0Var.b(getContext());
        float f27 = (f26 - f16) - fB2;
        float f28 = fB - f27;
        float f29 = (f26 - f28) - fB2;
        float f36 = fB - f29;
        float f37 = (f26 - f36) - fB2;
        while (getItemDecorationCount() > 0) {
            S0(0);
        }
        N(new y0(0, i17, 0, f16, f27, f28, f29, f36, f37));
    }

    public AppBrandRecentTaskRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
