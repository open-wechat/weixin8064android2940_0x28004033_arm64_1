package s62;

import java.util.LinkedList;
import md2.k4;
import qb2.nc;
import wq4.pb1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class a extends r62.s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        if (k4.f304092a.A1()) {
            xa1 xa1Var = (xa1) ph5.n0.X(msgList);
            pb1 pb1Var = new pb1();
            if (xa1Var != null) {
                if (!(xa1Var.getByteString(4) != null)) {
                    xa1Var = null;
                }
                if (xa1Var != null) {
                    com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
                    pb1Var.parseFrom(byteString != null ? byteString.g() : null);
                }
            }
            if (pb1Var.getInteger(0) == 2) {
                nc ncVar = nc.f334681a;
                com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
                if (k0Var != null) {
                    aj0.c.e(k0Var, aj0.b.f3790o3, null, 2, null);
                }
            }
        }
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20045};
    }
}
