package e6;

/* loaded from: classes14.dex */
public final class m extends k {
    public boolean i(Object obj) {
        if (obj == null) {
            obj = k.f218952m;
        }
        if (!k.f218951i.b(this, null, obj)) {
            return false;
        }
        k.b(this);
        return true;
    }

    public boolean j(Throwable th6) {
        th6.getClass();
        if (!k.f218951i.b(this, null, new e(th6))) {
            return false;
        }
        k.b(this);
        return true;
    }

    public boolean k(ma.a aVar) {
        e eVar;
        aVar.getClass();
        Object obj = this.f218953d;
        if (obj == null) {
            if (aVar.isDone()) {
                if (!k.f218951i.b(this, null, k.e(aVar))) {
                    return false;
                }
                k.b(this);
            } else {
                h hVar = new h(this, aVar);
                if (k.f218951i.b(this, null, hVar)) {
                    try {
                        aVar.addListener(hVar, l.INSTANCE);
                    } catch (Throwable th6) {
                        try {
                            eVar = new e(th6);
                        } catch (Throwable unused) {
                            eVar = e.f218933b;
                        }
                        k.f218951i.b(this, hVar, eVar);
                    }
                } else {
                    obj = this.f218953d;
                }
            }
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        aVar.cancel(((c) obj).f218931a);
        return false;
    }
}
