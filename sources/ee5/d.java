package ee5;

import java.util.Objects;

/* loaded from: classes11.dex */
public class d implements s, u {
    public d(c cVar) {
    }

    public void a(b bVar, v vVar) {
        vVar.f220811z = null;
        t tVar = bVar.f220771b;
        if (tVar.f220803e.get()) {
            return;
        }
        synchronized (tVar) {
            v vVar2 = (v) tVar.f220807i.pollFirst();
            while (vVar2 != null && vVar2.isCancelled()) {
                vVar2 = (v) tVar.f220807i.pollFirst();
            }
            if (vVar2 == null) {
                tVar.f220805g = false;
                tVar.e();
            } else {
                s sVar = tVar.f220804f;
                Objects.requireNonNull(sVar);
                vVar2.f220811z = (d) sVar;
                ((ce5.b) vVar2.f210814r).c(vVar2);
            }
        }
    }
}
