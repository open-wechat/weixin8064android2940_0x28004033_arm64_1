package kk5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public abstract class i1 {
    public static final o0 a(List list, List list2, qi5.o oVar) throws t2 {
        o0 o0VarK = v2.e(new h1(list)).k((o0) ph5.n0.V(list2), d3.f291136h);
        if (o0VarK == null) {
            o0VarK = oVar.n();
        }
        kotlin.jvm.internal.o.d(o0VarK);
        return o0VarK;
    }

    public static final o0 b(ti5.e2 e2Var) {
        kotlin.jvm.internal.o.g(e2Var, "<this>");
        ti5.m mVarE = e2Var.e();
        kotlin.jvm.internal.o.f(mVarE, "getContainingDeclaration(...)");
        if (mVarE instanceof ti5.k) {
            List parameters = ((ti5.k) mVarE).g().getParameters();
            kotlin.jvm.internal.o.f(parameters, "getParameters(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(parameters, 10));
            Iterator it = parameters.iterator();
            while (it.hasNext()) {
                c2 c2VarG = ((ti5.e2) it.next()).g();
                kotlin.jvm.internal.o.f(c2VarG, "getTypeConstructor(...)");
                arrayList.add(c2VarG);
            }
            List upperBounds = e2Var.getUpperBounds();
            kotlin.jvm.internal.o.f(upperBounds, "getUpperBounds(...)");
            return a(arrayList, upperBounds, ak5.f.e(e2Var));
        }
        if (!(mVarE instanceof ti5.n0)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List typeParameters = ((ti5.n0) mVarE).getTypeParameters();
        kotlin.jvm.internal.o.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(typeParameters, 10));
        Iterator it5 = typeParameters.iterator();
        while (it5.hasNext()) {
            c2 c2VarG2 = ((ti5.e2) it5.next()).g();
            kotlin.jvm.internal.o.f(c2VarG2, "getTypeConstructor(...)");
            arrayList2.add(c2VarG2);
        }
        List upperBounds2 = e2Var.getUpperBounds();
        kotlin.jvm.internal.o.f(upperBounds2, "getUpperBounds(...)");
        return a(arrayList2, upperBounds2, ak5.f.e(e2Var));
    }
}
