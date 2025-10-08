package com.tencent.mm.booter;

import android.os.MessageQueue;

/* loaded from: classes9.dex */
public class r0 implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f60648d;

    public r0(u0 u0Var) {
        this.f60648d = u0Var;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        u0 u0Var = this.f60648d;
        u0Var.getClass();
        rg0.j1.i();
        rg0.j1.e().j(new t0(u0Var));
        return false;
    }
}
