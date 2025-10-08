package m82;

import kotlin.jvm.internal.o;
import th5.l;

/* loaded from: classes.dex */
public final class b extends h {

    /* renamed from: b, reason: collision with root package name */
    public final Object f303333b;

    /* renamed from: c, reason: collision with root package name */
    public final l f303334c;

    public b(Object obj, l lVar) {
        super(lVar, null);
        this.f303333b = obj;
        this.f303334c = lVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f303333b, bVar.f303333b) && o.b(this.f303334c, bVar.f303334c);
    }

    public int hashCode() {
        Object obj = this.f303333b;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        l lVar = this.f303334c;
        return iHashCode + (lVar != null ? lVar.hashCode() : 0);
    }

    public String toString() {
        return "Fail(fail=" + this.f303333b + ", context=" + this.f303334c + ')';
    }
}
