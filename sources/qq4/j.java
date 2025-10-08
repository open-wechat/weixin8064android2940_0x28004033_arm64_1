package qq4;

import java.util.Iterator;

/* loaded from: classes3.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f339122d;

    public j(l lVar) {
        this.f339122d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        l lVar = this.f339122d;
        try {
            Iterator it = lVar.f339128g.f339132d.iterator();
            while (it.hasNext()) {
                ((gk.b) it.next()).y();
            }
            lVar.f339128g.o();
        } catch (Exception unused) {
        }
    }
}
