package ty1;

import java.util.Iterator;

/* loaded from: classes6.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f368053d;

    public a(b bVar) {
        this.f368053d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f368053d.f368055a.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a();
        }
    }
}
