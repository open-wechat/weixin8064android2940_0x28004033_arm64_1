package k32;

import b32.s1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ns0;
import wq4.y92;

/* loaded from: classes2.dex */
public final class j extends u0 {

    /* renamed from: e */
    public static final j f286019e = new j();

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        y92 cmdBufItem = (y92) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 19;
    }

    @Override // k32.u0
    public String p() {
        return "Finder.FinderModMessageRedDot";
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        b32.g gVar;
        s1 s1VarB;
        y92 cmdBufItem = (y92) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        int integer = cmdRef.getInteger(1);
        m2.j("Finder.FinderModMessageRedDot", "handleUpdateResult cmdBufItem retCode:" + integer + " username:" + username + " status:" + cmdBufItem.getLong(0) + " switch:" + cmdBufItem.getInteger(1), null);
        if (integer == -1 || (s1VarB = (gVar = b32.h.f11556a).b(username)) == null) {
            return;
        }
        s1VarB.field_messageStatus = cmdBufItem.getInteger(1) == 0 ? s1VarB.field_messageStatus & (~cmdBufItem.getLong(0)) : s1VarB.field_messageStatus | cmdBufItem.getLong(0);
        f286019e.getClass();
        m2.j("Finder.FinderModMessageRedDot", "handleUpdateResult field_messageStatus" + s1VarB.field_messageStatus, null);
        gVar.o(s1VarB);
    }
}
