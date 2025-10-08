package s62;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.ca1;
import wq4.cb1;
import wq4.kp0;
import wq4.xa1;
import zd2.c6;

/* loaded from: classes3.dex */
public final class b extends r62.s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        com.tencent.mm.protobuf.g byteString;
        com.tencent.mm.protobuf.g byteString2;
        kotlin.jvm.internal.o.g(msgList, "msgList");
        xa1 xa1Var = (xa1) ph5.n0.X(msgList);
        cb1 cb1Var = new cb1();
        kp0 kp0Var = null;
        byte[] bArrG = (xa1Var == null || (byteString2 = xa1Var.getByteString(4)) == null) ? null : byteString2.g();
        if (bArrG != null) {
            try {
                cb1Var.parseFrom(bArrG);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        kp0 kp0Var2 = new kp0();
        ca1 ca1Var = (ca1) cb1Var.getCustom(0);
        byte[] bArrG2 = (ca1Var == null || (byteString = ca1Var.getByteString(0)) == null) ? null : byteString.g();
        if (bArrG2 != null) {
            try {
                kp0Var2.parseFrom(bArrG2);
                kp0Var = kp0Var2;
            } catch (Exception e17) {
                m2.m("safeParser", "", e17);
            }
        }
        ((c6) this.f342852a.a(c6.class)).K3(kp0Var);
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20088};
    }
}
