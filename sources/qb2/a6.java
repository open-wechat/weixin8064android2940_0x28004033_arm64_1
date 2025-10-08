package qb2;

import wq4.td1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class a6 extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 20118) {
            return null;
        }
        td1 td1Var = new td1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        td1Var.parseFrom(byteString != null ? byteString.g() : null);
        return td1Var;
    }
}
