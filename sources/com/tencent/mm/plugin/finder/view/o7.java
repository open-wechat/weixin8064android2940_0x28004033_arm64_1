package com.tencent.mm.plugin.finder.view;

import android.content.res.Resources;

/* loaded from: classes2.dex */
public final class o7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderCountDownTextView f124722d;

    /* renamed from: e */
    public final /* synthetic */ long f124723e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(FinderCountDownTextView finderCountDownTextView, long j16) {
        super(0);
        this.f124722d = finderCountDownTextView;
        this.f124723e = j16;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        FinderCountDownTextView finderCountDownTextView = this.f124722d;
        if (finderCountDownTextView.getTotalCountDownMs() != 0) {
            finderCountDownTextView.setRemainTimeMs(this.f124723e);
            if (finderCountDownTextView.getRemainTimeMs() < finderCountDownTextView.getPreloadRemainMs()) {
                di5.a countDownPreloadCallback = finderCountDownTextView.getCountDownPreloadCallback();
                if (countDownPreloadCallback != null) {
                    countDownPreloadCallback.invoke();
                }
                finderCountDownTextView.setPreloadRemainMs(0L);
            }
            finderCountDownTextView.c();
        }
        return oh5.f0.f319900a;
    }
}
