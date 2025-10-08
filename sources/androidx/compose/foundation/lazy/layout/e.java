package androidx.compose.foundation.lazy.layout;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public abstract class e {
    public static final int a(d dVar, int i16) {
        kotlin.jvm.internal.o.g(dVar, "<this>");
        if (i16 >= 0) {
            b0 b0Var = (b0) dVar;
            if (i16 < b0Var.f6070c) {
                List list = b0Var.f6069b;
                int iH = ph5.c0.h(list);
                int i17 = 0;
                while (i17 < iH) {
                    int i18 = ((iH - i17) / 2) + i17;
                    ArrayList arrayList = (ArrayList) list;
                    int i19 = ((c) arrayList.get(i18)).f6071a;
                    if (i19 != i16) {
                        if (i19 < i16) {
                            i17 = i18 + 1;
                            if (i16 < ((c) arrayList.get(i17)).f6071a) {
                            }
                        } else {
                            iH = i18 - 1;
                        }
                    }
                    return i18;
                }
                return i17;
            }
        }
        throw new IndexOutOfBoundsException("Index " + i16 + ", size " + ((b0) dVar).f6070c);
    }
}
