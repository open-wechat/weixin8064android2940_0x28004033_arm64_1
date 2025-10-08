package k32;

import wq4.ns0;
import wq4.xk2;

/* loaded from: classes.dex */
public final class c extends u0 {

    /* renamed from: e */
    public static final c f285987e = new c();

    /* renamed from: f */
    public static final String f285988f = "Finder.FinderDelFansService";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        xk2 cmdBufItem = (xk2) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 14;
    }

    @Override // k32.u0
    public String p() {
        return f285988f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        xk2 cmdBufItem = (xk2) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        cmdRef.getInteger(1);
    }
}
