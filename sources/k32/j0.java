package k32;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ns0;
import wq4.wd4;

/* loaded from: classes.dex */
public final class j0 extends u0 {

    /* renamed from: e */
    public static final j0 f286020e = new j0();

    /* renamed from: f */
    public static final String f286021f = "Finder.FinderModifySingleUserNotRecSetting";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        wd4 cmdBufItem = (wd4) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 27;
    }

    @Override // k32.u0
    public String p() {
        return f286021f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        wd4 cmdBufItem = (wd4) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        m2.j(f286021f, "opType=" + cmdBufItem.getInteger(0) + " retCode:" + cmdRef.getInteger(1), null);
    }
}
