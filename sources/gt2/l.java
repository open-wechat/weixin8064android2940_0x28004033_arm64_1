package gt2;

import java.util.List;

/* loaded from: classes10.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f255801d;

    /* renamed from: e */
    public final /* synthetic */ List f255802e;

    public l(n nVar, List list) {
        this.f255801d = nVar;
        this.f255802e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f255801d.f255806b;
        if (oVar != null) {
            oVar.b(this.f255802e, true);
        }
    }
}
