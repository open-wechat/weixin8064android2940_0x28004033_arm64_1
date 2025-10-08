package com.tencent.mm.plugin.finder.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.view.TouchableLayout;

/* loaded from: classes9.dex */
public final class r1 implements c75.y {

    /* renamed from: d */
    public final /* synthetic */ FinderBlockListSearchUI f122035d;

    public r1(FinderBlockListSearchUI finderBlockListSearchUI) {
        this.f122035d = finderBlockListSearchUI;
    }

    @Override // c75.y
    public boolean e(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws Resources.NotFoundException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderBlockListSearchUI finderBlockListSearchUI = this.f122035d;
        o55.r rVar = new o55.r(finderBlockListSearchUI.getContext());
        int iX = i16 - ((c75.n0) adapter).X();
        rVar.g(view, iX, 0L, new o1(finderBlockListSearchUI), new q1(iX, finderBlockListSearchUI, adapter), TouchableLayout.f200170d, TouchableLayout.f200171e);
        rVar.m();
        return true;
    }
}
