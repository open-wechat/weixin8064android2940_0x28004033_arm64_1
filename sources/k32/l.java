package k32;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ht6;
import wq4.ns0;

/* loaded from: classes.dex */
public final class l extends u0 {

    /* renamed from: e */
    public static final l f286025e = new l();

    /* renamed from: f */
    public static final String f286026f = "Finder.FinderModOverSeaAgree";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        String cmdBufItem = (String) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        byte[] bytes = cmdBufItem.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        return com.tencent.mm.protobuf.g.b(bytes);
    }

    @Override // k32.u0
    public int o() {
        return 15;
    }

    @Override // k32.u0
    public String p() {
        return f286026f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        String cmdBufItem = (String) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        int integer = cmdRef.getInteger(1);
        m2.j(f286026f, "retcode:" + integer, null);
        if (kotlin.jvm.internal.o.b(cmdBufItem, "") && integer == 0) {
            k12.b bVar = k12.b.f285577e;
            ht6 ht6Var = (ht6) bVar.u1().d().getCustom(7);
            if (ht6Var == null) {
                ht6Var = new ht6();
            }
            ht6Var.set(0, 0);
            q12.f fVar = new q12.f();
            fVar.d().set(7, ht6Var);
            bVar.B0(fVar, q12.j.f332243y);
        }
    }
}
