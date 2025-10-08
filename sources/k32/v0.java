package k32;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.np2;
import wq4.ns0;

/* loaded from: classes.dex */
public final class v0 extends u0 {

    /* renamed from: e */
    public static final v0 f286064e = new v0();

    /* renamed from: f */
    public static final String f286065f = "Finder.FinderSwitchAccountSetting";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        np2 cmdBufItem = (np2) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 21;
    }

    @Override // k32.u0
    public String p() {
        return f286065f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        np2 cmdBufItem = (np2) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        m2.j(f286065f, "[handleUpdateResult], retCode:" + cmdRef.getInteger(1) + ", username: " + cmdBufItem.getString(0), null);
    }
}
