package sp;

import ah0.v;

/* loaded from: classes10.dex */
public final class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f357789d;

    public j(m mVar) {
        this.f357789d = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar;
        m mVar = this.f357789d;
        if (mVar.f357805l) {
            c cVar = mVar.f357804k;
            Runnable runnable = mVar.f357808o;
            if (cVar != null && (dVar = cVar.f357778d) != null && dVar.f357779b == -1) {
                ((h) runnable).run();
            }
            v.B(runnable);
            mVar.b();
            mVar.f357796c = 0L;
            mVar.f357795b = "";
            mVar.f357800g = null;
            f fVar = mVar.f357811r;
            if (fVar != null) {
                p pVar = ((o) fVar).f357813a.f357819f;
            }
            if (fVar != null) {
                n nVar = ((o) fVar).f357813a.f357816c;
                nVar.getClass();
                nVar.f357812a.remove(mVar);
            }
        }
    }
}
