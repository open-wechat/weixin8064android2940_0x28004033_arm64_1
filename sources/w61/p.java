package w61;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes8.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final p f389144d = new p();

    public p() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r1[] r1VarArrValues = r1.values();
        int iC = ph5.b1.c(r1VarArrValues.length);
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        int length = r1VarArrValues.length;
        for (int i16 = 0; i16 < length; i16++) {
            r1 r1Var = r1VarArrValues[i16];
            q1[] q1VarArrValues = q1.values();
            ArrayList arrayList = new ArrayList();
            for (q1 q1Var : q1VarArrValues) {
                if (r1Var == q1Var.f389148d) {
                    arrayList.add(q1Var);
                }
            }
            int iC2 = ph5.b1.c(ph5.d0.q(arrayList, 10));
            if (iC2 < 16) {
                iC2 = 16;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iC2);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                linkedHashMap2.put(((q1) next).f389149e, next);
            }
            linkedHashMap.put(r1Var, linkedHashMap2);
        }
        return linkedHashMap;
    }
}
