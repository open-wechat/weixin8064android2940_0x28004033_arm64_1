package qb2;

import com.tencent.mm.R;
import wq4.a72;
import wq4.ad1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class w8 extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 20035) {
            return null;
        }
        ad1 ad1Var = new ad1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        ad1Var.parseFrom(byteString != null ? byteString.g() : null);
        return ad1Var;
    }

    @Override // qb2.g4, qb2.fd
    public String j() {
        a72 a72Var;
        Object objB = B();
        String string = null;
        ad1 ad1Var = objB instanceof ad1 ? (ad1) objB : null;
        String string2 = (ad1Var == null || (a72Var = (a72) ad1Var.getCustom(0)) == null) ? null : a72Var.getString(2);
        if (string2 != null) {
            Object objB2 = B();
            ad1 ad1Var2 = objB2 instanceof ad1 ? (ad1) objB2 : null;
            String string3 = ad1Var2 != null ? ad1Var2.getString(1) : null;
            if (string3 == null || string3.length() == 0) {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47405da0, string2);
            } else {
                Object objB3 = B();
                ad1 ad1Var3 = objB3 instanceof ad1 ? (ad1) objB3 : null;
                if (ad1Var3 != null) {
                    string = ad1Var3.getString(1);
                }
            }
            if (string != null) {
                return string;
            }
        }
        return "";
    }
}
