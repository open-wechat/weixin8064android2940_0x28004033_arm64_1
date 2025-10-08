package fg1;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes14.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f229039d;

    public y(c0 c0Var, Set set) {
        this.f229039d = set;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f229039d.iterator();
        while (it.hasNext()) {
            ((zf1.d) it.next()).O3();
        }
    }
}
