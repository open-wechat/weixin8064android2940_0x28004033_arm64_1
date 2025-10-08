package qb2;

import wq4.lc1;
import wq4.rc1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class x6 extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        com.tencent.mm.protobuf.f lc1Var;
        int type = getType();
        xa1 xa1Var = this.f334384a;
        if (type == 20090) {
            lc1Var = new lc1();
            com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG == null) {
                return null;
            }
            try {
                lc1Var.parseFrom(bArrG);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                return null;
            }
        } else {
            if (type != 20091) {
                return null;
            }
            lc1Var = new rc1();
            com.tencent.mm.protobuf.g byteString2 = xa1Var.getByteString(4);
            byte[] bArrG2 = byteString2 != null ? byteString2.g() : null;
            if (bArrG2 == null) {
                return null;
            }
            try {
                lc1Var.parseFrom(bArrG2);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
                return null;
            }
        }
        return lc1Var;
    }
}
