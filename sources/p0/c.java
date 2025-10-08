package p0;

/* loaded from: classes11.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final y.c f323554a;

    public c(y.c cVar) {
        this.f323554a = cVar;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return ((c) obj).f323554a.asBinder().equals(this.f323554a.asBinder());
        }
        return false;
    }

    public int hashCode() {
        return this.f323554a.asBinder().hashCode();
    }
}
