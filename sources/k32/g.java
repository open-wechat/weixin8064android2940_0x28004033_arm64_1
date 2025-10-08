package k32;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ba2;
import wq4.ns0;

/* loaded from: classes.dex */
public final class g extends u0 {

    /* renamed from: e */
    public static final g f286006e = new g();

    /* renamed from: f */
    public static final String f286007f = "Finder.FinderModHelpPromotion";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        ba2 cmdBufItem = (ba2) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 36;
    }

    @Override // k32.u0
    public String p() {
        return f286007f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        ba2 cmdBufItem = (ba2) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        m2.j(f286007f, "retCode:" + cmdRef.getInteger(1), null);
    }
}
