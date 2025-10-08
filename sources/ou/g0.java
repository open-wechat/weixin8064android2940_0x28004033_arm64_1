package ou;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes8.dex */
public final class g0 extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o0 f322388b;

    public g0(o0 o0Var) {
        this.f322388b = o0Var;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        o0 o0Var = this.f322388b;
        m2.j(o0Var.Ra(), "hy: onEnterBackground", null);
        Runnable task = o0Var.f322424n;
        kotlin.jvm.internal.o.g(task, "task");
        q3 q3Var = o0Var.f322423m;
        q3Var.removeCallbacksAndMessages(null);
        q3Var.postDelayed(task, 10000L);
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        o0 o0Var = this.f322388b;
        m2.j(o0Var.Ra(), "hy: onExitBackground", null);
        o0Var.f322423m.removeCallbacksAndMessages(null);
    }
}
