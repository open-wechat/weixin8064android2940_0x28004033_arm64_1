package com.tencent.mm.plugin.ball.ui;

import com.tencent.mm.plugin.ball.view.FloatBallView;

/* loaded from: classes13.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f87889d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f87890e;

    public k0(q0 q0Var, float f16) {
        this.f87890e = q0Var;
        this.f87889d = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        FloatBallView floatBallView;
        n nVar = this.f87890e.f87929d;
        if (nVar == null || (floatBallView = nVar.f87901c) == null || !nVar.f87908j) {
            return;
        }
        floatBallView.setFloatBallAlpha(this.f87889d);
    }
}
