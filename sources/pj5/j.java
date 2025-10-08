package pj5;

import kotlin.jvm.internal.o;
import nj5.j0;
import nj5.l1;
import nj5.u0;
import nj5.y1;

/* loaded from: classes14.dex */
public abstract class j {
    public static final l1 a(l1 l1Var, k typeTable) {
        o.g(l1Var, "<this>");
        o.g(typeTable, "typeTable");
        int i16 = l1Var.f312156f;
        if ((i16 & 256) == 256) {
            return l1Var.f312166s;
        }
        if ((i16 & 512) == 512) {
            return typeTable.a(l1Var.f312167t);
        }
        return null;
    }

    public static final l1 b(j0 j0Var, k typeTable) {
        o.g(j0Var, "<this>");
        o.g(typeTable, "typeTable");
        int i16 = j0Var.f312100f;
        if ((i16 & 32) == 32) {
            return j0Var.f312107p;
        }
        if ((i16 & 64) == 64) {
            return typeTable.a(j0Var.f312108q);
        }
        return null;
    }

    public static final l1 c(j0 j0Var, k typeTable) {
        o.g(j0Var, "<this>");
        o.g(typeTable, "typeTable");
        int i16 = j0Var.f312100f;
        if ((i16 & 8) == 8) {
            l1 l1Var = j0Var.f312104m;
            o.f(l1Var, "getReturnType(...)");
            return l1Var;
        }
        if ((i16 & 16) == 16) {
            return typeTable.a(j0Var.f312105n);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function".toString());
    }

    public static final l1 d(u0 u0Var, k typeTable) {
        o.g(u0Var, "<this>");
        o.g(typeTable, "typeTable");
        int i16 = u0Var.f312336f;
        if ((i16 & 8) == 8) {
            l1 l1Var = u0Var.f312340m;
            o.f(l1Var, "getReturnType(...)");
            return l1Var;
        }
        if ((i16 & 16) == 16) {
            return typeTable.a(u0Var.f312341n);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property".toString());
    }

    public static final l1 e(y1 y1Var, k typeTable) {
        o.g(y1Var, "<this>");
        o.g(typeTable, "typeTable");
        int i16 = y1Var.f312396f;
        if ((i16 & 4) == 4) {
            l1 l1Var = y1Var.f312399i;
            o.f(l1Var, "getType(...)");
            return l1Var;
        }
        if ((i16 & 8) == 8) {
            return typeTable.a(y1Var.f312400m);
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter".toString());
    }
}
