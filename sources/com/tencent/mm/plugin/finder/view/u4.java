package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class u4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f125113d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f125114e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderCommentDrawer f125115f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FrameLayout.LayoutParams f125116g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t4 f125117h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f125118i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(MMFragmentActivity mMFragmentActivity, View view, FinderCommentDrawer finderCommentDrawer, FrameLayout.LayoutParams layoutParams, t4 t4Var, boolean z16) {
        super(0);
        this.f125113d = mMFragmentActivity;
        this.f125114e = view;
        this.f125115f = finderCommentDrawer;
        this.f125116g = layoutParams;
        this.f125117h = t4Var;
        this.f125118i = z16;
    }

    @Override // di5.a
    public Object invoke() {
        MMFragmentActivity mMFragmentActivity = this.f125113d;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentDrawer", "[initView] bottomMargin= " + com.tencent.mm.ui.nk.g(mMFragmentActivity), null);
        View view = this.f125114e;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        FinderCommentDrawer finderCommentDrawer = this.f125115f;
        ((FrameLayout) view).addView(finderCommentDrawer, this.f125116g);
        FrameLayout headerLayout = finderCommentDrawer.getHeaderLayout();
        t4 t4Var = this.f125117h;
        boolean z16 = this.f125118i;
        t4Var.g(mMFragmentActivity, headerLayout, z16);
        tn2.n nVar = (tn2.n) t4Var;
        nVar.v(mMFragmentActivity, finderCommentDrawer.getCenterLayout());
        nVar.w(mMFragmentActivity, finderCommentDrawer.getFooterLayout(), z16);
        nVar.x(mMFragmentActivity, finderCommentDrawer.getLoadingLayout());
        return oh5.f0.f319900a;
    }
}
