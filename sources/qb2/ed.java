package qb2;

import wq4.jp1;

/* loaded from: classes.dex */
public abstract class ed {
    public static final String a(dd ddVar) {
        jp1 jp1Var;
        kotlin.jvm.internal.o.g(ddVar, "<this>");
        StringBuilder sb6 = new StringBuilder("nickname ");
        b32.g gVar = b32.h.f11556a;
        boolean z16 = ddVar instanceof e4;
        Long lValueOf = null;
        e4 e4Var = z16 ? (e4) ddVar : null;
        b32.s1 s1VarB = gVar.b(e4Var != null ? ((zd2.v0) e4Var.l(zd2.v0.class)).f444185n : null);
        sb6.append(s1VarB != null ? s1VarB.G0() : null);
        sb6.append(", liveId ");
        e4 e4Var2 = z16 ? (e4) ddVar : null;
        if (e4Var2 != null && (jp1Var = ((zd2.x0) e4Var2.l(zd2.x0.class)).f444317q) != null) {
            lValueOf = Long.valueOf(jp1Var.getLong(0));
        }
        sb6.append(lValueOf);
        return sb6.toString();
    }
}
