package qj2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import e64.u1;
import s44.o0;

/* loaded from: classes9.dex */
public final class g extends e {
    @Override // qj2.e, s44.r0
    public o0 N6(String str) {
        return new f(str, "RingtoneTextStatusService");
    }

    @Override // qj2.e
    public FinderObject b(byte[] bArr) {
        FinderObject finderObject = new FinderObject();
        if (bArr != null) {
            u1 u1Var = new u1();
            u1Var.parseFrom(bArr);
            finderObject.setId(u1Var.f219356f.f219336d);
            finderObject.setObjectNonceId(u1Var.f219356f.f219337e);
        }
        return finderObject;
    }
}
