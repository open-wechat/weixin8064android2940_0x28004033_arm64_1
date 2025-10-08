package mi5;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import ki5.g;
import ki5.h;
import ki5.m;
import ki5.q;
import ki5.v;
import kotlin.jvm.internal.o;
import ni5.k0;
import ni5.o4;
import oi5.k;

/* loaded from: classes11.dex */
public abstract class a {
    public static final boolean a(ki5.c cVar) {
        k kVarI;
        k kVarK;
        o.g(cVar, "<this>");
        if (cVar instanceof m) {
            v vVar = (v) cVar;
            Field fieldA = c.a(vVar);
            if (fieldA != null ? fieldA.isAccessible() : true) {
                Method methodB = c.b(vVar.c());
                if (methodB != null ? methodB.isAccessible() : true) {
                    Method methodB2 = c.b(((m) cVar).b());
                    if (methodB2 != null ? methodB2.isAccessible() : true) {
                        return true;
                    }
                }
            }
        } else if (cVar instanceof v) {
            v vVar2 = (v) cVar;
            Field fieldA2 = c.a(vVar2);
            if (fieldA2 != null ? fieldA2.isAccessible() : true) {
                Method methodB3 = c.b(vVar2.c());
                if (methodB3 != null ? methodB3.isAccessible() : true) {
                    return true;
                }
            }
        } else if (cVar instanceof q) {
            Field fieldA3 = c.a(((q) cVar).f());
            if (fieldA3 != null ? fieldA3.isAccessible() : true) {
                Method methodB4 = c.b((g) cVar);
                if (methodB4 != null ? methodB4.isAccessible() : true) {
                    return true;
                }
            }
        } else if (cVar instanceof h) {
            Field fieldA4 = c.a(((h) cVar).f());
            if (fieldA4 != null ? fieldA4.isAccessible() : true) {
                Method methodB5 = c.b((g) cVar);
                if (methodB5 != null ? methodB5.isAccessible() : true) {
                    return true;
                }
            }
        } else {
            if (!(cVar instanceof g)) {
                throw new UnsupportedOperationException("Unknown callable: " + cVar + " (" + cVar.getClass() + ')');
            }
            g gVar = (g) cVar;
            Method methodB6 = c.b(gVar);
            if (methodB6 != null ? methodB6.isAccessible() : true) {
                k0 k0VarA = o4.a(cVar);
                Object objB = (k0VarA == null || (kVarK = k0VarA.k()) == null) ? null : kVarK.b();
                AccessibleObject accessibleObject = objB instanceof AccessibleObject ? (AccessibleObject) objB : null;
                if (accessibleObject != null ? accessibleObject.isAccessible() : true) {
                    k0 k0VarA2 = o4.a(gVar);
                    Object objB2 = (k0VarA2 == null || (kVarI = k0VarA2.i()) == null) ? null : kVarI.b();
                    Constructor constructor = objB2 instanceof Constructor ? (Constructor) objB2 : null;
                    if (constructor != null ? constructor.isAccessible() : true) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
