package kk5;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes14.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f291128a = new c();

    public final boolean a(b2 b2Var, nk5.j type, a2 supertypesPolicy) {
        kotlin.jvm.internal.o.g(b2Var, "<this>");
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(supertypesPolicy, "supertypesPolicy");
        nk5.o oVar = b2Var.f291122c;
        if (!((oVar.v(type) && !oVar.r0(type)) || oVar.R(type))) {
            b2Var.c();
            ArrayDeque arrayDeque = b2Var.f291126g;
            kotlin.jvm.internal.o.d(arrayDeque);
            Set set = b2Var.f291127h;
            kotlin.jvm.internal.o.d(set);
            arrayDeque.push(type);
            while (!arrayDeque.isEmpty()) {
                tk5.u uVar = (tk5.u) set;
                if (uVar.f365348e > 1000) {
                    throw new IllegalStateException(("Too many supertypes for type: " + type + ". Supertypes = " + ph5.n0.e0(set, null, null, null, 0, null, null, 63, null)).toString());
                }
                nk5.j jVar = (nk5.j) arrayDeque.pop();
                kotlin.jvm.internal.o.d(jVar);
                if (uVar.add(jVar)) {
                    a2 a2Var = oVar.r0(jVar) ? y1.f291230a : supertypesPolicy;
                    if (!(!kotlin.jvm.internal.o.b(a2Var, r10))) {
                        a2Var = null;
                    }
                    if (a2Var == null) {
                        continue;
                    } else {
                        Iterator it = oVar.J(oVar.x(jVar)).iterator();
                        while (it.hasNext()) {
                            nk5.j jVarA = a2Var.a(b2Var, (nk5.i) it.next());
                            if ((oVar.v(jVarA) && !oVar.r0(jVarA)) || oVar.R(jVarA)) {
                                b2Var.a();
                            } else {
                                arrayDeque.add(jVarA);
                            }
                        }
                    }
                }
            }
            b2Var.a();
            return false;
        }
        return true;
    }

    public final boolean b(b2 b2Var, nk5.j jVar, nk5.m mVar) {
        nk5.o oVar = b2Var.f291122c;
        if (oVar.y(jVar)) {
            return true;
        }
        if (oVar.r0(jVar)) {
            return false;
        }
        if (b2Var.f291121b && oVar.u(jVar)) {
            return true;
        }
        return oVar.q0(oVar.x(jVar), mVar);
    }
}
