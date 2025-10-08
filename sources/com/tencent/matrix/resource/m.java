package com.tencent.matrix.resource;

import ai.a1;
import ai.b1;
import ai.c1;
import ai.y0;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import ph5.d0;
import ph5.p0;

/* loaded from: classes11.dex */
public final class m {

    /* renamed from: a */
    public final List f34375a;

    public m(List nodes) {
        kotlin.jvm.internal.o.g(nodes, "nodes");
        this.f34375a = nodes;
    }

    public final y0 a() {
        a1 a1Var;
        List<l> list = this.f34375a;
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        for (l lVar : list) {
            String str = lVar.f34373c;
            File file = MemoryUtil.f34346a;
            b1 b1Var = b1.INSTANCE_FIELD;
            int i16 = lVar.f34374d;
            if (i16 != 0) {
                if (i16 == 1) {
                    b1Var = b1.STATIC_FIELD;
                } else if (i16 != 2) {
                    if (i16 != 3) {
                        throw new IllegalArgumentException("Unsupported reference type " + i16);
                    }
                    b1Var = b1.ARRAY_ENTRY;
                }
            }
            b1 b1Var2 = b1Var;
            int i17 = lVar.f34372b;
            if (i17 == 1) {
                a1Var = a1.CLASS;
            } else if (i17 == 2) {
                a1Var = a1.ARRAY;
            } else {
                if (i17 != 3) {
                    throw new IllegalArgumentException("Unsupported object type " + i17);
                }
                a1Var = a1.OBJECT;
            }
            arrayList.add(new c1(str, b1Var2, a1Var, lVar.f34371a, null, null, p0.f327427d));
        }
        return new y0(arrayList);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof m) && kotlin.jvm.internal.o.b(this.f34375a, ((m) obj).f34375a);
        }
        return true;
    }

    public int hashCode() {
        List list = this.f34375a;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "LeakChain(nodes=" + this.f34375a + ")";
    }
}
