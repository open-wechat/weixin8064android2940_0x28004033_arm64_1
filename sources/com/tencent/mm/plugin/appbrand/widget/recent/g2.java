package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class g2 extends androidx.recyclerview.widget.l1 {

    /* renamed from: n */
    public final /* synthetic */ i2 f86707n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(i2 i2Var, Context context) {
        super(context);
        this.f86707n = i2Var;
    }

    @Override // androidx.recyclerview.widget.d3
    public PointF a(int i16) {
        return ((LinearLayoutManager) this.f86707n.f86711e.getLayoutManager()).a(i16);
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void c() {
        this.f86707n.getClass();
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void d() {
        super.d();
        i2 i2Var = this.f86707n;
        m2.j("ViewPagerHelper", "SmoothScrollerForFling onStop %d", Integer.valueOf(i2Var.f86711e.getScrollState()));
        if (i2Var.f86711e.getScrollState() == 0) {
            i2Var.d();
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        return 40.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.l1
    public int m() {
        return -1;
    }
}
