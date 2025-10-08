package qb2;

import wq4.pp1;
import wq4.xa1;

/* loaded from: classes.dex */
public final class ia extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 1000068) {
            return null;
        }
        pp1 pp1Var = new pp1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        pp1Var.parseFrom(byteString != null ? byteString.g() : null);
        return pp1Var;
    }
}
