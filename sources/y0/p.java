package y0;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.p2;
import kotlinx.coroutines.flow.q2;
import oh5.f0;

/* loaded from: classes12.dex */
public final class p implements o {

    /* renamed from: a */
    public final h2 f428560a = q2.b(0, 16, zk5.u.DROP_OLDEST, 1, null);

    public Object a(m mVar, Continuation continuation) {
        Object objEmit = ((p2) this.f428560a).emit(mVar, continuation);
        return objEmit == uh5.a.f373049d ? objEmit : f0.f319900a;
    }

    public boolean b(m interaction) {
        kotlin.jvm.internal.o.g(interaction, "interaction");
        return ((p2) this.f428560a).e(interaction);
    }
}
