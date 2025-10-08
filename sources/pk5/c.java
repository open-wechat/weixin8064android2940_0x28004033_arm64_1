package pk5;

import kk5.c2;
import kk5.d3;
import kk5.f2;
import kk5.l2;
import kk5.n2;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class c extends f2 {
    @Override // kk5.f2
    public l2 g(c2 key) {
        o.g(key, "key");
        xj5.b bVar = key instanceof xj5.b ? (xj5.b) key : null;
        if (bVar == null) {
            return null;
        }
        return bVar.getProjection().a() ? new n2(d3.f291136h, bVar.getProjection().getType()) : bVar.getProjection();
    }
}
