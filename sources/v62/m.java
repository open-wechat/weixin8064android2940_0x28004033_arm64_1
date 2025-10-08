package v62;

import java.util.Iterator;
import java.util.List;
import ph5.c0;
import r62.q;
import r62.u;

/* loaded from: classes3.dex */
public final class m extends q {

    /* renamed from: a, reason: collision with root package name */
    public final List f379311a;

    public m(tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f379311a = c0.i(new t62.b(liveContext), new t62.c(liveContext));
    }

    @Override // r62.q
    public boolean b(r62.b respWrapper) {
        kotlin.jvm.internal.o.g(respWrapper, "respWrapper");
        Iterator it = this.f379311a.iterator();
        while (it.hasNext()) {
            ((u) it.next()).b(respWrapper);
        }
        return true;
    }
}
