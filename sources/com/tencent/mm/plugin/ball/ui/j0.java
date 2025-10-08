package com.tencent.mm.plugin.ball.ui;

import com.tencent.mm.plugin.ball.view.FloatBallView;

/* loaded from: classes13.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f87886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f87887e;

    public j0(q0 q0Var, boolean z16) {
        this.f87887e = q0Var;
        this.f87886d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        FloatBallView floatBallView;
        n nVar = this.f87887e.f87929d;
        if (nVar == null || (floatBallView = nVar.f87901c) == null) {
            return;
        }
        floatBallView.n(this.f87886d, true, 2);
    }
}
