package com.tencent.mm.plugin.finder.view;

import android.content.res.Resources;

/* loaded from: classes2.dex */
public final class n7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderCountDownTextView f124664d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(FinderCountDownTextView finderCountDownTextView) {
        super(0);
        this.f124664d = finderCountDownTextView;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        FinderCountDownTextView finderCountDownTextView = this.f124664d;
        finderCountDownTextView.setRemainTimeMs(0L);
        di5.a countDownFinishCallback = finderCountDownTextView.getCountDownFinishCallback();
        if (countDownFinishCallback != null) {
            countDownFinishCallback.invoke();
        }
        finderCountDownTextView.c();
        return oh5.f0.f319900a;
    }
}
