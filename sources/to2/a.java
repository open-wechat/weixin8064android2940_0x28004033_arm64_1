package to2;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class a implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final int f366164d;

    /* renamed from: e, reason: collision with root package name */
    public final long f366165e;

    /* renamed from: f, reason: collision with root package name */
    public int f366166f;

    /* renamed from: g, reason: collision with root package name */
    public long f366167g;

    public a(int i16, long j16) {
        this.f366164d = i16;
        this.f366165e = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f366164d == aVar.f366164d && this.f366165e == aVar.f366165e;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f366164d) * 31) + Long.hashCode(this.f366165e);
    }

    public String toString() {
        return "Item(scene=" + this.f366164d + ", feedId=" + this.f366165e + ')';
    }
}
