package ge4;

/* loaded from: classes5.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final i f237873a;

    public o(i tierType) {
        kotlin.jvm.internal.o.g(tierType, "tierType");
        this.f237873a = tierType;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && this.f237873a == ((o) obj).f237873a;
    }

    public int hashCode() {
        return this.f237873a.hashCode();
    }

    public String toString() {
        return "WeCoinSubscribeResultInfo(tierType=" + this.f237873a + ')';
    }
}
