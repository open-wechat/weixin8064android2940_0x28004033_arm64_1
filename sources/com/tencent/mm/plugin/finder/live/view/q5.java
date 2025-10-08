package com.tencent.mm.plugin.finder.live.view;

import android.widget.CompoundButton;

/* loaded from: classes3.dex */
public final class q5 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveCommentPostRealNamePanel f110232a;

    public q5(FinderLiveCommentPostRealNamePanel finderLiveCommentPostRealNamePanel) {
        this.f110232a = finderLiveCommentPostRealNamePanel;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean z16) {
        kotlin.jvm.internal.o.g(buttonView, "buttonView");
        FinderLiveCommentPostRealNamePanel finderLiveCommentPostRealNamePanel = this.f110232a;
        finderLiveCommentPostRealNamePanel.f109486g = z16;
        if (z16) {
            com.tencent.mm.ui.widget.dialog.o3 o3Var = finderLiveCommentPostRealNamePanel.f109485f;
            if (o3Var != null) {
                o3Var.v(0);
                return;
            } else {
                kotlin.jvm.internal.o.o("bottomDialog");
                throw null;
            }
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var2 = finderLiveCommentPostRealNamePanel.f109485f;
        if (o3Var2 != null) {
            o3Var2.v(1);
        } else {
            kotlin.jvm.internal.o.o("bottomDialog");
            throw null;
        }
    }
}
