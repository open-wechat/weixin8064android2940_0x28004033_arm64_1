package ap2;

/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f8492a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8493b;

    public b0(String choiceName, int i16) {
        kotlin.jvm.internal.o.g(choiceName, "choiceName");
        this.f8492a = choiceName;
        this.f8493b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return kotlin.jvm.internal.o.b(this.f8492a, b0Var.f8492a) && this.f8493b == b0Var.f8493b;
    }

    public int hashCode() {
        return (this.f8492a.hashCode() * 31) + Integer.hashCode(this.f8493b);
    }

    public String toString() {
        return "VoteChoiceItem(choiceName=" + this.f8492a + ", choiceCount=" + this.f8493b + ')';
    }
}
