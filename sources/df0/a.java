package df0;

import com.tencent.mm.ipcinvoker.extension.l;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.z9;
import kotlin.jvm.internal.o;
import ze0.c;

/* loaded from: classes.dex */
public abstract class a {
    public static final /* synthetic */ void a(r rVar) {
        o.g(rVar, "<this>");
        rVar.a(IPCVoid.f64407d);
    }

    public static final /* synthetic */ void b(Object obj, j invoke, r rVar) {
        o.g(invoke, "invoke");
        nh5.a.g("invokeclass: " + invoke.getClass(), c.a(invoke.getClass()));
        l.a(z9.f182649a, obj, invoke.getClass(), rVar);
    }

    public static /* synthetic */ void c(Object obj, j jVar, r rVar, int i16, Object obj2) {
        if ((i16 & 4) != 0) {
            rVar = null;
        }
        b(obj, jVar, rVar);
    }

    public static final Object d(Object obj, k0 invoke) {
        o.g(invoke, "invoke");
        nh5.a.g(null, c.a(invoke.getClass()));
        return l.b(z9.f182649a, obj, invoke.getClass());
    }
}
