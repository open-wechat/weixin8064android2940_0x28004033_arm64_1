package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
public final class nx implements g4.n0 {

    /* renamed from: a */
    public final /* synthetic */ tx f107654a;

    /* renamed from: b */
    public final /* synthetic */ ViewGroup f107655b;

    public nx(tx txVar, ViewGroup viewGroup) {
        this.f107654a = txVar;
        this.f107655b = viewGroup;
    }

    @Override // g4.n0
    public final g4.v2 a(View v16, g4.v2 insets) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(insets, "insets");
        tx txVar = this.f107654a;
        if (!txVar.v0() && !((zd2.v0) txVar.P0(zd2.v0.class)).N4()) {
            ViewGroup viewGroup = this.f107655b;
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.addRule(12);
                layoutParams2.topMargin = 0;
                layoutParams2.bottomMargin = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 14) + com.tencent.mm.ui.nk.c(viewGroup.getContext());
                com.tencent.mm.sdk.platformtools.m2.j("MultiStreamIndicatorPlugin", "bottomMargin: " + layoutParams2.bottomMargin, null);
            }
            viewGroup.requestLayout();
        }
        return g4.o1.i(v16, insets);
    }
}
