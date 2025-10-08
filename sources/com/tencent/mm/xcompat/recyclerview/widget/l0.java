package com.tencent.mm.xcompat.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes14.dex */
public class l0 extends f0 {

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ m0 f201189p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(m0 m0Var, Context context) {
        super(context);
        this.f201189p = m0Var;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.f0, com.tencent.mm.xcompat.recyclerview.widget.t1
    public void b(View view, u1 u1Var, r1 r1Var) {
        m0 m0Var = this.f201189p;
        int[] iArrA = m0Var.a(m0Var.f201113a.getLayoutManager(), view);
        int i16 = iArrA[0];
        int i17 = iArrA[1];
        int iCeil = (int) Math.ceil(f(Math.max(Math.abs(i16), Math.abs(i17))) / 0.3356d);
        if (iCeil > 0) {
            DecelerateInterpolator decelerateInterpolator = this.f201133i;
            r1Var.f201246a = i16;
            r1Var.f201247b = i17;
            r1Var.f201248c = iCeil;
            r1Var.f201250e = decelerateInterpolator;
            r1Var.f201251f = true;
        }
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.f0
    public float e(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.f0
    public int f(int i16) {
        return Math.min(100, super.f(i16));
    }
}
