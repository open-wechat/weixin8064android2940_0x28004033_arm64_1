package us;

import bv4.n0;
import gs.m;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class i extends a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        int i16 = recordDataItem.f329097d;
        recordDataItem.set(i16 + 2, 1);
        recordDataItem.set(i16 + 1, ((m) n0.c(m.class)).Ia(simpleMsgInfo));
        return true;
    }
}
