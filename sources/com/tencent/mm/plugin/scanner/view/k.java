package com.tencent.mm.plugin.scanner.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.TextView;

/* loaded from: classes4.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f150580d;

    /* renamed from: e */
    public final /* synthetic */ TextView f150581e;

    /* renamed from: f */
    public final /* synthetic */ View f150582f;

    /* renamed from: g */
    public final /* synthetic */ n f150583g;

    public k(n nVar, View view, TextView textView, View view2) {
        this.f150583g = nVar;
        this.f150580d = view;
        this.f150581e = textView;
        this.f150582f = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = this.f150583g;
        if (nVar.f150594c.intValue() == 1) {
            return;
        }
        nVar.f150594c = 1;
        View view = this.f150580d;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(333L);
        animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        objectAnimatorOfFloat2.addListener(new j(this));
        animatorSet.start();
    }
}
