package ce5;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public abstract class b implements k {

    /* renamed from: d */
    public final AtomicBoolean f23275d = new AtomicBoolean(false);

    public abstract a b();

    public de5.c c(de5.l lVar) {
        if (this.f23275d.get()) {
            rd5.o.f344521a.b(lVar.getKey(), lVar.f210815s, getName(), true);
            return null;
        }
        if (!lVar.isCancelled()) {
            b().a(lVar);
            return lVar;
        }
        rd5.o.f344523c.w(getName(), "[BasePool#input] task=%s pool=%s", lVar.getKey() + "#" + lVar.f210815s, getName());
        return null;
    }
}
