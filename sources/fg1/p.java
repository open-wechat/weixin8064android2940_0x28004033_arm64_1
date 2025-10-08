package fg1;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes14.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f229011d;

    public p(t tVar, Set set) {
        this.f229011d = set;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f229011d.iterator();
        while (it.hasNext()) {
            ((zf1.d) it.next()).O3();
        }
    }
}
