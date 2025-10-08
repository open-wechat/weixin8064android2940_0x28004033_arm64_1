package u2;

import java.util.ArrayList;
import java.util.List;
import q2.c1;

/* loaded from: classes12.dex */
public abstract class p0 {
    public static final q2.w a(q2.w wVar, di5.l predicate) {
        kotlin.jvm.internal.o.g(wVar, "<this>");
        kotlin.jvm.internal.o.g(predicate, "predicate");
        if (((Boolean) predicate.invoke(wVar)).booleanValue()) {
            return wVar;
        }
        List listK = wVar.k();
        int size = listK.size();
        for (int i16 = 0; i16 < size; i16++) {
            q2.w wVarA = a((q2.w) listK.get(i16), predicate);
            if (wVarA != null) {
                return wVarA;
            }
        }
        return null;
    }

    public static final List b(q2.w wVar, List list) {
        List listT0;
        kotlin.jvm.internal.o.g(wVar, "<this>");
        kotlin.jvm.internal.o.g(list, "list");
        if (!wVar.x()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        List listK = wVar.k();
        int size = listK.size();
        for (int i16 = 0; i16 < size; i16++) {
            q2.w wVar2 = (q2.w) listK.get(i16);
            if (wVar2.x()) {
                arrayList.add(new f(wVar, wVar2));
            }
        }
        try {
            f.f369009h = c.Stripe;
            listT0 = ph5.n0.T0(arrayList);
            ph5.g0.s(listT0);
        } catch (IllegalArgumentException unused) {
            f.f369009h = c.Location;
            listT0 = ph5.n0.T0(arrayList);
            ph5.g0.s(listT0);
        }
        ArrayList arrayList2 = new ArrayList(listT0.size());
        int size2 = listT0.size();
        for (int i17 = 0; i17 < size2; i17++) {
            arrayList2.add(((f) listT0.get(i17)).f369011e);
        }
        int size3 = arrayList2.size();
        for (int i18 = 0; i18 < size3; i18++) {
            q2.w wVar3 = (q2.w) arrayList2.get(i18);
            m mVarD = y.d(wVar3);
            if (mVarD != null) {
                list.add(mVarD);
            } else {
                b(wVar3, list);
            }
        }
        return list;
    }

    public static final c1 c(q2.w wVar) {
        c1 c1Var;
        kotlin.jvm.internal.o.g(wVar, "<this>");
        m mVarC = y.c(wVar);
        if (mVarC == null) {
            mVarC = y.d(wVar);
        }
        return (mVarC == null || (c1Var = mVarC.f332453d) == null) ? wVar.I : c1Var;
    }
}
