package qb2;

import wq4.nw1;
import wq4.wi1;
import wq4.xa1;
import wq4.xb1;

/* loaded from: classes3.dex */
public final class n4 extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 20074) {
            return null;
        }
        xb1 xb1Var = new xb1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        xb1Var.parseFrom(byteString != null ? byteString.g() : null);
        return xb1Var;
    }

    @Override // qb2.g4, qb2.fd
    public String j() {
        String string;
        Object objB = B();
        com.tencent.mm.protobuf.e eVar = null;
        xb1 xb1Var = objB instanceof xb1 ? (xb1) objB : null;
        if (xb1Var == null) {
            return "";
        }
        int integer = xb1Var.getInteger(0);
        if (integer == 2) {
            nw1 nw1Var = new nw1();
            com.tencent.mm.protobuf.g byteString = xb1Var.getByteString(1);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG != null) {
                try {
                    nw1Var.parseFrom(bArrG);
                    eVar = nw1Var;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            if (eVar == null || (string = eVar.getString(0)) == null) {
                return "";
            }
        } else {
            if (integer != 3) {
                return "";
            }
            wi1 wi1Var = new wi1();
            com.tencent.mm.protobuf.g byteString2 = xb1Var.getByteString(1);
            byte[] bArrG2 = byteString2 != null ? byteString2.g() : null;
            if (bArrG2 != null) {
                try {
                    wi1Var.parseFrom(bArrG2);
                    eVar = wi1Var;
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
                }
            }
            if (eVar == null || (string = eVar.getString(0)) == null) {
                return "";
            }
        }
        return string;
    }
}
