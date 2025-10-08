package f54;

import e64.j0;
import e64.o0;
import h64.a1;
import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public abstract class k {
    public static final j0 a(o0 o0Var) {
        o.g(o0Var, "<this>");
        LinkedList jumpInfos = o0Var.f219266g;
        o.f(jumpInfos, "jumpInfos");
        return a1.a(jumpInfos);
    }

    public static final String b(o0 o0Var) {
        o.g(o0Var, "<this>");
        LinkedList jumpInfos = o0Var.f219266g;
        o.f(jumpInfos, "jumpInfos");
        j0 j0VarA = a1.a(jumpInfos);
        if (j0VarA != null) {
            return j0VarA.f219189d;
        }
        return null;
    }
}
