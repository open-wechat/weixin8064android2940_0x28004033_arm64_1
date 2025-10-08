package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class AppBrandTaskRecyclerView extends RecyclerView {
    public int U1;
    public int V1;

    public AppBrandTaskRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.U1 = 0;
        this.V1 = -1;
    }

    public void f1(Context context, int i16) {
        float f16;
        int iF = this.V1;
        if (-1 == iF) {
            iF = is4.a.f(context, R.dimen.f36550dv);
        }
        int i17 = iF;
        z0 z0Var = a1.f86665a;
        float f17 = i16;
        float f18 = 4;
        float f19 = 2;
        float fA = ((f17 - (z0Var.a(getContext()) * f18)) - (f19 * 0.0f)) / 3.0f;
        if (fA <= is4.a.f(getContext(), R.dimen.f36462bl)) {
            float fH = is4.a.h(getContext(), R.dimen.f36550dv);
            fA = ((f17 - (f18 * z0Var.a(getContext()))) - (f19 * fH)) / 3.0f;
            f16 = fH;
        } else {
            f16 = 0.0f;
        }
        float f26 = f17 / 4.0f;
        float fA2 = z0Var.a(getContext());
        float f27 = (f26 - f16) - fA2;
        float f28 = fA - f27;
        float f29 = (f26 - f28) - fA2;
        float f36 = fA - f29;
        float f37 = (f26 - f36) - fA2;
        float f38 = fA - f37;
        while (getItemDecorationCount() > 0) {
            S0(0);
        }
        N(new x0(0, i17, 0, f16, f27, f28, f29, f36, f37, f38, f16));
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (getMeasuredWidth() != this.U1) {
            this.U1 = getMeasuredWidth();
            f1(getContext(), this.U1);
        }
    }

    public void setLineGap(int i16) {
        m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskRecyclerView", "setLineGap, lineGap: %d", Integer.valueOf(i16));
        this.V1 = i16;
        f1(getContext(), this.U1);
    }

    public AppBrandTaskRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.U1 = 0;
        this.V1 = -1;
    }
}
