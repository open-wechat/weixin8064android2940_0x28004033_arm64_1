package gv;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes8.dex */
public final class z0 extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f256357b;

    public z0(i1 i1Var) {
        this.f256357b = i1Var;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        i1 i1Var = this.f256357b;
        m2.j(i1Var.hb(), "hy: onEnterBackground", null);
        Runnable task = i1Var.f256290n;
        kotlin.jvm.internal.o.g(task, "task");
        q3 q3Var = i1Var.f256289m;
        q3Var.removeCallbacksAndMessages(null);
        q3Var.postDelayed(task, 10000L);
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        i1 i1Var = this.f256357b;
        m2.j(i1Var.hb(), "hy: onExitBackground", null);
        i1Var.f256289m.removeCallbacksAndMessages(null);
    }
}
