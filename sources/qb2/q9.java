package qb2;

import wq4.mf1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class q9 extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 20113) {
            return null;
        }
        mf1 mf1Var = new mf1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        mf1Var.parseFrom(byteString != null ? byteString.g() : null);
        return mf1Var;
    }
}
