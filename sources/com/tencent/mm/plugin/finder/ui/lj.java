package com.tencent.mm.plugin.finder.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes.dex */
public final class lj extends s65.o3 {

    /* renamed from: a */
    public final /* synthetic */ FinderWxProfileJumpDetailUI f121792a;

    /* renamed from: b */
    public final /* synthetic */ kotlin.jvm.internal.h0 f121793b;

    /* renamed from: c */
    public final /* synthetic */ RefreshLoadMoreLayout f121794c;

    public lj(FinderWxProfileJumpDetailUI finderWxProfileJumpDetailUI, kotlin.jvm.internal.h0 h0Var, RefreshLoadMoreLayout refreshLoadMoreLayout) {
        this.f121792a = finderWxProfileJumpDetailUI;
        this.f121793b = h0Var;
        this.f121794c = refreshLoadMoreLayout;
    }

    @Override // s65.o3
    public void b(int i16) {
        FinderWxProfileJumpDetailUI finderWxProfileJumpDetailUI = this.f121792a;
        int iIntValue = ((Number) ((oh5.n) finderWxProfileJumpDetailUI.f121151t).getValue()).intValue();
        int iIntValue2 = ((Number) ((oh5.n) finderWxProfileJumpDetailUI.f121149r).getValue()).intValue();
        AppCompatActivity context = finderWxProfileJumpDetailUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = np2.c.e(context);
        String str = (String) ((oh5.n) finderWxProfileJumpDetailUI.f121152u).getValue();
        kotlin.jvm.internal.o.f(str, "<get-reqUsername>(...)");
        kotlin.jvm.internal.h0 h0Var = this.f121793b;
        new zo.a(iIntValue, iIntValue2, strE, str, (com.tencent.mm.protobuf.g) h0Var.f292782d).j().K(new kj(h0Var, finderWxProfileJumpDetailUI, this.f121794c));
    }
}
