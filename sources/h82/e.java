package h82;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f259822a;

    public e(String f_tips_icon_png) {
        kotlin.jvm.internal.o.g(f_tips_icon_png, "f_tips_icon_png");
        this.f259822a = f_tips_icon_png;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && kotlin.jvm.internal.o.b(this.f259822a, ((e) obj).f259822a);
    }

    public int hashCode() {
        return this.f259822a.hashCode();
    }

    public String toString() {
        return "TipsIconStatus(f_tips_icon_png=" + this.f259822a + ')';
    }
}
