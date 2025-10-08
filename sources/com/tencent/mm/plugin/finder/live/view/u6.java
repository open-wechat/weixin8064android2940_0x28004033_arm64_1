package com.tencent.mm.plugin.finder.live.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class u6 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFloatContainer f110310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f110311e;

    public u6(FinderLiveFloatContainer finderLiveFloatContainer, di5.a aVar) {
        this.f110310d = finderLiveFloatContainer;
        this.f110311e = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f110310d.bringToFront();
        di5.a aVar = this.f110311e;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f110310d.bringToFront();
        di5.a aVar = this.f110311e;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
