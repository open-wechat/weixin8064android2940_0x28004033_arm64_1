package com.tencent.mm.plugin.finder.convert;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f99120d;

    public w(View view) {
        this.f99120d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnimatorSet animatorSet = new AnimatorSet();
        View view = this.f99120d;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", -is4.a.f(view.getContext(), R.dimen.f36526d7), 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        animatorSet.setDuration(350L);
        lw4.h hVar = lw4.h.f301234a;
        objectAnimatorOfFloat2.setInterpolator(hVar.b());
        objectAnimatorOfFloat.setInterpolator(hVar.b());
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.addListener(new v(view));
        animatorSet.start();
    }
}
