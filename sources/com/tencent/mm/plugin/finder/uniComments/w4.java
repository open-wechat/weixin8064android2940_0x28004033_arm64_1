package com.tencent.mm.plugin.finder.uniComments;

import android.view.View;

/* loaded from: classes2.dex */
public final class w4 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a5 f122668d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f122669e;

    public w4(a5 a5Var, View view) {
        this.f122668d = a5Var;
        this.f122669e = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        a5 a5Var = this.f122668d;
        a5Var.h().getFooterLayout().removeOnLayoutChangeListener(this);
        View view2 = this.f122669e;
        view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), a5Var.l().getCommentEditTextLayout().getHeight());
        view2.requestLayout();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.TimelineDrawerBuilder", "bottomMargin=" + a5Var.l().getCommentEditTextLayout().getHeight() + " paddingBottom=" + view2.getPaddingBottom(), null);
    }
}
