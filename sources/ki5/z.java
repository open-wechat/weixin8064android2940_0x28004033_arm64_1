package ki5;

/* loaded from: classes11.dex */
public final class z {

    /* renamed from: c, reason: collision with root package name */
    public static final z f290502c = new z(null, null);

    /* renamed from: a, reason: collision with root package name */
    public final a0 f290503a;

    /* renamed from: b, reason: collision with root package name */
    public final w f290504b;

    public z(a0 a0Var, w wVar) {
        String str;
        this.f290503a = a0Var;
        this.f290504b = wVar;
        if ((a0Var == null) == (wVar == null)) {
            return;
        }
        if (a0Var == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + a0Var + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f290503a == zVar.f290503a && kotlin.jvm.internal.o.b(this.f290504b, zVar.f290504b);
    }

    public int hashCode() {
        a0 a0Var = this.f290503a;
        int iHashCode = (a0Var == null ? 0 : a0Var.hashCode()) * 31;
        w wVar = this.f290504b;
        return iHashCode + (wVar != null ? wVar.hashCode() : 0);
    }

    public String toString() {
        a0 a0Var = this.f290503a;
        int i16 = a0Var == null ? -1 : y.f290501a[a0Var.ordinal()];
        if (i16 == -1) {
            return "*";
        }
        w wVar = this.f290504b;
        if (i16 == 1) {
            return String.valueOf(wVar);
        }
        if (i16 == 2) {
            return "in " + wVar;
        }
        if (i16 != 3) {
            throw new oh5.j();
        }
        return "out " + wVar;
    }
}
