package k32;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.na2;
import wq4.ns0;

/* loaded from: classes.dex */
public final class r extends u0 {

    /* renamed from: e */
    public static final r f286044e = new r();

    /* renamed from: f */
    public static final String f286045f = "Finder.FinderModPlayHistorySetting";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        na2 cmdBufItem = (na2) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 29;
    }

    @Override // k32.u0
    public String p() {
        return f286045f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        na2 cmdBufItem = (na2) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        m2.j(f286045f, "opType=" + cmdBufItem.getInteger(0) + " retCode:" + cmdRef.getInteger(1), null);
    }
}
