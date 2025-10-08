package q65;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public final class g implements f {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f333512a = new LinkedList();

    @Override // q65.f
    public void a(long j16) {
        synchronized (this.f333512a) {
            Iterator it = this.f333512a.iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(j16);
            }
        }
    }

    @Override // q65.f
    public void b() {
        synchronized (this.f333512a) {
            Iterator it = this.f333512a.iterator();
            while (it.hasNext()) {
                ((f) it.next()).b();
            }
        }
    }
}
