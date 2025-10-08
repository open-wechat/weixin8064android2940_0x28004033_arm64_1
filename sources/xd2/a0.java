package xd2;

/* loaded from: classes3.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f422608a;

    /* renamed from: b, reason: collision with root package name */
    public final String f422609b;

    public a0(int i16, String content) {
        kotlin.jvm.internal.o.g(content, "content");
        this.f422608a = i16;
        this.f422609b = content;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f422608a == a0Var.f422608a && kotlin.jvm.internal.o.b(this.f422609b, a0Var.f422609b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f422608a) * 31) + this.f422609b.hashCode();
    }

    public String toString() {
        return "PayMicData(totalWecoin=" + this.f422608a + ", content=" + this.f422609b + ')';
    }
}
