package jq;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q0 f281968d;

    /* renamed from: e */
    public final /* synthetic */ e0 f281969e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(q0 q0Var, e0 e0Var) {
        super(0);
        this.f281968d = q0Var;
        this.f281969e = e0Var;
    }

    @Override // di5.a
    public Object invoke() {
        q0 q0Var = this.f281968d;
        LinkedList linkedList = q0Var.f281992f;
        e0 e0Var = this.f281969e;
        if (!linkedList.contains(e0Var)) {
            q0Var.f281992f.add(e0Var);
        }
        return oh5.f0.f319900a;
    }
}
