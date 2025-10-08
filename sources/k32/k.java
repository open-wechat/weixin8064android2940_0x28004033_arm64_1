package k32;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ka2;
import wq4.ns0;

/* loaded from: classes.dex */
public final class k extends u0 {

    /* renamed from: e */
    public static final k f286022e = new k();

    /* renamed from: f */
    public static final String f286023f = "Finder.FinderModMessageSetting";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        ka2 cmdBufItem = (ka2) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 8;
    }

    @Override // k32.u0
    public String p() {
        return f286023f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        ka2 cmdBufItem = (ka2) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        int integer = cmdRef.getInteger(1);
        m2.j(f286023f, "opType=" + cmdBufItem.getInteger(0) + " retcode:" + integer, null);
        if (integer != 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1473L, 10L, 1L);
        }
    }
}
