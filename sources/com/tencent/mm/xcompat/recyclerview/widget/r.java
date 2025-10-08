package com.tencent.mm.xcompat.recyclerview.widget;

import android.animation.ValueAnimator;

/* loaded from: classes14.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v f201244d;

    public r(v vVar) {
        this.f201244d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        v vVar = this.f201244d;
        int i16 = vVar.A;
        ValueAnimator valueAnimator = vVar.f201307z;
        if (i16 == 1) {
            valueAnimator.cancel();
        } else if (i16 != 2) {
            return;
        }
        vVar.A = 3;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        valueAnimator.setDuration(500);
        valueAnimator.start();
    }
}
