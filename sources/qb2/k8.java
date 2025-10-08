package qb2;

import wq4.vd1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class k8 extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 20019) {
            return null;
        }
        vd1 vd1Var = new vd1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        vd1Var.parseFrom(byteString != null ? byteString.g() : null);
        return vd1Var;
    }
}
