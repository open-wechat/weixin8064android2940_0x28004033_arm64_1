package k32;

import pp2.xa;
import wq4.ca2;
import wq4.ns0;

/* loaded from: classes2.dex */
public final class d0 extends u0 {

    /* renamed from: e, reason: collision with root package name */
    public static final d0 f285994e = new d0();

    /* renamed from: f, reason: collision with root package name */
    public static final String f285995f = "Finder.FinderModifyHelpPromotionSetting";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        ca2 cmdBufItem = (ca2) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 31;
    }

    @Override // k32.u0
    public String p() {
        return f285995f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        ca2 cmdBufItem = (ca2) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        cmdRef.getInteger(1);
        cmdBufItem.getInteger(0);
    }

    public final void s(androidx.lifecycle.y yVar, boolean z16, long j16, xa xaVar) {
        ca2 ca2Var = new ca2();
        ca2Var.set(0, Integer.valueOf(z16 ? 1 : 2));
        ca2Var.set(1, Long.valueOf(j16));
        u0.n(this, yVar, ca2Var, xaVar, false, false, 24, null);
    }
}
