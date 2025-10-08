package bg1;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes14.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Set f15481d;

    /* renamed from: e */
    public final /* synthetic */ int f15482e;

    public y(z zVar, Set set, int i16) {
        this.f15481d = set;
        this.f15482e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f15481d.iterator();
        while (it.hasNext()) {
            ((zf1.e) it.next()).D(this.f15482e);
        }
    }
}
