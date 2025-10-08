package qb2;

import wq4.eb1;
import wq4.xa1;

/* loaded from: classes.dex */
public final class tc extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 20120) {
            return null;
        }
        eb1 eb1Var = new eb1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        eb1Var.parseFrom(byteString != null ? byteString.g() : null);
        return eb1Var;
    }
}
