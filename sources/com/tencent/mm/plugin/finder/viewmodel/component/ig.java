package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;

/* loaded from: classes9.dex */
public final class ig extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pg f126671d;

    public ig(pg pgVar) {
        this.f126671d = pgVar;
    }

    @Override // k75.a
    public void a(Animator animator) {
        super.a(animator);
        pg pgVar = this.f126671d;
        pgVar.getActivity().finish();
        pgVar.getActivity().overridePendingTransition(0, 0);
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b(animation);
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "checkBackPressedAnim onAnimationEnd", null);
        pg pgVar = this.f126671d;
        pgVar.getActivity().finish();
        pgVar.getActivity().overridePendingTransition(0, 0);
    }
}
