package com.tencent.mm.ui.conversation;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes9.dex */
public class g3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ View f194803d;

    /* renamed from: e */
    public final /* synthetic */ ConversationListView f194804e;

    public g3(ConversationListView conversationListView, View view) {
        this.f194804e = conversationListView;
        this.f194803d = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        ConversationListView conversationListView = this.f194804e;
        this.f194803d.getGlobalVisibleRect(conversationListView.K);
        conversationListView.L.setAlpha((int) (((Float) valueAnimator.getAnimatedValue("alpha")).floatValue() * 255.0f));
        com.tencent.mm.sdk.platformtools.m2.g();
        conversationListView.postInvalidate();
    }
}
