package fg1;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes14.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f229012d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f229013e;

    public q(t tVar, Set set, int i16) {
        this.f229012d = set;
        this.f229013e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f229012d.iterator();
        while (it.hasNext()) {
            ((zf1.d) it.next()).D(this.f229013e);
        }
    }
}
