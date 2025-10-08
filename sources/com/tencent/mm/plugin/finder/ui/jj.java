package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;

/* loaded from: classes.dex */
public final class jj implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ FinderWxProfileJumpDetailUI f121733d;

    public jj(FinderWxProfileJumpDetailUI finderWxProfileJumpDetailUI) {
        this.f121733d = finderWxProfileJumpDetailUI;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderWxProfileJumpDetailUI finderWxProfileJumpDetailUI = this.f121733d;
        Object obj = finderWxProfileJumpDetailUI.f121148q.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        FinderMsgContract.f115902a.e(finderWxProfileJumpDetailUI, ((sf2.g) obj).f355358d, ((Number) ((oh5.n) finderWxProfileJumpDetailUI.f121151t).getValue()).intValue());
    }
}
