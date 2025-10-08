package com.tencent.mm.ui.chatting.view;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;

/* loaded from: classes7.dex */
public class q implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f190389d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMChattingListView f190390e;

    public q(MMChattingListView mMChattingListView, View view) {
        this.f190390e = mMChattingListView;
        this.f190389d = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        MMChattingListView mMChattingListView = this.f190390e;
        Rect rect = mMChattingListView.W;
        View view = this.f190389d;
        view.getGlobalVisibleRect(rect);
        mMChattingListView.W.top = view.getTop();
        mMChattingListView.W.bottom = view.getBottom();
        mMChattingListView.f190298p0.setAlpha((int) (((Float) valueAnimator.getAnimatedValue("alpha")).floatValue() * 255.0f));
        mMChattingListView.T.postInvalidate();
    }
}
