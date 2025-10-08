package c2;

import a2.f1;
import a2.g1;
import a2.q0;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class n extends j {

    /* renamed from: a, reason: collision with root package name */
    public final float f19081a;

    /* renamed from: b, reason: collision with root package name */
    public final float f19082b;

    /* renamed from: c, reason: collision with root package name */
    public final int f19083c;

    /* renamed from: d, reason: collision with root package name */
    public final int f19084d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(float f16, float f17, int i16, int i17, q0 q0Var, int i18, kotlin.jvm.internal.i iVar) {
        super(null);
        f16 = (i18 & 1) != 0 ? 0.0f : f16;
        f17 = (i18 & 2) != 0 ? 4.0f : f17;
        i16 = (i18 & 4) != 0 ? 0 : i16;
        i17 = (i18 & 8) != 0 ? 0 : i17;
        this.f19081a = f16;
        this.f19082b = f17;
        this.f19083c = i16;
        this.f19084d = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (!(this.f19081a == nVar.f19081a)) {
            return false;
        }
        if (!(this.f19082b == nVar.f19082b)) {
            return false;
        }
        if (!(this.f19083c == nVar.f19083c)) {
            return false;
        }
        if (!(this.f19084d == nVar.f19084d)) {
            return false;
        }
        nVar.getClass();
        return o.b(null, null);
    }

    public int hashCode() {
        return (((((((Float.hashCode(this.f19081a) * 31) + Float.hashCode(this.f19082b)) * 31) + Integer.hashCode(this.f19083c)) * 31) + Integer.hashCode(this.f19084d)) * 31) + 0;
    }

    public String toString() {
        return "Stroke(width=" + this.f19081a + ", miter=" + this.f19082b + ", cap=" + ((Object) f1.a(this.f19083c)) + ", join=" + ((Object) g1.a(this.f19084d)) + ", pathEffect=null)";
    }
}
