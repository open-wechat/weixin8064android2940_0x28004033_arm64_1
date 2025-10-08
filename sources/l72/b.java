package l72;

import wm4.y0;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final sm0.a f296343a;

    /* renamed from: b, reason: collision with root package name */
    public final y0 f296344b;

    public b(sm0.a process, y0 effect) {
        kotlin.jvm.internal.o.g(process, "process");
        kotlin.jvm.internal.o.g(effect, "effect");
        this.f296343a = process;
        this.f296344b = effect;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f296343a, bVar.f296343a) && kotlin.jvm.internal.o.b(this.f296344b, bVar.f296344b);
    }

    public int hashCode() {
        return (this.f296343a.hashCode() * 31) + this.f296344b.hashCode();
    }

    public String toString() {
        return "WeVisionInstance(process=" + this.f296343a + ", effect=" + this.f296344b + ')';
    }
}
