package xn3;

import java.util.Iterator;

/* loaded from: classes13.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f425508d;

    public c(m mVar) {
        this.f425508d = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f425508d;
        Iterator it = mVar.f425563e.iterator();
        while (it.hasNext()) {
            ((ao3.f) it.next()).b();
        }
        mVar.f425563e.clear();
        Iterator it5 = mVar.f425562d.iterator();
        while (it5.hasNext()) {
            ((ao3.f) it5.next()).b();
        }
        mVar.f425562d.clear();
    }
}
