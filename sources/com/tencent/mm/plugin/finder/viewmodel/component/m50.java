package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class m50 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSpeedControlUIC f127081d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f127082e;

    public m50(FinderSpeedControlUIC finderSpeedControlUIC, View view) {
        this.f127081d = finderSpeedControlUIC;
        this.f127082e = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderSpeedControlUIC finderSpeedControlUIC = this.f127081d;
        View decorView = finderSpeedControlUIC.getActivity().getWindow().getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            viewGroup.removeView(finderSpeedControlUIC.K3());
        }
        this.f127082e.animate().setListener(null).cancel();
    }
}
