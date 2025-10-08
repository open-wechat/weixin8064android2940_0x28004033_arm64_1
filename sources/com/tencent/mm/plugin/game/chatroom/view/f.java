package com.tencent.mm.plugin.game.chatroom.view;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class f extends a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f130695d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f130696e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f130697f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f130698g;

    public f(l lVar, b bVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f130695d = lVar;
        this.f130696e = bVar;
        this.f130697f = viewPropertyAnimator;
        this.f130698g = view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        this.f130697f.setListener(null);
        View view = this.f130698g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/BaseItemAnimator$animateChangeImpl$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/BaseItemAnimator$animateChangeImpl$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f130698g;
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        b bVar = this.f130696e;
        androidx.recyclerview.widget.h3 h3Var = bVar.f130621a;
        l lVar = this.f130695d;
        lVar.h(h3Var);
        androidx.recyclerview.widget.h3 h3Var2 = bVar.f130621a;
        if (h3Var2 != null) {
            ArrayList arrayList2 = lVar.f130808r;
            kotlin.jvm.internal.o.d(h3Var2);
            arrayList2.remove(h3Var2);
        }
        lVar.E();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        androidx.recyclerview.widget.h3 h3Var = this.f130696e.f130621a;
        this.f130695d.getClass();
    }
}
