package vb5;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final int f380893a;

    /* renamed from: b, reason: collision with root package name */
    public final int f380894b;

    /* renamed from: c, reason: collision with root package name */
    public final int f380895c;

    public u(int i16, int i17, int i18) {
        this.f380893a = i16;
        this.f380894b = i17;
        this.f380895c = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f380893a == uVar.f380893a && this.f380894b == uVar.f380894b && this.f380895c == uVar.f380895c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f380893a) * 31) + Integer.hashCode(this.f380894b)) * 31) + Integer.hashCode(this.f380895c);
    }

    public String toString() {
        return "ShowBoxConfig(textSize=" + this.f380893a + ", tagHeight=" + this.f380894b + ", paddingHorizontal=" + this.f380895c + ')';
    }
}
