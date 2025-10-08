package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class m3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107393d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f107394e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s3 f107395f;

    public m3(ViewGroup viewGroup, int i16, s3 s3Var) {
        this.f107393d = viewGroup;
        this.f107394e = i16;
        this.f107395f = s3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup = this.f107393d;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.f107394e + com.tencent.mm.ui.nk.c(viewGroup.getContext());
        aj0.c cVar = this.f107395f.f108208u;
        if (cVar != null) {
            aj0.c.e(cVar, aj0.b.O2, null, 2, null);
        }
    }
}
