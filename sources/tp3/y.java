package tp3;

/* loaded from: classes9.dex */
public final class y extends ft4.b {

    /* renamed from: b, reason: collision with root package name */
    public final String f366498b;

    /* renamed from: c, reason: collision with root package name */
    public final String f366499c;

    public y(String viewId, String str) {
        kotlin.jvm.internal.o.g(viewId, "viewId");
        this.f366498b = viewId;
        this.f366499c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.o.b(this.f366498b, yVar.f366498b) && kotlin.jvm.internal.o.b(this.f366499c, yVar.f366499c);
    }

    public int hashCode() {
        int iHashCode = this.f366498b.hashCode() * 31;
        String str = this.f366499c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "UpdatePreferenceSelectInfoAction(viewId=" + this.f366498b + ", selectInfo=" + this.f366499c + ')';
    }
}
