package k32;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.aa2;
import wq4.ns0;

/* loaded from: classes.dex */
public final class t extends u0 {

    /* renamed from: e */
    public static final t f286054e = new t();

    /* renamed from: f */
    public static final String f286055f = "Finder.FinderModRecommendSetting";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        aa2 cmdBufItem = (aa2) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 5;
    }

    @Override // k32.u0
    public String p() {
        return f286055f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        aa2 cmdBufItem = (aa2) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        m2.j(f286055f, "retcode:" + cmdRef.getInteger(1), null);
    }
}
