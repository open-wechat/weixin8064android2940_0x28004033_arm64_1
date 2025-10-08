package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class wa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ya f108843d;

    public wa(ya yaVar) {
        this.f108843d = yaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ya yaVar = this.f108843d;
        ViewGroup.LayoutParams layoutParams = yaVar.f3734d.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = yaVar.f109117p;
    }
}
