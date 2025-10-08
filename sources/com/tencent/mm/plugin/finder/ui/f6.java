package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes13.dex */
public final class f6 extends androidx.recyclerview.widget.l1 {

    /* renamed from: n */
    public final DecelerateInterpolator f121445n;

    /* renamed from: o */
    public final /* synthetic */ i6 f121446o;

    /* renamed from: p */
    public final /* synthetic */ RecyclerView.LayoutManager f121447p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(i6 i6Var, RecyclerView.LayoutManager layoutManager, Context context) {
        super(context);
        this.f121446o = i6Var;
        this.f121447p = layoutManager;
        this.f121445n = new DecelerateInterpolator(2.0f);
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void e(View targetView, androidx.recyclerview.widget.e3 state, androidx.recyclerview.widget.b3 action) {
        kotlin.jvm.internal.o.g(targetView, "targetView");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        int[] iArrC = this.f121446o.c(this.f121447p, targetView);
        int i16 = iArrC[0];
        int i17 = iArrC[1];
        int iK = k(Math.max(Math.abs(i16), Math.abs(i17)));
        if (iK > 0) {
            action.b(i16, i17, iK, this.f121445n);
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        int i16;
        kotlin.jvm.internal.o.g(displayMetrics, "displayMetrics");
        FinderLinearLayoutManager finderLinearLayoutManager = (FinderLinearLayoutManager) this.f121447p;
        finderLinearLayoutManager.getClass();
        float f16 = finderLinearLayoutManager.f124615y;
        if (f16 > 0.0f) {
            i16 = displayMetrics.heightPixels;
        } else {
            f16 = finderLinearLayoutManager.f124614x;
            i16 = displayMetrics.densityDpi;
        }
        return f16 / i16;
    }
}
