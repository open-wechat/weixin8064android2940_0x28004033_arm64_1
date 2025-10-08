package com.tencent.mm.plugin.luckymoney.scaledLayout;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b3;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.l1;

/* loaded from: classes13.dex */
public class a extends l1 {

    /* renamed from: n */
    public final /* synthetic */ RecyclerView.LayoutManager f137058n;

    /* renamed from: o */
    public final /* synthetic */ b f137059o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Context context, RecyclerView.LayoutManager layoutManager) {
        super(context);
        this.f137059o = bVar;
        this.f137058n = layoutManager;
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void e(View view, e3 e3Var, b3 b3Var) {
        int[] iArrC = this.f137059o.c(this.f137058n, view);
        int i16 = iArrC[0];
        int i17 = iArrC[1];
        int iK = k(Math.max(Math.abs(i16), Math.abs(i17)));
        if (iK > 0) {
            b3Var.b(i16, i17, iK, this.f7821i);
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        return 50.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.l1
    public int l(int i16) {
        return Math.min(50, super.l(i16));
    }
}
