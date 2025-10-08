package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class fb extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kb f106617d;

    public fb(kb kbVar) {
        this.f106617d = kbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.e("FinderLiveBottomTipsLazyPlugin", "hideTips!", null);
        kb kbVar = this.f106617d;
        kbVar.f3734d.animate().setListener(null);
        md2.k4.f304092a.Q2((TextView) ((oh5.n) kbVar.f107156q).getValue());
        kbVar.f3734d.setAlpha(1.0f);
    }
}
