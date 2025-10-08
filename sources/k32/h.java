package k32;

import com.tencent.mm.sdk.platformtools.m2;
import gf5.xk;
import wq4.ns0;

/* loaded from: classes.dex */
public final class h extends u0 {

    /* renamed from: e */
    public static final h f286011e = new h();

    /* renamed from: f */
    public static final String f286012f = "Finder.FinderModLiveRecentWatchSetting";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        xk cmdBufItem = (xk) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 35;
    }

    @Override // k32.u0
    public String p() {
        return f286012f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        xk cmdBufItem = (xk) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        m2.j(f286012f, "opType=" + cmdBufItem.f246156d + " retCode:" + cmdRef.getInteger(1), null);
    }
}
