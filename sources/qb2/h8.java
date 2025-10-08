package qb2;

import wq4.sc1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class h8 extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 20076) {
            return null;
        }
        sc1 sc1Var = new sc1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        sc1Var.parseFrom(byteString != null ? byteString.g() : null);
        return sc1Var;
    }
}
