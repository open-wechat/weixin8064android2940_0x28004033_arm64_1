package qb2;

import wq4.oc1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class d7 extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 20050) {
            return null;
        }
        oc1 oc1Var = new oc1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        oc1Var.parseFrom(byteString != null ? byteString.g() : null);
        return oc1Var;
    }
}
