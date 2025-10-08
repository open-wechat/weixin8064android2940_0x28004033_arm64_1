package com.tencent.mm.plugin.mmsight.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class b3 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ SightCaptureUI f140499d;

    public b3(SightCaptureUI sightCaptureUI) {
        this.f140499d = sightCaptureUI;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SightCaptureUI sightCaptureUI = this.f140499d;
        de5.c cVar = sightCaptureUI.f140440r1;
        if (cVar == null) {
            ((rd5.t0) rd5.t0.f344539d).B(new m2(sightCaptureUI));
        } else {
            if (cVar.isDone()) {
                ((rd5.t0) rd5.t0.f344539d).B(new m2(sightCaptureUI));
                return;
            }
            View view = sightCaptureUI.f140443t;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI$26", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI$26", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f140499d.f140439r.setEnabled(false);
    }
}
