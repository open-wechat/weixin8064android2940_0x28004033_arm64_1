package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class n3 implements g4.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s3 f107502a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107503b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f107504c;

    public n3(s3 s3Var, ViewGroup viewGroup, int i16) {
        this.f107502a = s3Var;
        this.f107503b = viewGroup;
        this.f107504c = i16;
    }

    @Override // g4.n0
    public final g4.v2 a(View v16, g4.v2 insets) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(insets, "insets");
        s3 s3Var = this.f107502a;
        if (!s3Var.v0()) {
            if (!(di0.b.T1 != null) && !((zd2.v0) s3Var.P0(zd2.v0.class)).E4()) {
                ViewGroup viewGroup = this.f107503b;
                int iC = com.tencent.mm.ui.nk.c(viewGroup.getContext());
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.f107504c + iC;
                com.tencent.mm.sdk.platformtools.m2.j(s3Var.f108209v, "onApplyWindowInsets navigationHeight: " + iC, null);
            }
        }
        return g4.o1.i(v16, insets);
    }
}
