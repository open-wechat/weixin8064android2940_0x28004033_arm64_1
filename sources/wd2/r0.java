package wd2;

import wq4.hl4;
import wq4.rv1;

/* loaded from: classes.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f391052d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(x3 x3Var) {
        super(1);
        this.f391052d = x3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        rv1 it = (rv1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        x3 x3Var = this.f391052d;
        String str = x3Var.f391145d;
        StringBuilder sb6 = new StringBuilder("originSendType:");
        hl4 hl4Var = x3Var.f391166q1;
        sb6.append(hl4Var != null ? Integer.valueOf(hl4Var.f400889d) : null);
        sb6.append(" change send Type to: ");
        sb6.append(it.getInteger(18));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        hl4 hl4Var2 = x3Var.f391166q1;
        if (!(hl4Var2 != null && it.getInteger(18) == hl4Var2.f400889d)) {
            x3Var.i4(hl4.a(it.getInteger(18)));
            x3Var.f391157j2 = true;
            x3Var.C3();
        }
        return oh5.f0.f319900a;
    }
}
