package hg3;

import wq4.h5;

/* loaded from: classes13.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final h5 f261474a;

    /* renamed from: b, reason: collision with root package name */
    public final ig3.f f261475b;

    public h(h5 h5Var, ig3.f fVar) {
        this.f261474a = h5Var;
        this.f261475b = fVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.o.b(this.f261474a, hVar.f261474a) && this.f261475b == hVar.f261475b;
    }

    public int hashCode() {
        h5 h5Var = this.f261474a;
        int iHashCode = (h5Var == null ? 0 : h5Var.hashCode()) * 31;
        ig3.f fVar = this.f261475b;
        return iHashCode + (fVar != null ? fVar.hashCode() : 0);
    }

    public String toString() {
        return "OutBoxData(msg=" + this.f261474a + ", status=" + this.f261475b + ')';
    }
}
