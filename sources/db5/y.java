package db5;

/* loaded from: classes5.dex */
public final class y {

    /* renamed from: b, reason: collision with root package name */
    public static final y f209892b = new y(null, 1, null);

    /* renamed from: a, reason: collision with root package name */
    public final a0 f209893a;

    public y(a0 panToScaleTransformer, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 1) != 0) {
            a0.f209846a.getClass();
            panToScaleTransformer = z.f209895b;
        }
        kotlin.jvm.internal.o.g(panToScaleTransformer, "panToScaleTransformer");
        this.f209893a = panToScaleTransformer;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && kotlin.jvm.internal.o.b(this.f209893a, ((y) obj).f209893a);
    }

    public int hashCode() {
        return ((t) this.f209893a).f209885b;
    }

    public String toString() {
        return "OneFingerScaleSpec(panToScaleTransformer=" + this.f209893a + ')';
    }
}
