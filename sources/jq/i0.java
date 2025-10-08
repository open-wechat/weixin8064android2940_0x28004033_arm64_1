package jq;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f281937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f281938e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(k0 k0Var, e0 e0Var) {
        super(0);
        this.f281937d = k0Var;
        this.f281938e = e0Var;
    }

    @Override // di5.a
    public Object invoke() {
        k0 k0Var = this.f281937d;
        LinkedList linkedList = k0Var.f281958k;
        e0 e0Var = this.f281938e;
        if (!linkedList.contains(e0Var)) {
            k0Var.f281958k.add(e0Var);
        }
        return oh5.f0.f319900a;
    }
}
