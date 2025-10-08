package lz1;

import java.util.Iterator;

/* loaded from: classes13.dex */
public class a implements wk.v {

    /* renamed from: a */
    public final /* synthetic */ f f301469a;

    public a(f fVar) {
        this.f301469a = fVar;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
        synchronized (this.f301469a.f301482g) {
            Iterator it = this.f301469a.f301482g.iterator();
            while (it.hasNext()) {
                wk.c cVar = (wk.c) it.next();
                if (cVar != null) {
                    cVar.a(i16, i17);
                }
            }
        }
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) {
        synchronized (this.f301469a.f301482g) {
            Iterator it = this.f301469a.f301482g.iterator();
            while (it.hasNext()) {
                wk.c cVar = (wk.c) it.next();
                if (cVar != null) {
                    cVar.b(bArr, i16);
                }
            }
        }
    }
}
