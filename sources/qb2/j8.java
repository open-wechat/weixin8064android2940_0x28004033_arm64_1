package qb2;

import wq4.qd1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class j8 extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 20020) {
            return null;
        }
        qd1 qd1Var = new qd1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        qd1Var.parseFrom(byteString != null ? byteString.g() : null);
        return qd1Var;
    }
}
