package mt;

import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final de5.c f306551a;

    /* renamed from: b, reason: collision with root package name */
    public final int f306552b;

    public l(de5.c task, int i16) {
        o.g(task, "task");
        this.f306551a = task;
        this.f306552b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return o.b(this.f306551a, lVar.f306551a) && this.f306552b == lVar.f306552b;
    }

    public int hashCode() {
        return (this.f306551a.hashCode() * 31) + Integer.hashCode(this.f306552b);
    }

    public String toString() {
        return super.toString() + ", priority:" + this.f306552b + ", state:" + this.f306551a.getState();
    }
}
