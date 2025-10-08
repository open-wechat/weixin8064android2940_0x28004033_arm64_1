package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ObjectAnimator;
import android.view.View;

/* loaded from: classes3.dex */
public final class b40 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v40 f106050d;

    public b40(v40 v40Var) {
        this.f106050d = v40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v40 v40Var = this.f106050d;
        View view = v40Var.f108636y;
        if (view == null) {
            kotlin.jvm.internal.o.o("promoteAnchorBubbleDelToast");
            throw null;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f).setDuration(1000L);
        kotlin.jvm.internal.o.f(duration, "setDuration(...)");
        duration.addListener(new a40(v40Var));
        duration.start();
    }
}
