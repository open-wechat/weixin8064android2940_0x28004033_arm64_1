package s62;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.ee1;
import wq4.wp0;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class h extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352199c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352199c = "LiveAudienceInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        xa1 xa1Var = (xa1) ph5.n0.i0(msgList);
        ee1 ee1Var = new ee1();
        if (xa1Var != null) {
            if (!(xa1Var.getByteString(4) != null)) {
                xa1Var = null;
            }
            if (xa1Var != null) {
                com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
                ee1Var.parseFrom(byteString != null ? byteString.g() : null);
            }
        }
        StringBuilder sb6 = new StringBuilder("from msg audience: ");
        wp0 wp0Var = (wp0) ee1Var.getCustom(0);
        sb6.append(wp0Var != null ? Integer.valueOf(wp0Var.getInteger(2)) : null);
        m2.j(this.f352199c, sb6.toString(), null);
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20097};
    }
}
