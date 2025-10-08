package fk2;

import java.util.LinkedList;
import wq4.u06;

/* loaded from: classes2.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x0 f230665d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(x0 x0Var) {
        super(0);
        this.f230665d = x0Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        x0 x0Var = this.f230665d;
        x0Var.E0();
        d4 d4Var = x0Var.f230680v;
        if (d4Var != null) {
            d4Var.J(x0Var.f230522o);
            x0Var.B0(d4Var);
            u06 u06VarD = d4.f230249p0.d(d4Var, x0Var.f230518h);
            linkedList.add(u06VarD);
            x0Var.D0(d4Var, u06VarD, false);
        }
        x0Var.f230680v = null;
        if (!linkedList.isEmpty()) {
            x0Var.f230679u.addAll(linkedList);
            x0Var.A0();
        }
        return oh5.f0.f319900a;
    }
}
