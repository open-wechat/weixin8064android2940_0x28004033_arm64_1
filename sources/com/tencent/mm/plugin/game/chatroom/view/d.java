package com.tencent.mm.plugin.game.chatroom.view;

import android.animation.Animator;
import android.view.View;

/* loaded from: classes3.dex */
public final class d extends a {

    /* renamed from: d */
    public final androidx.recyclerview.widget.h3 f130657d;

    /* renamed from: e */
    public final /* synthetic */ l f130658e;

    public d(l lVar, androidx.recyclerview.widget.h3 viewHolder) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        this.f130658e = lVar;
        this.f130657d = viewHolder;
    }

    @Override // com.tencent.mm.plugin.game.chatroom.view.a, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        View itemView = this.f130657d.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        m.a(itemView);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        androidx.recyclerview.widget.h3 h3Var = this.f130657d;
        View itemView = h3Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        m.a(itemView);
        l lVar = this.f130658e;
        lVar.y(h3Var);
        lVar.f130807q.remove(h3Var);
        lVar.E();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        this.f130658e.C(this.f130657d);
    }
}
