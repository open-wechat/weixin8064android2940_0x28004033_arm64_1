package us;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import dw0.u0;
import dw0.x0;
import ht.o0;
import jt.c1;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class k extends a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        u0 u0Var = new u0(simpleMsgInfo.getString(simpleMsgInfo.f236587d + 13));
        int i16 = recordDataItem.f329097d;
        recordDataItem.set(i16 + 2, 1);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(a3.j(R.string.f46572zm));
        sb6.append(' ');
        ((o0) ((c1) n0.c(c1.class))).getClass();
        sb6.append((int) Math.ceil(x0.m(u0Var.f216729b)));
        sb6.append('\"');
        recordDataItem.set(i16 + 1, sb6.toString());
        return true;
    }
}
