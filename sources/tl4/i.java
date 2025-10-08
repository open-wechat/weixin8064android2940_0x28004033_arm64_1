package tl4;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f365652a;

    /* renamed from: b, reason: collision with root package name */
    public final int f365653b;

    public i(int i16, int i17) {
        this.f365652a = i16;
        this.f365653b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f365652a == iVar.f365652a && this.f365653b == iVar.f365653b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f365652a) * 31) + Integer.hashCode(this.f365653b);
    }

    public String toString() {
        return "InsertResult(pos=" + this.f365652a + ", subOffset=" + this.f365653b + ')';
    }
}
