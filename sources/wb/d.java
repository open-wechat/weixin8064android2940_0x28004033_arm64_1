package wb;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* loaded from: classes11.dex */
public final class d implements Map.Entry {

    /* renamed from: d, reason: collision with root package name */
    public final Object f390283d;

    /* renamed from: e, reason: collision with root package name */
    public Object f390284e;

    /* renamed from: f, reason: collision with root package name */
    public final int f390285f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f390286g;

    public d(k kVar, Object obj, Object obj2, int i16) {
        this.f390286g = kVar;
        this.f390283d = obj;
        this.f390284e = obj2;
        this.f390285f = i16;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f390283d;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f390284e;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object[] objArr = this.f390286g.f390293p;
        int i16 = this.f390285f;
        Object obj2 = objArr[i16];
        Object obj3 = this.f390284e;
        if (obj2 != obj3) {
            throw new ConcurrentModificationException();
        }
        objArr[i16] = obj;
        this.f390284e = obj;
        return obj3;
    }
}
