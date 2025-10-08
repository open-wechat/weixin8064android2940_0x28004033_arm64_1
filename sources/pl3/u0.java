package pl3;

import java.util.Comparator;
import wq4.ad5;

/* loaded from: classes10.dex */
public final class u0 implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        ad5 ad5Var = (ad5) obj;
        ad5 ad5Var2 = (ad5) obj2;
        if (ad5Var == null || ad5Var2 == null) {
            return 0;
        }
        int i16 = kotlin.jvm.internal.o.i(ad5Var.f394680r, ad5Var2.f394680r);
        if (i16 != 0) {
            return i16;
        }
        String str = ad5Var.f394670e;
        String name = ad5Var2.f394670e;
        kotlin.jvm.internal.o.f(name, "name");
        return str.compareTo(name);
    }
}
