package ri;

import java.util.Map;

/* loaded from: classes.dex */
public class y implements Map.Entry {

    /* renamed from: d, reason: collision with root package name */
    public final Object f346096d;

    /* renamed from: e, reason: collision with root package name */
    public Object f346097e;

    public y(Object obj, Object obj2) {
        this.f346096d = obj;
        this.f346097e = obj2;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f346096d;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f346097e;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        this.f346097e = obj;
        return obj;
    }

    public String toString() {
        return "Pair{f=" + this.f346096d + ", s=" + this.f346097e + '}';
    }
}
