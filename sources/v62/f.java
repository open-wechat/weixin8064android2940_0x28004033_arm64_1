package v62;

import java.util.Iterator;
import java.util.List;
import ph5.b0;
import r62.q;
import r62.s;

/* loaded from: classes3.dex */
public final class f extends q {

    /* renamed from: a, reason: collision with root package name */
    public final List f379304a;

    public f(tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f379304a = b0.c(new s62.d(liveContext));
    }

    @Override // r62.q
    public boolean b(r62.b respWrapper) {
        kotlin.jvm.internal.o.g(respWrapper, "respWrapper");
        Iterator it = this.f379304a.iterator();
        while (it.hasNext()) {
            ((s) it.next()).b(respWrapper);
        }
        return true;
    }
}
