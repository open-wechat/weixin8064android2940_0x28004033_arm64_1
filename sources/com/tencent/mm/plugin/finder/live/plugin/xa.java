package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class xa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ya f108965d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f108966e;

    public xa(ya yaVar, int i16) {
        this.f108965d = yaVar;
        this.f108966e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup.LayoutParams layoutParams = this.f108965d.f3734d.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.f108966e;
    }
}
