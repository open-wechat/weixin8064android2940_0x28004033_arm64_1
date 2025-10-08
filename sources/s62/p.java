package s62;

import java.util.LinkedList;
import wq4.xa1;
import wq4.yd1;

/* loaded from: classes3.dex */
public final class p extends r62.s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        xa1 xa1Var = (xa1) ph5.n0.i0(msgList);
        yd1 yd1Var = new yd1();
        if (xa1Var != null) {
            if (!(xa1Var.getByteString(4) != null)) {
                xa1Var = null;
            }
            if (xa1Var != null) {
                com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
                yd1Var.parseFrom(byteString != null ? byteString.g() : null);
            }
        }
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20061};
    }
}
