package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes13.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BallInfo f87744d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zh1.c0 f87745e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f87746f;

    public i0(s sVar, BallInfo ballInfo, zh1.c0 c0Var) {
        this.f87746f = sVar;
        this.f87744d = ballInfo;
        this.f87745e = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        s.C0(this.f87746f, this.f87744d, this.f87745e);
    }
}
