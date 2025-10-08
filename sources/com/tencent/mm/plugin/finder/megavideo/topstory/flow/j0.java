package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f114020d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(q0 q0Var) {
        super(0);
        this.f114020d = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.lifecycle.n nVar = androidx.lifecycle.n.INITIALIZED;
        q0 q0Var = this.f114020d;
        androidx.lifecycle.b0 b0Var = q0Var.f114068f;
        androidx.lifecycle.n nVar2 = b0Var.f7280c;
        if (nVar != nVar2) {
            androidx.lifecycle.n nVar3 = androidx.lifecycle.n.RESUMED;
            androidx.lifecycle.b0 b0Var2 = q0Var.f114068f;
            if (nVar3 == nVar2) {
                b0Var.f(androidx.lifecycle.m.ON_PAUSE);
                b0Var2.f(androidx.lifecycle.m.ON_STOP);
                m2.s("MicroMsg.MegaVideoFlutterTabLifeCycle", "onDestroy called after resumed!!!", null);
            }
            b0Var2.f(androidx.lifecycle.m.ON_DESTROY);
        }
        return oh5.f0.f319900a;
    }
}
