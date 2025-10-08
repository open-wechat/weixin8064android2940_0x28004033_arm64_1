package fg1;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes14.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Set f229040d;

    /* renamed from: e */
    public final /* synthetic */ int f229041e;

    public z(b0 b0Var, Set set, int i16) {
        this.f229040d = set;
        this.f229041e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f229040d.iterator();
        while (it.hasNext()) {
            ((zf1.d) it.next()).D(this.f229041e);
        }
    }
}
