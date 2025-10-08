package e1;

import i3.h;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    public final float f217667a;

    public c(float f16, i iVar) {
        this.f217667a = f16;
    }

    @Override // e1.b
    public float a(long j16, i3.f density) {
        o.g(density, "density");
        return density.Q(this.f217667a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && h.a(this.f217667a, ((c) obj).f217667a);
    }

    public int hashCode() {
        return Float.hashCode(this.f217667a);
    }

    public String toString() {
        return "CornerSize(size = " + this.f217667a + ".dp)";
    }
}
