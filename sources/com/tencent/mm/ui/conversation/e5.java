package com.tencent.mm.ui.conversation;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class e5 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o5 f194757d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f194758e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b4 f194759f;

    public e5(float f16, o5 o5Var, ViewGroup.LayoutParams layoutParams, b4 b4Var) {
        this.f194757d = o5Var;
        this.f194758e = layoutParams;
        this.f194759f = b4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = this.f194758e;
        layoutParams.height = (int) (0.0f + ((this.f194757d.f195048n - 0.0f) * fFloatValue));
        b4 b4Var = this.f194759f;
        View view = b4Var.f194572t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(fFloatValue));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/conversation/FolderHelper$getExpandAnimators$2", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/ui/conversation/FolderHelper$getExpandAnimators$2", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        b4Var.f194571s.setLayoutParams(layoutParams);
        b4Var.f194569q = layoutParams.height;
        b4Var.f194571s.requestLayout();
    }
}
