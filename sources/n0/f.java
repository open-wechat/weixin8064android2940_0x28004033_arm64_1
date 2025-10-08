package n0;

import java.util.Iterator;

/* loaded from: classes11.dex */
public abstract class f implements Iterator, g {

    /* renamed from: d, reason: collision with root package name */
    public d f307895d;

    /* renamed from: e, reason: collision with root package name */
    public d f307896e;

    public f(d dVar, d dVar2) {
        this.f307895d = dVar2;
        this.f307896e = dVar;
    }

    @Override // n0.g
    public void a(d dVar) {
        d dVarC = null;
        if (this.f307895d == dVar && dVar == this.f307896e) {
            this.f307896e = null;
            this.f307895d = null;
        }
        d dVar2 = this.f307895d;
        if (dVar2 == dVar) {
            this.f307895d = b(dVar2);
        }
        d dVar3 = this.f307896e;
        if (dVar3 == dVar) {
            d dVar4 = this.f307895d;
            if (dVar3 != dVar4 && dVar4 != null) {
                dVarC = c(dVar3);
            }
            this.f307896e = dVarC;
        }
    }

    public abstract d b(d dVar);

    public abstract d c(d dVar);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f307896e != null;
    }

    @Override // java.util.Iterator
    public Object next() {
        d dVar = this.f307896e;
        d dVar2 = this.f307895d;
        this.f307896e = (dVar == dVar2 || dVar2 == null) ? null : c(dVar);
        return dVar;
    }
}
