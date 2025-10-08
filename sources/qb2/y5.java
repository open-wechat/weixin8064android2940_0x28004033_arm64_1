package qb2;

import wq4.hc1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class y5 extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 20047) {
            return null;
        }
        hc1 hc1Var = new hc1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG != null) {
            try {
                hc1Var.parseFrom(bArrG);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        return hc1Var;
    }
}
