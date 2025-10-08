package s62;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import org.json.JSONException;
import qb2.u8;
import wq4.ux2;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class q extends r62.s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    @Override // r62.s
    public void d(LinkedList msgList) throws JSONException {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        xa1 xa1Var = (xa1) ph5.n0.i0(msgList);
        if (xa1Var != null) {
            u8 u8Var = u8.f334992a;
            ux2 ux2Var = new ux2();
            com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG == null) {
                ux2Var = null;
            } else {
                try {
                    ux2Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            u8Var.b(this.f342852a, ux2Var);
        }
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20040};
    }
}
