package s62;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.vv1;
import wq4.xa1;

/* loaded from: classes.dex */
public final class u0 extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352236c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352236c = "LiveNoticeTriggerInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        vv1 vv1Var = new vv1();
        xa1 xa1Var = (xa1) ph5.n0.X(msgList);
        if (xa1Var != null) {
            if (!(xa1Var.getByteString(4) != null)) {
                xa1Var = null;
            }
            if (xa1Var != null) {
                com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
                byte[] bArrG = byteString != null ? byteString.g() : null;
                if (bArrG != null) {
                    try {
                        vv1Var.parseFrom(bArrG);
                    } catch (Exception e16) {
                        m2.m("safeParser", "", e16);
                    }
                }
            }
        }
        m2.j(this.f352236c, "pb = " + ah0.b0.g(vv1Var), null);
        zd2.v0 v0Var = (zd2.v0) this.f342852a.a(zd2.v0.class);
        v0Var.X4 = (v0Var.Q || v0Var.D4()) ? (FinderJumpInfo) vv1Var.getCustom(0) : null;
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20105};
    }
}
