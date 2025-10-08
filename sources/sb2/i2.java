package sb2;

import qb2.fd;
import qb2.vc;
import wq4.ku1;

/* loaded from: classes3.dex */
public final class i2 extends p2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(r62.a liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    @Override // r62.h
    public fd e(ku1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new vc(msg);
    }

    @Override // r62.h
    public int m() {
        return 10001;
    }
}
