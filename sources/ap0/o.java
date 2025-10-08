package ap0;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicInteger f8461a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8462b;

    public o(AtomicInteger requestGroupCounter, boolean z16) {
        kotlin.jvm.internal.o.g(requestGroupCounter, "requestGroupCounter");
        this.f8461a = requestGroupCounter;
        this.f8462b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.jvm.internal.o.b(this.f8461a, oVar.f8461a) && this.f8462b == oVar.f8462b;
    }

    public int hashCode() {
        return (this.f8461a.hashCode() * 31) + Boolean.hashCode(this.f8462b);
    }

    public String toString() {
        return "InvokeFromOutsideMonitor(requestGroupCounter=" + this.f8461a + ", enable=" + this.f8462b + ')';
    }
}
