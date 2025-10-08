package tb;

import java.util.Map;

/* loaded from: classes11.dex */
public abstract class f0 extends k0 {

    /* renamed from: d, reason: collision with root package name */
    public final Map f362914d;

    public f0(Map map) {
        map.getClass();
        this.f362914d = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f362914d.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f362914d.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f362914d.size();
    }
}
