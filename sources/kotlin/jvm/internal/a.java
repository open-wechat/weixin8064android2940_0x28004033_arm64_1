package kotlin.jvm.internal;

import java.io.Serializable;

/* loaded from: classes8.dex */
public abstract class a implements k, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final Object f292761d;

    /* renamed from: e, reason: collision with root package name */
    public final Class f292762e;

    /* renamed from: f, reason: collision with root package name */
    public final String f292763f;

    /* renamed from: g, reason: collision with root package name */
    public final String f292764g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f292765h;

    /* renamed from: i, reason: collision with root package name */
    public final int f292766i;

    /* renamed from: m, reason: collision with root package name */
    public final int f292767m;

    public a(int i16, Object obj, Class cls, String str, String str2, int i17) {
        this.f292761d = obj;
        this.f292762e = cls;
        this.f292763f = str;
        this.f292764g = str2;
        this.f292765h = (i17 & 1) == 1;
        this.f292766i = i16;
        this.f292767m = i17 >> 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f292765h == aVar.f292765h && this.f292766i == aVar.f292766i && this.f292767m == aVar.f292767m && o.b(this.f292761d, aVar.f292761d) && o.b(this.f292762e, aVar.f292762e) && this.f292763f.equals(aVar.f292763f) && this.f292764g.equals(aVar.f292764g);
    }

    @Override // kotlin.jvm.internal.k
    public int getArity() {
        return this.f292766i;
    }

    public int hashCode() {
        Object obj = this.f292761d;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.f292762e;
        return ((((((((((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31) + this.f292763f.hashCode()) * 31) + this.f292764g.hashCode()) * 31) + (this.f292765h ? 1231 : 1237)) * 31) + this.f292766i) * 31) + this.f292767m;
    }

    public String toString() {
        return i0.f292783a.h(this);
    }
}
