package dq;

/* loaded from: classes10.dex */
public abstract class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f215402a;

    public u0(int i16) {
        this.f215402a = i16;
    }

    public boolean a(Object obj) {
        return equals(obj);
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof u0) && ((u0) obj).f215402a == this.f215402a;
    }
}
