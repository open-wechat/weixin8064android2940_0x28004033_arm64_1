package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class va implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f108661d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f108662e;

    public va(ViewGroup viewGroup, int i16) {
        this.f108661d = viewGroup;
        this.f108662e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup = this.f108661d;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.f108662e + com.tencent.mm.ui.nk.c(viewGroup.getContext());
    }
}
