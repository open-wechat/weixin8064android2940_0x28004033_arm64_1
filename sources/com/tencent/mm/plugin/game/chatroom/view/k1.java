package com.tencent.mm.plugin.game.chatroom.view;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes8.dex */
public class k1 extends androidx.recyclerview.widget.l1 {

    /* renamed from: n */
    public final /* synthetic */ m1 f130794n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(m1 m1Var, Context context) {
        super(context);
        this.f130794n = m1Var;
    }

    @Override // androidx.recyclerview.widget.d3
    public PointF a(int i16) {
        return ((LinearLayoutManager) this.f130794n.f130815e.getLayoutManager()).a(i16);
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
