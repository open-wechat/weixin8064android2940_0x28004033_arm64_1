package mw4;

import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f307412a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f307413b;

    public i(String transitionName, Object obj) {
        o.g(transitionName, "transitionName");
        this.f307412a = transitionName;
        this.f307413b = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return o.b(this.f307412a, iVar.f307412a) && o.b(this.f307413b, iVar.f307413b);
    }

    public int hashCode() {
        int iHashCode = this.f307412a.hashCode() * 31;
        Object obj = this.f307413b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "TransitionInfo(transitionName=" + this.f307412a + ", extraInfo=" + this.f307413b + ')';
    }
}
