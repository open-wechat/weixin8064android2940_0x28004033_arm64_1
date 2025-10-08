package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes6.dex */
public class x3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BallInfo f87838d;

    public x3(y3 y3Var, BallInfo ballInfo) {
        this.f87838d = ballInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        s.E0().c(this.f87838d);
    }
}
