package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class hz implements g4.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oz f106917a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f106918b;

    public hz(oz ozVar, int i16) {
        this.f106917a = ozVar;
        this.f106918b = i16;
    }

    @Override // g4.n0
    public final g4.v2 a(View v16, g4.v2 insets) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(insets, "insets");
        oz ozVar = this.f106917a;
        if (!ozVar.v0()) {
            if (!(di0.b.T1 != null) && !((zd2.v0) ozVar.P0(zd2.v0.class)).E4()) {
                int iC = com.tencent.mm.ui.nk.c(ozVar.f3734d.getContext());
                ViewGroup.LayoutParams layoutParams = ozVar.f3734d.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = ozVar.y1(this.f106918b + iC);
                com.tencent.mm.sdk.platformtools.m2.j(ozVar.f107761q, "onApplyWindowInsets navigationHeight: " + iC, null);
            }
        }
        return g4.o1.i(v16, insets);
    }
}
