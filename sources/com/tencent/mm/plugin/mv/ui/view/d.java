package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes13.dex */
public final class d extends androidx.recyclerview.widget.l1 {

    /* renamed from: n */
    public final /* synthetic */ i f142991n;

    /* renamed from: o */
    public final /* synthetic */ RecyclerView.LayoutManager f142992o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar, RecyclerView.LayoutManager layoutManager, Context context) {
        super(context);
        this.f142991n = iVar;
        this.f142992o = layoutManager;
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void e(View targetView, androidx.recyclerview.widget.e3 state, androidx.recyclerview.widget.b3 action) {
        kotlin.jvm.internal.o.g(targetView, "targetView");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        i iVar = this.f142991n;
        if (iVar.f143046h != null) {
            int[] iArrC = iVar.c(this.f142992o, targetView);
            int i16 = iArrC[0];
            int i17 = iArrC[1];
            int iK = k(Math.max(Math.abs(i16), Math.abs(i17)));
            DecelerateInterpolator decelerateInterpolator = this.f7821i;
            if (iK > 0) {
                action.b(i16, i17, iK, decelerateInterpolator);
            } else {
                action.b(i16, i17, 1, decelerateInterpolator);
            }
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        kotlin.jvm.internal.o.g(displayMetrics, "displayMetrics");
        return this.f142991n.f143047i / displayMetrics.densityDpi;
    }
}
