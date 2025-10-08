package com.tencent.mm.plugin.game.chatroom.view;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes8.dex */
public class l1 extends androidx.recyclerview.widget.l1 {

    /* renamed from: n */
    public final /* synthetic */ m1 f130810n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(m1 m1Var, Context context) {
        super(context);
        this.f130810n = m1Var;
    }

    @Override // androidx.recyclerview.widget.d3
    public PointF a(int i16) {
        return ((LinearLayoutManager) this.f130810n.f130815e.getLayoutManager()).a(i16);
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void c() {
        this.f130810n.getClass();
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void d() {
        super.d();
        m1 m1Var = this.f130810n;
        com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.CommonLineViewPagerHelper", "SmoothScrollerForFling onStop %d", Integer.valueOf(m1Var.f130815e.getScrollState()));
        if (m1Var.f130815e.getScrollState() == 0) {
            m1Var.c();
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
