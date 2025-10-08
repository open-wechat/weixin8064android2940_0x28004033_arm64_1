package pc;

import kotlin.jvm.internal.i;

/* loaded from: classes10.dex */
public final class c {
    public c(i iVar) {
    }

    public final d a() {
        d dVar = d.f326508d;
        if (dVar == null) {
            synchronized (this) {
                dVar = d.f326508d;
                if (dVar == null) {
                    dVar = new d(null);
                    d.f326508d = dVar;
                }
            }
        }
        return dVar;
    }
}
