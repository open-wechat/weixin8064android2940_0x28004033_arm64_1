package n54;

import e64.c0;
import e64.o0;
import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public abstract class a {
    public static final String a(o0 o0Var) {
        o.g(o0Var, "<this>");
        c0 c0Var = o0Var.f219271o;
        if (c0Var != null) {
            return c0Var.f219048f;
        }
        return null;
    }

    public static final LinkedList b(o0 o0Var) {
        o.g(o0Var, "<this>");
        c0 c0Var = o0Var.f219271o;
        LinkedList linkedList = c0Var != null ? c0Var.f219052m : null;
        return linkedList == null ? new LinkedList() : linkedList;
    }

    public static final String c(o0 o0Var) {
        o.g(o0Var, "<this>");
        c0 c0Var = o0Var.f219271o;
        if (c0Var != null) {
            return c0Var.f219050h;
        }
        return null;
    }

    public static final String d(o0 o0Var) {
        o.g(o0Var, "<this>");
        c0 c0Var = o0Var.f219271o;
        if (c0Var != null) {
            return c0Var.f219047e;
        }
        return null;
    }

    public static final String e(o0 o0Var) {
        o.g(o0Var, "<this>");
        c0 c0Var = o0Var.f219271o;
        if (c0Var != null) {
            return c0Var.f219049g;
        }
        return null;
    }

    public static final void f(o0 o0Var, LinkedList jumpInfos) {
        o.g(o0Var, "<this>");
        o.g(jumpInfos, "jumpInfos");
        c0 c0Var = o0Var.f219271o;
        if (c0Var == null) {
            return;
        }
        c0Var.f219052m = jumpInfos;
    }

    public static final void g(o0 o0Var, String str) {
        o.g(o0Var, "<this>");
        c0 c0Var = o0Var.f219271o;
        if (c0Var == null) {
            return;
        }
        c0Var.f219047e = str;
    }
}
