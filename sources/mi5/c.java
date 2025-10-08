package mi5;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import ki5.g;
import ki5.v;
import kotlin.jvm.internal.o;
import ni5.k0;
import ni5.o4;
import ni5.q3;
import oi5.k;

/* loaded from: classes11.dex */
public abstract class c {
    public static final Field a(v vVar) {
        o.g(vVar, "<this>");
        q3 q3VarC = o4.c(vVar);
        if (q3VarC != null) {
            return (Field) q3VarC.f311755q.getValue();
        }
        return null;
    }

    public static final Method b(g gVar) {
        k kVarI;
        o.g(gVar, "<this>");
        k0 k0VarA = o4.a(gVar);
        Member memberB = (k0VarA == null || (kVarI = k0VarA.i()) == null) ? null : kVarI.b();
        if (memberB instanceof Method) {
            return (Method) memberB;
        }
        return null;
    }
}
