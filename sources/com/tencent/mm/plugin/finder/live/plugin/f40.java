package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ScrollView;

/* loaded from: classes3.dex */
public final class f40 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f106595d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f106596e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v40 f106597f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ul0 f106598g;

    public f40(View view, View view2, v40 v40Var, ul0 ul0Var) {
        this.f106595d = view;
        this.f106596e = view2;
        this.f106597f = v40Var;
        this.f106598g = ul0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int height;
        View view = this.f106595d;
        if (view != null) {
            height = view.getHeight();
            int height2 = this.f106596e.getHeight();
            if (height < height2) {
                height = height2;
            }
        } else {
            height = 0;
        }
        v40 v40Var = this.f106597f;
        ScrollView scrollView = v40Var.f108635x;
        if (scrollView == null) {
            kotlin.jvm.internal.o.o("promoteBubbleContainerScrollView");
            throw null;
        }
        ObjectAnimator duration = ObjectAnimator.ofInt(scrollView, "scrollY", 0, height + ((Number) ((oh5.n) v40Var.I).getValue()).intValue()).setDuration(200L);
        kotlin.jvm.internal.o.f(duration, "setDuration(...)");
        duration.addListener(new e40(v40Var, view, this.f106598g));
        duration.start();
    }
}
