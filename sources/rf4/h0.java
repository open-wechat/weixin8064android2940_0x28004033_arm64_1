package rf4;

/* loaded from: classes5.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f345036a;

    /* renamed from: b, reason: collision with root package name */
    public final String f345037b;

    /* renamed from: c, reason: collision with root package name */
    public final String f345038c;

    /* renamed from: d, reason: collision with root package name */
    public final String f345039d;

    public h0(String title, String wording, String cancelBtn, String confirmBtn) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(wording, "wording");
        kotlin.jvm.internal.o.g(cancelBtn, "cancelBtn");
        kotlin.jvm.internal.o.g(confirmBtn, "confirmBtn");
        this.f345036a = title;
        this.f345037b = wording;
        this.f345038c = cancelBtn;
        this.f345039d = confirmBtn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return kotlin.jvm.internal.o.b(this.f345036a, h0Var.f345036a) && kotlin.jvm.internal.o.b(this.f345037b, h0Var.f345037b) && kotlin.jvm.internal.o.b(this.f345038c, h0Var.f345038c) && kotlin.jvm.internal.o.b(this.f345039d, h0Var.f345039d);
    }

    public int hashCode() {
        return (((((this.f345036a.hashCode() * 31) + this.f345037b.hashCode()) * 31) + this.f345038c.hashCode()) * 31) + this.f345039d.hashCode();
    }

    public String toString() {
        return "HalfPageDialog(title=" + this.f345036a + ", wording=" + this.f345037b + ", cancelBtn=" + this.f345038c + ", confirmBtn=" + this.f345039d + ')';
    }
}
