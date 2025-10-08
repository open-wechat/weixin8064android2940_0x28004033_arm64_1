package m82;

import kotlin.jvm.internal.o;
import th5.l;

/* loaded from: classes.dex */
public final class i extends h {

    /* renamed from: b, reason: collision with root package name */
    public final Object f303345b;

    /* renamed from: c, reason: collision with root package name */
    public final l f303346c;

    public i(Object obj, l lVar) {
        super(lVar, null);
        this.f303345b = obj;
        this.f303346c = lVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return o.b(this.f303345b, iVar.f303345b) && o.b(this.f303346c, iVar.f303346c);
    }

    public int hashCode() {
        Object obj = this.f303345b;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        l lVar = this.f303346c;
        return iHashCode + (lVar != null ? lVar.hashCode() : 0);
    }

    public String toString() {
        return "Success(suc=" + this.f303345b + ", context=" + this.f303346c + ')';
    }
}
