package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* loaded from: classes.dex */
public final class cg implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ eg f125982d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f125983e;

    public cg(eg egVar, LinearLayout linearLayout) {
        this.f125982d = egVar;
        this.f125983e = linearLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View decorView = this.f125982d.getActivity().getWindow().getDecorView();
        kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((FrameLayout) decorView).removeView(this.f125983e);
    }
}
