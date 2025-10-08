package oh5;

import java.io.Serializable;

/* loaded from: classes3.dex */
public final class c implements g, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final Object f319891d;

    public c(Object obj) {
        this.f319891d = obj;
    }

    @Override // oh5.g
    public Object getValue() {
        return this.f319891d;
    }

    @Override // oh5.g
    public boolean isInitialized() {
        return true;
    }

    public String toString() {
        return String.valueOf(this.f319891d);
    }
}
