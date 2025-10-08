package ik5;

import gk5.t0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kk5.z0;
import nj5.l1;
import ti5.l2;
import ti5.w0;

/* loaded from: classes14.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f270766d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar) {
        super(0);
        this.f270766d = xVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.util.ArrayList] */
    @Override // di5.a
    public Object invoke() {
        Object o0Var;
        nk5.j jVar;
        ?? arrayList;
        x xVar = this.f270766d;
        if (!xVar.isInline() && !xVar.j0()) {
            return null;
        }
        gk5.t tVar = xVar.f270774r;
        pj5.g nameResolver = tVar.f248041b;
        q qVar = new q(tVar.f248047h);
        r rVar = new r(xVar);
        nj5.o oVar = xVar.f270767h;
        kotlin.jvm.internal.o.g(oVar, "<this>");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        pj5.k typeTable = tVar.f248043d;
        kotlin.jvm.internal.o.g(typeTable, "typeTable");
        if (oVar.F.size() > 0) {
            List<Integer> list = oVar.F;
            kotlin.jvm.internal.o.f(list, "getMultiFieldValueClassUnderlyingNameList(...)");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            for (Integer num : list) {
                kotlin.jvm.internal.o.d(num);
                arrayList2.add(t0.b(nameResolver, num.intValue()));
            }
            oh5.l lVar = new oh5.l(Integer.valueOf(oVar.I.size()), Integer.valueOf(oVar.H.size()));
            if (kotlin.jvm.internal.o.b(lVar, new oh5.l(Integer.valueOf(arrayList2.size()), 0))) {
                List<Integer> list2 = oVar.I;
                kotlin.jvm.internal.o.f(list2, "getMultiFieldValueClassUnderlyingTypeIdList(...)");
                arrayList = new ArrayList(ph5.d0.q(list2, 10));
                for (Integer num2 : list2) {
                    kotlin.jvm.internal.o.d(num2);
                    arrayList.add(typeTable.a(num2.intValue()));
                }
            } else {
                if (!kotlin.jvm.internal.o.b(lVar, new oh5.l(0, Integer.valueOf(arrayList2.size())))) {
                    throw new IllegalStateException(("class " + t0.b(nameResolver, oVar.f312217h) + " has illegal multi-field value class representation").toString());
                }
                arrayList = oVar.H;
            }
            kotlin.jvm.internal.o.d(arrayList);
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList3.add(qVar.invoke(it.next()));
            }
            o0Var = new w0(ph5.n0.X0(arrayList2, arrayList3));
        } else if ((oVar.f312215f & 8) == 8) {
            sj5.g gVarB = t0.b(nameResolver, oVar.C);
            int i16 = oVar.f312215f;
            l1 l1VarA = (i16 & 16) == 16 ? oVar.D : (i16 & 32) == 32 ? typeTable.a(oVar.E) : null;
            if ((l1VarA == null || (jVar = (nk5.j) qVar.invoke(l1VarA)) == null) && (jVar = (nk5.j) rVar.invoke(gVarB)) == null) {
                throw new IllegalStateException(("cannot determine underlying type for value class " + t0.b(nameResolver, oVar.f312217h) + " with property " + gVarB).toString());
            }
            o0Var = new ti5.o0(gVarB, jVar);
        } else {
            o0Var = null;
        }
        if (o0Var != null) {
            return o0Var;
        }
        if (xVar.f270768i.a(1, 5, 1)) {
            return null;
        }
        ti5.n0 n0VarT = xVar.t();
        if (n0VarT == null) {
            throw new IllegalStateException(("Inline class has no primary constructor: " + xVar).toString());
        }
        List listV = ((wi5.j0) n0VarT).V();
        kotlin.jvm.internal.o.f(listV, "getValueParameters(...)");
        sj5.g name = ((wi5.v) ((l2) ph5.n0.V(listV))).getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        z0 z0VarV0 = xVar.v0(name);
        if (z0VarV0 != null) {
            return new ti5.o0(name, z0VarV0);
        }
        throw new IllegalStateException(("Value class has no underlying property: " + xVar).toString());
    }
}
