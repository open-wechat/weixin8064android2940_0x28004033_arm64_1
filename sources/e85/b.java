package e85;

import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f219796d;

    public b(e eVar) {
        this.f219796d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f219796d;
        String tag = eVar.f219801e;
        o.g(tag, "tag");
        n85.c.f309425a.i(tag, "release gl environment", new Object[0]);
        l85.d dVar = eVar.f219807n;
        if (dVar != null) {
            l85.c.f296746a.c(dVar);
        }
    }
}
