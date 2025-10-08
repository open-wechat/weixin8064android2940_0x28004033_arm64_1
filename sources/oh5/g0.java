package oh5;

import java.io.Serializable;

/* loaded from: classes10.dex */
public final class g0 implements g, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public di5.a f319901d;

    /* renamed from: e, reason: collision with root package name */
    public Object f319902e;

    public g0(di5.a initializer) {
        kotlin.jvm.internal.o.g(initializer, "initializer");
        this.f319901d = initializer;
        this.f319902e = a0.f319889a;
    }

    @Override // oh5.g
    public Object getValue() {
        if (this.f319902e == a0.f319889a) {
            di5.a aVar = this.f319901d;
            kotlin.jvm.internal.o.d(aVar);
            this.f319902e = aVar.invoke();
            this.f319901d = null;
        }
        return this.f319902e;
    }

    @Override // oh5.g
    public boolean isInitialized() {
        return this.f319902e != a0.f319889a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
