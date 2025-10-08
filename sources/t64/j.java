package t64;

import aw0.m2;
import hu0.w2;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f361777d;

    public j(k kVar) {
        this.f361777d = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w2 w2VarGa = m2.ga();
        k kVar = this.f361777d;
        w2VarGa.n(kVar.f(), 0, -1, 0);
        Iterator it = kVar.f361797s.iterator();
        while (it.hasNext()) {
            ((c74.a) it.next()).l();
        }
    }
}
