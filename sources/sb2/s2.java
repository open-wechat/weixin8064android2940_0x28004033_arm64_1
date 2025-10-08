package sb2;

import qb2.bd;
import qb2.fd;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class s2 extends p2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(r62.a liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    @Override // r62.h
    public fd d(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new bd(msg);
    }

    @Override // r62.h
    public int m() {
        return 20063;
    }
}
