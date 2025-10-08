package rj;

import java.util.Map;

/* loaded from: classes7.dex */
public class s implements Map.Entry {

    /* renamed from: d, reason: collision with root package name */
    public final Object f346443d;

    /* renamed from: e, reason: collision with root package name */
    public Object f346444e;

    /* renamed from: f, reason: collision with root package name */
    public long f346445f = System.currentTimeMillis();

    /* renamed from: g, reason: collision with root package name */
    public int f346446g;

    public s(Object obj, Object obj2, int i16) {
        this.f346443d = obj;
        this.f346444e = obj2;
        this.f346446g = i16;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f346443d;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f346444e;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("This node is read only");
    }
}
