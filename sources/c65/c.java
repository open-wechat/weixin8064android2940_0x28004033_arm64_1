package c65;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class c implements b, a {

    /* renamed from: d, reason: collision with root package name */
    public final List f19820d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public boolean f19821e = true;

    @Override // c65.a
    public synchronized void dead() {
        if (this.f19821e) {
            Iterator it = ((ArrayList) this.f19820d).iterator();
            while (it.hasNext()) {
                a aVar = (a) ((WeakReference) it.next()).get();
                if (aVar != null) {
                    aVar.dead();
                }
            }
            ((ArrayList) this.f19820d).clear();
            this.f19821e = false;
        }
    }

    @Override // c65.b
    public synchronized void keep(a aVar) {
        if (!this.f19821e) {
            nh5.a.d(null, aVar);
            aVar.dead();
        } else {
            ((ArrayList) this.f19820d).add(new WeakReference(aVar));
        }
    }
}
