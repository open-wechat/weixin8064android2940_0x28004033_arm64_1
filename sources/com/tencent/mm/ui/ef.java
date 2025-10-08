package com.tencent.mm.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class ef extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ LinearLayout f195438d;

    /* renamed from: e */
    public final /* synthetic */ MultiTalkRoomPopupNavV2 f195439e;

    /* renamed from: f */
    public final /* synthetic */ ViewPropertyAnimator f195440f;

    public ef(LinearLayout linearLayout, MultiTalkRoomPopupNavV2 multiTalkRoomPopupNavV2, ViewPropertyAnimator viewPropertyAnimator) {
        this.f195438d = linearLayout;
        this.f195439e = multiTalkRoomPopupNavV2;
        this.f195440f = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        this.f195438d.setVisibility(8);
        View view = this.f195439e.f185418f;
        if (view != null) {
            view.setBackgroundResource(R.drawable.bce);
        }
        this.f195440f.setListener(null);
    }
}
