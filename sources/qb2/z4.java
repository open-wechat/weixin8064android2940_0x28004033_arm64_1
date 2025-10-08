package qb2;

import wq4.xa1;
import wq4.xc1;

/* loaded from: classes.dex */
public final class z4 extends g4 {

    /* renamed from: b, reason: collision with root package name */
    public final xc1 f335186b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(xc1 info, xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f335186b = info;
    }

    @Override // qb2.fd
    public Object B() {
        return null;
    }

    @Override // qb2.fd
    public int d() {
        return this.f335186b.getInteger(2);
    }
}
