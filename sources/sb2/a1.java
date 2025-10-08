package sb2;

import qb2.fd;
import qb2.x4;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class a1 extends k {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(r62.a liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    @Override // r62.h
    public fd d(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new x4(msg);
    }

    @Override // sb2.k, r62.h
    public int m() {
        return 20036;
    }
}
