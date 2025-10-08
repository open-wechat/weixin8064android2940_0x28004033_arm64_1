package com.tencent.mm.plugin.game.chatroom.view;

import android.animation.Animator;
import android.view.View;

/* loaded from: classes3.dex */
public final class c extends a {

    /* renamed from: d, reason: collision with root package name */
    public final androidx.recyclerview.widget.h3 f130642d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f130643e;

    public c(l lVar, androidx.recyclerview.widget.h3 viewHolder) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        this.f130643e = lVar;
        this.f130642d = viewHolder;
    }

    @Override // com.tencent.mm.plugin.game.chatroom.view.a, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        View itemView = this.f130642d.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        m.a(itemView);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        androidx.recyclerview.widget.h3 h3Var = this.f130642d;
        View itemView = h3Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        m.a(itemView);
        l lVar = this.f130643e;
        lVar.h(h3Var);
        lVar.f130805o.remove(h3Var);
        lVar.E();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        this.f130643e.getClass();
    }
}
