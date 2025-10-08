package k32;

import wq4.ns0;
import wq4.v92;

/* loaded from: classes.dex */
public final class f extends u0 {

    /* renamed from: e */
    public static final f f285999e = new f();

    /* renamed from: f */
    public static final String f286000f = "Finder.FinderModFeedReproduce";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        v92 cmdBufItem = (v92) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 9;
    }

    @Override // k32.u0
    public String p() {
        return f286000f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        v92 cmdBufItem = (v92) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        cmdRef.getInteger(1);
    }
}
