package k32;

import java.util.regex.Pattern;
import wq4.ns0;
import wq4.t04;

/* loaded from: classes.dex */
public final class b extends u0 {

    /* renamed from: e */
    public static final b f285982e = new b();

    /* renamed from: f */
    public static final String f285983f = "Finder.FinderAgreeSavePhone";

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
        return 17;
    }

    @Override // k32.u0
    public String p() {
        return f285983f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        String cmdBufItem = (String) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        int integer = cmdRef.getInteger(1);
        if (kotlin.jvm.internal.o.b(cmdBufItem, "") && integer == 0) {
            k12.b bVar = k12.b.f285577e;
            q12.f fVar = new q12.f();
            t04 t04VarE = fVar.e();
            int integer2 = fVar.e().getInteger(17);
            Pattern pattern = ah0.v.f3296a;
            t04VarE.set(17, Integer.valueOf(integer2 | 8));
            bVar.B0(fVar, q12.j.f332240v);
        }
    }
}
