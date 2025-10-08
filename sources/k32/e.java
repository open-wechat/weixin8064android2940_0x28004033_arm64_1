package k32;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.m92;
import wq4.ns0;

/* loaded from: classes.dex */
public final class e extends u0 {

    /* renamed from: e */
    public static final e f285996e = new e();

    /* renamed from: f */
    public static final String f285997f = "Finder.FinderModCollectionWatching";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        m92 cmdBufItem = (m92) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 34;
    }

    @Override // k32.u0
    public String p() {
        return f285997f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        m92 cmdBufItem = (m92) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        m2.j(f285997f, "retcode:" + cmdRef.getInteger(1), null);
    }
}
