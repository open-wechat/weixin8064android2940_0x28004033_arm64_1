package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceInput;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class d6 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f179971d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n7 f179972e;

    public d6(ViewPropertyAnimator viewPropertyAnimator, n7 n7Var) {
        this.f179971d = viewPropertyAnimator;
        this.f179972e = n7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        ViewPropertyAnimator viewPropertyAnimator = this.f179971d;
        viewPropertyAnimator.setListener(null);
        viewPropertyAnimator.setUpdateListener(null);
        n7 n7Var = this.f179972e;
        View viewH = n7Var.h();
        viewH.setOutlineProvider(new t55.a(true, false, 0.0f));
        viewH.setClipToOutline(true);
        n7Var.c().setVisibility(0);
        n7Var.f180120b.getClass();
        if (qy1.d.g().c(new RepairerConfigVoiceInput()) == 1) {
            Object value = ((oh5.n) n7Var.f180139u).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            View view = (View) value;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper$animOpen$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper$animOpen$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
