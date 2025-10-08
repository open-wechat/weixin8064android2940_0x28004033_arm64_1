package s62;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.wb1;
import wq4.xa1;
import zd2.t4;

/* loaded from: classes.dex */
public final class l0 extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352213c;

    /* renamed from: d, reason: collision with root package name */
    public int f352214d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352213c = "LiveHotCommentMsgInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        xa1 xa1Var = (xa1) ph5.n0.i0(msgList);
        wb1 wb1Var = new wb1();
        if (xa1Var != null) {
            if (!(xa1Var.getByteString(4) != null)) {
                xa1Var = null;
            }
            if (xa1Var != null) {
                com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
                wb1Var.parseFrom(byteString != null ? byteString.g() : null);
            }
        }
        if (this.f352214d == wb1Var.getInteger(0)) {
            return;
        }
        this.f352214d = wb1Var.getInteger(0);
        m2.j(this.f352213c, "receive hot comment msg:" + ah0.b0.g(wb1Var), null);
        ((t4) this.f342852a.a(t4.class)).f444101y.postValue(wb1Var);
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20082};
    }
}
