package pb1;

import nb1.l;
import nb1.m;
import ph5.z;

/* loaded from: classes8.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f326346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f326347e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f326348f;

    public a(m mVar, b bVar, l lVar) {
        this.f326346d = mVar;
        this.f326347e = bVar;
        this.f326348f = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = m.PORTRAIT;
        l lVar = this.f326348f;
        b bVar = this.f326347e;
        m mVar2 = this.f326346d;
        if (mVar2 == mVar) {
            bVar.f326350a.setSoftOrientation("portrait");
            if (lVar != null) {
                lVar.a(bVar.a(), bVar.a() == mVar2);
                return;
            }
            return;
        }
        int i16 = b.f326349b;
        m[] mVarArr = m.f309628n;
        if (z.E(mVarArr, mVar2)) {
            bVar.f326350a.setSoftOrientation("landscape");
            if (lVar != null) {
                lVar.a(bVar.a(), z.E(mVarArr, bVar.a()));
                return;
            }
            return;
        }
        if (mVar2 == m.UNSPECIFIED) {
            bVar.f326350a.setSoftOrientation("auto");
            if (lVar != null) {
                lVar.a(bVar.a(), true);
                return;
            }
            return;
        }
        bVar.f326350a.setSoftOrientation("portrait");
        if (lVar != null) {
            lVar.a(bVar.a(), bVar.a() == mVar2);
        }
    }
}
