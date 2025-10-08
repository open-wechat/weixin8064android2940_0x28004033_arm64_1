package sb2;

import qb2.g4;
import wq4.xa1;
import wq4.zb1;

/* loaded from: classes3.dex */
public final class t2 extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 20098) {
            return null;
        }
        zb1 zb1Var = new zb1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG == null) {
            return null;
        }
        try {
            zb1Var.parseFrom(bArrG);
            return zb1Var;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            return null;
        }
    }
}
