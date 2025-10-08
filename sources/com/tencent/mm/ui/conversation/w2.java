package com.tencent.mm.ui.conversation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class w2 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f195266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f195267e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f195268f;

    public w2(u2 u2Var, y2 y2Var, View view) {
        this.f195266d = u2Var;
        this.f195267e = y2Var;
        this.f195268f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        u2 u2Var = this.f195266d;
        if (u2Var != null) {
            y2 y2Var = this.f195267e;
            y2Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationWithCacheAdapter", "[resetClickStatus]", null);
            this.f195268f.setBackgroundResource(u2Var.a() ? R.drawable.aj6 : R.drawable.f38134qp);
            y2Var.f195316e = null;
            y2Var.f195313b = null;
            y2Var.f195315d = null;
            y2Var.f195317f = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationWithCacheAdapter", "[dismissClickStatus] setBackground back!", null);
    }
}
