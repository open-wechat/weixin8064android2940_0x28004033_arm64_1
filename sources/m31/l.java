package m31;

/* loaded from: classes13.dex */
public class l implements o {

    /* renamed from: a */
    public final /* synthetic */ m f302164a;

    public l(m mVar) {
        this.f302164a = mVar;
    }

    @Override // m31.o
    public void onDone() {
        m mVar = this.f302164a;
        int i16 = mVar.f302165d;
        p pVar = mVar.f302169h;
        if (i16 == 0) {
            pVar.f302171g = new a(pVar);
        } else {
            int i17 = p.f302170p;
            if ((i16 & 1) > 0) {
                if ((i16 & 2) > 0) {
                    throw new IllegalArgumentException("not support live and record at same time now");
                }
            }
            if ((i16 & 2) > 0) {
                pVar.f302171g = new w(pVar);
            } else {
                if (!((i16 & 1) > 0)) {
                    throw new IllegalArgumentException("invalid flag");
                }
                pVar.f302171g = new f0(pVar);
            }
        }
        pVar.f302171g.init();
        pVar.f302171g.g(pVar.f302172h, new k(this));
    }
}
