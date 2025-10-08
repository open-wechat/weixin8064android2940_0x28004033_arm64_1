package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import android.view.ViewPropertyAnimator;

/* loaded from: classes9.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMainUIC f142657d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(MusicMvMainUIC musicMvMainUIC) {
        super(0);
        this.f142657d = musicMvMainUIC;
    }

    @Override // di5.a
    public Object invoke() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        Object obj = this.f142657d.f142168p;
        View view = obj instanceof View ? (View) obj : null;
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null) {
            viewPropertyAnimatorAlpha.start();
        }
        return oh5.f0.f319900a;
    }
}
