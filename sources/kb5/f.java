package kb5;

import java.io.Serializable;
import l.o;

/* loaded from: classes11.dex */
public final class f implements Serializable {

    /* renamed from: d */
    public final e f288286d;

    /* renamed from: e */
    public final o f288287e;

    public f(String[] strArr, o oVar) {
        if (strArr == null) {
            throw new IllegalArgumentException("ips".concat(" can not be null"));
        }
        if (oVar == null) {
            throw new IllegalArgumentException("stat".concat(" can not be null"));
        }
        this.f288286d = new e(strArr);
        this.f288287e = oVar;
    }

    public String toString() {
        return "LookupResult{ipSet=" + this.f288286d + ", stat=" + this.f288287e + '}';
    }

    public f(e eVar, o oVar) {
        if (eVar == null) {
            throw new IllegalArgumentException("ipSet".concat(" can not be null"));
        }
        if (oVar != null) {
            this.f288286d = eVar;
            this.f288287e = oVar;
            return;
        }
        throw new IllegalArgumentException("stat".concat(" can not be null"));
    }
}
