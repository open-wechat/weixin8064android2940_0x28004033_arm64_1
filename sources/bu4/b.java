package bu4;

import ah0.v;
import eu4.g;
import java.util.Iterator;
import java.util.List;
import oh5.l;

/* loaded from: classes8.dex */
public abstract class b implements c {

    /* renamed from: a */
    public Object f18158a;

    /* renamed from: b */
    public long f18159b;

    @Override // bu4.c
    public void a(Object obj) {
        this.f18158a = obj;
        this.f18159b = System.currentTimeMillis();
    }

    @Override // bu4.c
    public l value() {
        boolean z16;
        try {
            List listB = b();
            if (listB != null) {
                Iterator it = listB.iterator();
                while (it.hasNext()) {
                    if (!((au4.e) it.next()).a()) {
                        z16 = false;
                        break;
                    }
                }
                z16 = true;
            } else {
                z16 = true;
            }
            return z16 ? new l(Boolean.TRUE, null) : new l(Boolean.FALSE, this.f18158a);
        } catch (Throwable unused) {
            g gVar = g.f224072a;
            v.L(g.f224073b, false, new eu4.c("seviceName.value crash:" + c(), "BaseMethodMethodCheck"), 2, null);
            return new l(Boolean.TRUE, null);
        }
    }
}
