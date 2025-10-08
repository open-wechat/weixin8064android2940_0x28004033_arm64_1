package d61;

/* loaded from: classes8.dex */
public final class y extends z {

    /* renamed from: a, reason: collision with root package name */
    public final Object f208354a;

    public y(Object obj) {
        super(null);
        this.f208354a = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && kotlin.jvm.internal.o.b(this.f208354a, ((y) obj).f208354a);
    }

    public int hashCode() {
        Object obj = this.f208354a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "Success(ret=" + this.f208354a + ')';
    }
}
