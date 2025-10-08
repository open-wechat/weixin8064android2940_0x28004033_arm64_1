package com.tencent.mm.plugin.game.model;

/* loaded from: classes6.dex */
public class t3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u3 f132044d;

    public t3(u3 u3Var) {
        this.f132044d = u3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        u3 u3Var = this.f132044d;
        NotifyGameWebviewOperationListener.d(u3Var.f132051b, u3Var.f132052c, u3Var.f132053d);
    }
}
