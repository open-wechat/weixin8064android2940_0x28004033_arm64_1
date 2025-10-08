package n0;

import java.util.Map;

/* loaded from: classes11.dex */
public class d implements Map.Entry {

    /* renamed from: d, reason: collision with root package name */
    public final Object f307888d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f307889e;

    /* renamed from: f, reason: collision with root package name */
    public d f307890f;

    /* renamed from: g, reason: collision with root package name */
    public d f307891g;

    public d(Object obj, Object obj2) {
        this.f307888d = obj;
        this.f307889e = obj2;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f307888d.equals(dVar.f307888d) && this.f307889e.equals(dVar.f307889e);
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f307888d;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f307889e;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return this.f307888d.hashCode() ^ this.f307889e.hashCode();
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public String toString() {
        return this.f307888d + "=" + this.f307889e;
    }
}
