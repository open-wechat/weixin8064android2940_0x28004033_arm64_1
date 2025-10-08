package k32;

import pp2.xa;
import wq4.ha2;
import wq4.ns0;

/* loaded from: classes.dex */
public final class h0 extends u0 {

    /* renamed from: e, reason: collision with root package name */
    public static final h0 f286013e = new h0();

    /* renamed from: f, reason: collision with root package name */
    public static final String f286014f = "Finder.FinderModifyMentionSetting";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        ha2 cmdBufItem = (ha2) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 33;
    }

    @Override // k32.u0
    public String p() {
        return f286014f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        ha2 cmdBufItem = (ha2) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        cmdRef.getInteger(1);
        cmdBufItem.getInteger(0);
    }

    public final void s(androidx.lifecycle.y yVar, int i16, long j16, String str, xa xaVar) {
        ha2 ha2Var = new ha2();
        ha2Var.set(0, Integer.valueOf(i16));
        ha2Var.set(2, Long.valueOf(j16));
        ha2Var.set(1, str);
        u0.n(this, yVar, ha2Var, xaVar, false, false, 24, null);
    }
}
