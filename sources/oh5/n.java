package oh5;

import java.io.Serializable;

/* loaded from: classes10.dex */
public final class n implements g, Serializable {

    /* renamed from: d */
    public di5.a f319912d;

    /* renamed from: e */
    public volatile Object f319913e;

    /* renamed from: f */
    public final Object f319914f;

    public n(di5.a initializer, Object obj, int i16, kotlin.jvm.internal.i iVar) {
        obj = (i16 & 2) != 0 ? null : obj;
        kotlin.jvm.internal.o.g(initializer, "initializer");
        this.f319912d = initializer;
        this.f319913e = a0.f319889a;
        this.f319914f = obj == null ? this : obj;
    }

    @Override // oh5.g
    public Object getValue() {
        Object objInvoke;
        Object obj = this.f319913e;
        a0 a0Var = a0.f319889a;
        if (obj != a0Var) {
            return obj;
        }
        synchronized (this.f319914f) {
            objInvoke = this.f319913e;
            if (objInvoke == a0Var) {
                di5.a aVar = this.f319912d;
                kotlin.jvm.internal.o.d(aVar);
                objInvoke = aVar.invoke();
                this.f319913e = objInvoke;
                this.f319912d = null;
            }
        }
        return objInvoke;
    }

    @Override // oh5.g
    public boolean isInitialized() {
        return this.f319913e != a0.f319889a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
