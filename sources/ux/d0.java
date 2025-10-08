package ux;

import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes7.dex */
public final class d0 extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o0 f376531b;

    public d0(o0 o0Var) {
        this.f376531b = o0Var;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "onEnterBackground", null);
        o0 o0Var = this.f376531b;
        Runnable task = o0Var.f376631i;
        kotlin.jvm.internal.o.g(task, "task");
        q3 q3Var = o0Var.f376630h;
        q3Var.removeCallbacksAndMessages(null);
        q3Var.postDelayed(task, 10000L);
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "onExitBackground", null);
        this.f376531b.f376630h.removeCallbacksAndMessages(null);
    }
}
