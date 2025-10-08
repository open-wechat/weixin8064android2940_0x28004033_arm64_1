package pp2;

/* loaded from: classes2.dex */
public final class o6 {

    /* renamed from: a, reason: collision with root package name */
    public final n6 f329533a;

    public o6(n6 autoScrollTipsStatus, int i16, kotlin.jvm.internal.i iVar) {
        autoScrollTipsStatus = (i16 & 1) != 0 ? new n6(0, false, false, 7, null) : autoScrollTipsStatus;
        kotlin.jvm.internal.o.g(autoScrollTipsStatus, "autoScrollTipsStatus");
        this.f329533a = autoScrollTipsStatus;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o6) && kotlin.jvm.internal.o.b(this.f329533a, ((o6) obj).f329533a);
    }

    public int hashCode() {
        return this.f329533a.hashCode();
    }

    public String toString() {
        return "FeedTipsStatus(autoScrollTipsStatus=" + this.f329533a + ')';
    }
}
