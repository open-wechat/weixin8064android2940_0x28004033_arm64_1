package qb2;

import wq4.od1;
import wq4.xa1;

/* loaded from: classes.dex */
public final class ba extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 20123) {
            return null;
        }
        od1 od1Var = new od1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        od1Var.parseFrom(byteString != null ? byteString.g() : null);
        return od1Var;
    }
}
