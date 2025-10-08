package wi1;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes4.dex */
public final class l {

    /* renamed from: a */
    public static final l f392195a = new l();

    public final boolean a(c type, b oldContext, b newContext) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(oldContext, "oldContext");
        kotlin.jvm.internal.o.g(newContext, "newContext");
        StringBuilder sb6 = new StringBuilder("check context, type:");
        sb6.append(type);
        sb6.append(", oldContext: ");
        sb6.append("loginUin:" + oldContext.f392189a);
        sb6.append(", newContext:");
        sb6.append("loginUin:" + newContext.f392189a);
        m2.j("MicroMsg.BizSchemeUtil", sb6.toString(), null);
        int iOrdinal = type.ordinal();
        if (iOrdinal == 0) {
            return oldContext.a() && newContext.a() && kotlin.jvm.internal.o.b(oldContext.f392189a, newContext.f392189a);
        }
        if (iOrdinal != 1) {
            return iOrdinal == 2;
        }
        m2.j("MicroMsg.BizSchemeUtil", "oldContext.loginUin:" + oldContext.f392189a + ", newContext.loginUin:" + newContext.f392189a, null);
        return (oldContext.a() || newContext.a()) ? false : true;
    }

    public final b b() {
        String strJ;
        b bVar = new b();
        if (j1.b().n()) {
            strJ = j1.b().j();
            kotlin.jvm.internal.o.f(strJ, "getUinString(...)");
        } else {
            strJ = "";
        }
        bVar.f392189a = strJ;
        return bVar;
    }
}
