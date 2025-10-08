package pj5;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import nj5.k1;
import nj5.l1;
import nj5.v1;
import ph5.c0;
import ph5.d0;
import uj5.x0;

/* loaded from: classes14.dex */
public final class k {

    /* renamed from: a */
    public final List f327832a;

    public k(v1 typeTable) {
        o.g(typeTable, "typeTable");
        List list = typeTable.f312361f;
        int i16 = 0;
        if ((typeTable.f312360e & 1) == 1) {
            int i17 = typeTable.f312362g;
            o.f(list, "getTypeList(...)");
            ArrayList arrayList = new ArrayList(d0.q(list, 10));
            for (Object obj : list) {
                int i18 = i16 + 1;
                if (i16 < 0) {
                    c0.p();
                    throw null;
                }
                l1 l1VarD = (l1) obj;
                if (i16 >= i17) {
                    l1VarD.getClass();
                    k1 k1VarM = l1.m(l1VarD);
                    k1VarM.f312137g |= 2;
                    k1VarM.f312139i = true;
                    l1VarD = k1VarM.d();
                    if (!l1VarD.isInitialized()) {
                        throw new x0(l1VarD);
                    }
                }
                arrayList.add(l1VarD);
                i16 = i18;
            }
            list = arrayList;
        }
        o.f(list, "run(...)");
        this.f327832a = list;
    }

    public final l1 a(int i16) {
        return (l1) this.f327832a.get(i16);
    }
}
