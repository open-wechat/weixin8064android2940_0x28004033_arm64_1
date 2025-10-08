package com.tencent.mm.ui.chatting.view;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;

/* loaded from: classes7.dex */
public class o implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f190386d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMChattingListView f190387e;

    public o(MMChattingListView mMChattingListView, View view) {
        this.f190387e = mMChattingListView;
        this.f190386d = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        MMChattingListView mMChattingListView = this.f190387e;
        Rect rect = mMChattingListView.W;
        View view = this.f190386d;
        view.getGlobalVisibleRect(rect);
        mMChattingListView.W.top = view.getTop();
        mMChattingListView.W.bottom = view.getBottom();
        mMChattingListView.f190298p0.setAlpha((int) (((Float) valueAnimator.getAnimatedValue("alpha")).floatValue() * 255.0f));
        mMChattingListView.T.postInvalidate();
    }
}
