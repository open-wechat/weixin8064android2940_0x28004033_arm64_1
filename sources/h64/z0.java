package h64;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class z0 {

    /* renamed from: a */
    public static final z0 f259495a = new z0();

    /* renamed from: b */
    public static final HashMap f259496b = new HashMap();

    public final s44.r0 a(String str) {
        s44.r0 r0Var = (s44.r0) f259496b.get(str);
        if (r0Var == null && str != null) {
            Iterable<zq.q> iterableAll = ((zq.c) zq.g.f(s44.r0.class)).all();
            kotlin.jvm.internal.o.f(iterableAll, "all(...)");
            for (zq.q qVar : iterableAll) {
                if (qVar.hasKey(str)) {
                    return (s44.r0) qVar.get();
                }
            }
        }
        return r0Var;
    }

    public final s44.o0 b(String str) {
        try {
            s44.r0 r0VarA = a(str);
            if (r0VarA != null) {
                return r0VarA.N6(str);
            }
            return null;
        } catch (Throwable th6) {
            m2.n("MicroMsg.TextStatus.StatusThirdShareManager", th6, "customps err", new Object[0]);
            return null;
        }
    }
}
