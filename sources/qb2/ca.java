package qb2;

import wq4.ud1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class ca extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 20014) {
            return null;
        }
        ud1 ud1Var = new ud1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        ud1Var.parseFrom(byteString != null ? byteString.g() : null);
        return ud1Var;
    }
}
