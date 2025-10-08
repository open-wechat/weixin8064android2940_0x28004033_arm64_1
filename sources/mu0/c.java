package mu0;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class c implements c4.g {

    /* renamed from: a */
    public final /* synthetic */ d f306920a;

    public c(d dVar) {
        this.f306920a = dVar;
    }

    @Override // c4.g
    public final void onCancel() {
        d dVar = this.f306920a;
        synchronized (dVar.f306922b) {
            Iterator it = dVar.f306922b.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
    }
}
