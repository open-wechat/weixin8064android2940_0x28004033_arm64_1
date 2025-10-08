package com.tencent.mm.plugin.finder.view;

import android.os.CountDownTimer;

/* loaded from: classes2.dex */
public final class p7 extends CountDownTimer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderCountDownTextView f124787a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(long j16, FinderCountDownTextView finderCountDownTextView) {
        super(j16, 1000L);
        this.f124787a = finderCountDownTextView;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        ah0.v.V(new n7(this.f124787a));
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j16) {
        ah0.v.V(new o7(this.f124787a, j16));
    }
}
