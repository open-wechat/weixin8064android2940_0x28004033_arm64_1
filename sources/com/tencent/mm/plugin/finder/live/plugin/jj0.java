package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ObjectAnimator;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;

/* loaded from: classes.dex */
public final class jj0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v72.t1 f107088d;

    /* renamed from: e */
    public final /* synthetic */ lj0 f107089e;

    public jj0(v72.t1 t1Var, lj0 lj0Var) {
        this.f107088d = t1Var;
        this.f107089e = lj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v72.t1 t1Var = this.f107088d;
        int width = t1Var.f379956d.getWidth();
        lj0 lj0Var = this.f107089e;
        boolean z16 = width > ((Number) ((oh5.n) lj0Var.f107346y).getValue()).intValue();
        HorizontalScrollView horizontalScrollView = t1Var.f379957e;
        ViewGroup.LayoutParams layoutParams = horizontalScrollView.getLayoutParams();
        oh5.g gVar = lj0Var.f107346y;
        layoutParams.width = ((Number) ((oh5.n) gVar).getValue()).intValue();
        horizontalScrollView.setLayoutParams(layoutParams);
        if (!z16) {
            ViewGroup.LayoutParams layoutParams2 = horizontalScrollView.getLayoutParams();
            layoutParams2.width = -2;
            horizontalScrollView.setLayoutParams(layoutParams2);
            return;
        }
        lj0Var.f107344w.removeMessages(1);
        ObjectAnimator objectAnimator = lj0Var.f107345x;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        int[] iArr = new int[2];
        iArr[0] = 0;
        FinderFixedTextView finderFixedTextView = t1Var.f379956d;
        int width2 = finderFixedTextView.getWidth() - ((Number) ((oh5.n) gVar).getValue()).intValue();
        iArr[1] = width2 >= 0 ? width2 : 0;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(finderFixedTextView, "scrollX", iArr);
        lj0Var.f107345x = objectAnimatorOfInt;
        if (objectAnimatorOfInt != null) {
            objectAnimatorOfInt.setDuration(1000L);
        }
        ObjectAnimator objectAnimator2 = lj0Var.f107345x;
        if (objectAnimator2 != null) {
            objectAnimator2.addListener(new ij0(lj0Var));
        }
        ObjectAnimator objectAnimator3 = lj0Var.f107345x;
        if (objectAnimator3 != null) {
            objectAnimator3.start();
        }
    }
}
