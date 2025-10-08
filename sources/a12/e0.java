package a12;

/* loaded from: classes3.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f444a;

    /* renamed from: b, reason: collision with root package name */
    public final int f445b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f446c;

    public e0(String content, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(content, "content");
        this.f444a = content;
        this.f445b = i16;
        this.f446c = z16;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return kotlin.jvm.internal.o.b(this.f444a, e0Var.f444a) && this.f445b == e0Var.f445b;
    }

    public int hashCode() {
        return (((this.f444a.hashCode() * 31) + this.f445b) * 31) + Boolean.hashCode(this.f446c);
    }

    public String toString() {
        return "PanelInfo(content=" + this.f444a + ", type=" + this.f445b + ", canCancel=" + this.f446c + ')';
    }
}
