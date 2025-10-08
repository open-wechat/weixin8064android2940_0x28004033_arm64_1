package jk5;

/* loaded from: classes10.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public final Object f280809a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.a f280810b;

    public l(Object obj, di5.a aVar) {
        this.f280809a = obj;
        this.f280810b = aVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && l.class == obj.getClass() && this.f280809a.equals(((l) obj).f280809a);
    }

    public int hashCode() {
        return this.f280809a.hashCode();
    }
}
