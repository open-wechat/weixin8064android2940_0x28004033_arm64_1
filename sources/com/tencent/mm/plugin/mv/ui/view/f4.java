package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;

/* loaded from: classes9.dex */
public class f4 extends androidx.recyclerview.widget.l1 {

    /* renamed from: n */
    public final /* synthetic */ SpeedyLinearLayoutManager f143025n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(SpeedyLinearLayoutManager speedyLinearLayoutManager, Context context) {
        super(context);
        this.f143025n = speedyLinearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.d3
    public PointF a(int i16) {
        return this.f143025n.a(i16);
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        return this.f143025n.f142943v / displayMetrics.densityDpi;
    }
}
