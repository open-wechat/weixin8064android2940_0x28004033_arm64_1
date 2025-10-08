package com.tencent.mm.plugin.game.chatroom.view;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* loaded from: classes3.dex */
public final class h extends a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f130728d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.h3 f130729e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f130730f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f130731g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f130732h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f130733i;

    public h(l lVar, androidx.recyclerview.widget.h3 h3Var, int i16, View view, int i17, ViewPropertyAnimator viewPropertyAnimator) {
        this.f130728d = lVar;
        this.f130729e = h3Var;
        this.f130730f = i16;
        this.f130731g = view;
        this.f130732h = i17;
        this.f130733i = viewPropertyAnimator;
    }

    @Override // com.tencent.mm.plugin.game.chatroom.view.a, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        int i16 = this.f130730f;
        View view = this.f130731g;
        if (i16 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f130732h != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        this.f130733i.setListener(null);
        l lVar = this.f130728d;
        androidx.recyclerview.widget.h3 h3Var = this.f130729e;
        lVar.x(h3Var);
        lVar.f130806p.remove(h3Var);
        lVar.E();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        this.f130728d.A(this.f130729e);
    }
}
