package k32;

import com.tencent.mm.plugin.finder.storage.rc0;
import dz0.w6;
import wq4.la2;
import wq4.ns0;

/* loaded from: classes7.dex */
public final class r0 extends u0 {

    /* renamed from: e */
    public static final r0 f286046e = new r0();

    /* renamed from: f */
    public static final String f286047f = "Finder.FinderMsgSessionMuteSetting";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        la2 cmdBufItem = (la2) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 7;
    }

    @Override // k32.u0
    public String p() {
        return f286047f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        la2 cmdBufItem = (la2) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        if (cmdRef.getInteger(1) != 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1473L, 8L, 1L);
            return;
        }
        rc0 rc0VarPe = ((w6) bv4.n0.c(w6.class)).pe();
        String string = cmdBufItem.getString(1);
        if (string == null) {
            string = "";
        }
        rc0VarPe.d1(string, cmdBufItem.getInteger(0));
    }
}
