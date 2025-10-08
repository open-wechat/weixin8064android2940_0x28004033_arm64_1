package com.tencent.mm.feature.performance.adpf;

import java.util.List;

/* loaded from: classes10.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x1 f63527d;

    /* renamed from: e */
    public final /* synthetic */ x0 f63528e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(x1 x1Var, x0 x0Var) {
        super(0);
        this.f63527d = x1Var;
        this.f63528e = x0Var;
    }

    @Override // di5.a
    public Object invoke() {
        List listF = this.f63527d.f();
        x1 x1Var = this.f63527d;
        x0 x0Var = this.f63528e;
        synchronized (listF) {
            for (c70.e eVar : x1Var.f()) {
                if (eVar instanceof b) {
                    ((b) eVar).j(x0Var);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
