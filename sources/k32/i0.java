package k32;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ma2;
import wq4.ns0;

/* loaded from: classes.dex */
public final class i0 extends u0 {

    /* renamed from: e */
    public static final i0 f286017e = new i0();

    /* renamed from: f */
    public static final String f286018f = "Finder.FinderModifyShowQQMusicSetting";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        ma2 cmdBufItem = (ma2) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 22;
    }

    @Override // k32.u0
    public String p() {
        return f286018f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        ma2 cmdBufItem = (ma2) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        m2.j(f286018f, "opType=" + cmdBufItem.getInteger(0) + " retCode:" + cmdRef.getInteger(1), null);
    }
}
