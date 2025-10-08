package gt2;

import java.util.List;

/* loaded from: classes10.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f255803d;

    /* renamed from: e */
    public final /* synthetic */ List f255804e;

    public m(n nVar, List list) {
        this.f255803d = nVar;
        this.f255804e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f255803d.f255806b;
        if (oVar != null) {
            oVar.b(this.f255804e, false);
        }
    }
}
