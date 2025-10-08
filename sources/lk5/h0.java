package lk5;

import kk5.c2;

/* loaded from: classes14.dex */
public abstract class h0 {
    public static final String a(c2 c2Var) {
        StringBuilder sb6 = new StringBuilder();
        b("type: " + c2Var, sb6);
        b("hashCode: " + c2Var.hashCode(), sb6);
        b("javaClass: " + c2Var.getClass().getCanonicalName(), sb6);
        for (ti5.m mVarI = c2Var.i(); mVarI != null; mVarI = mVarI.e()) {
            b("fqName: ".concat(vj5.s.f383640a.p(mVarI)), sb6);
            b("javaClass: " + mVarI.getClass().getCanonicalName(), sb6);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static final StringBuilder b(String str, StringBuilder sb6) {
        kotlin.jvm.internal.o.g(str, "<this>");
        sb6.append(str);
        sb6.append('\n');
        return sb6;
    }
}
