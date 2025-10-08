package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes8.dex */
public class f2 extends androidx.recyclerview.widget.l1 {

    /* renamed from: n */
    public final /* synthetic */ i2 f86699n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(i2 i2Var, Context context) {
        super(context);
        this.f86699n = i2Var;
    }

    @Override // androidx.recyclerview.widget.d3
    public PointF a(int i16) {
        return ((LinearLayoutManager) this.f86699n.f86711e.getLayoutManager()).a(i16);
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void c() {
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void d() {
        super.d();
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        return 80.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.l1
    public int l(int i16) {
        return super.l(i16);
    }

    @Override // androidx.recyclerview.widget.l1
    public int m() {
        return -1;
    }
}
