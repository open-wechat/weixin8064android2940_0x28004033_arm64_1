package qb2;

import wq4.ak1;
import wq4.xa1;

/* loaded from: classes.dex */
public final class j extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 1000067) {
            return null;
        }
        ak1 ak1Var = new ak1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        ak1Var.parseFrom(byteString != null ? byteString.g() : null);
        return ak1Var;
    }
}
