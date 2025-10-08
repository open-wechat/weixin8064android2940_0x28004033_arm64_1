package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes6.dex */
public class k4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BallInfo f87767d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f87768e;

    public k4(j4 j4Var, BallInfo ballInfo, boolean z16) {
        this.f87767d = ballInfo;
        this.f87768e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        BallInfo ballInfo = this.f87767d;
        ballInfo.M.f87677m = 15;
        h.d(ballInfo, this.f87768e);
    }
}
