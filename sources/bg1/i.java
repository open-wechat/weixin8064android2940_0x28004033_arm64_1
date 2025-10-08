package bg1;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes14.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f15455d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f15456e;

    public i(e eVar, Set set, int i16) {
        this.f15455d = set;
        this.f15456e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f15455d.iterator();
        while (it.hasNext()) {
            ((zf1.e) it.next()).D(this.f15456e);
        }
    }
}
