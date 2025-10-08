package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes6.dex */
public class z3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BallInfo f87850d;

    public z3(a4 a4Var, BallInfo ballInfo) {
        this.f87850d = ballInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        s.E0().b(this.f87850d);
    }
}
