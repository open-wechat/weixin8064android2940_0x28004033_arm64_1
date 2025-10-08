package qb2;

import wq4.pd1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class z5 extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        xa1 xa1Var = this.f334384a;
        if (xa1Var.getInteger(1) != 20127) {
            return null;
        }
        pd1 pd1Var = new pd1();
        com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG == null) {
            return null;
        }
        try {
            pd1Var.parseFrom(bArrG);
            return pd1Var;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            return null;
        }
    }

    @Override // qb2.fd
    public int d() {
        Object objB = B();
        pd1 pd1Var = objB instanceof pd1 ? (pd1) objB : null;
        if (pd1Var == null) {
            return 0;
        }
        pd1 pd1Var2 = pd1Var.getInteger(0) == 2 ? pd1Var : null;
        if (pd1Var2 != null) {
            return pd1Var2.getInteger(3);
        }
        return 0;
    }
}
