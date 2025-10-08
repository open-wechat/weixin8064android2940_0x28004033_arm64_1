package com.tencent.mm.plugin.scanner.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.TextView;

/* loaded from: classes4.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f150587d;

    /* renamed from: e */
    public final /* synthetic */ TextView f150588e;

    /* renamed from: f */
    public final /* synthetic */ View f150589f;

    /* renamed from: g */
    public final /* synthetic */ n f150590g;

    public m(n nVar, View view, TextView textView, View view2) {
        this.f150590g = nVar;
        this.f150587d = view;
        this.f150588e = textView;
        this.f150589f = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f150587d;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(333L);
        animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        objectAnimatorOfFloat2.addListener(new l(this));
        animatorSet.start();
    }
}
