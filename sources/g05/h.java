package g05;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import kotlinx.coroutines.x0;
import zk5.u;

/* loaded from: classes9.dex */
public abstract class h {

    /* renamed from: a */
    public final l f234768a;

    public h(l stateTransform) {
        o.g(stateTransform, "stateTransform");
        this.f234768a = stateTransform;
    }

    public h2 a(x0 lifecycleScope, int i16) {
        o.g(lifecycleScope, "lifecycleScope");
        this.f234768a.getClass();
        h2 h2VarA = q2.a(i16, Integer.MAX_VALUE, u.DROP_OLDEST);
        kotlinx.coroutines.l.d(lifecycleScope, null, null, new f(this, h2VarA, null), 3, null);
        return h2VarA;
    }

    public abstract Object b(h2 h2Var, Continuation continuation);
}
