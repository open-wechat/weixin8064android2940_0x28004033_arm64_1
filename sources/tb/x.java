package tb;

import java.io.Serializable;

/* loaded from: classes6.dex */
public final class x extends s implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final Object f362945d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f362946e;

    public x(Object obj, Object obj2) {
        this.f362945d = obj;
        this.f362946e = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f362945d;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f362946e;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
