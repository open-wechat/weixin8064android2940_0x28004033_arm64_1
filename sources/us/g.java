package us;

import bv4.n0;
import kotlin.jvm.internal.o;
import mx0.y;
import nx0.j0;
import ox0.t1;

/* loaded from: classes7.dex */
public final class g extends a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        String strA;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        int i16 = recordDataItem.f329097d;
        recordDataItem.set(i16 + 2, 31);
        y yVar = (y) n0.c(y.class);
        int i17 = simpleMsgInfo.f236587d;
        String string = simpleMsgInfo.getString(i17 + 13);
        ((t1) yVar).getClass();
        j0 j0VarA = nx0.n0.a(string);
        if (j0VarA == null || (strA = j0VarA.a()) == null) {
            strA = "";
        }
        recordDataItem.set(i16 + 0, strA);
        recordDataItem.set(i16 + 1, simpleMsgInfo.getString(i17 + 13));
        return true;
    }
}
