package k32;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.l92;
import wq4.ns0;

/* loaded from: classes.dex */
public final class d extends u0 {

    /* renamed from: e */
    public static final d f285992e = new d();

    /* renamed from: f */
    public static final String f285993f = "Finder.FinderModBloclPosterSetting";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        l92 cmdBufItem = (l92) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 13;
    }

    @Override // k32.u0
    public String p() {
        return f285993f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        l92 cmdBufItem = (l92) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        m2.j(f285993f, "opType=" + cmdBufItem.getInteger(1) + " retcode:" + cmdRef.getInteger(1), null);
    }
}
