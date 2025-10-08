package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;

/* loaded from: classes2.dex */
public final class f5 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f124180d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f124181e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderCommentEditText f124182f;

    public f5(di5.a aVar, di5.a aVar2, FinderCommentEditText finderCommentEditText) {
        this.f124180d = aVar;
        this.f124181e = aVar2;
        this.f124182f = finderCommentEditText;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f124181e.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f124180d.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f124182f.setHint("");
    }
}
