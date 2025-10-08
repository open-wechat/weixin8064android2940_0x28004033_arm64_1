package i1;

/* loaded from: classes12.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final float f266124a;

    /* renamed from: b, reason: collision with root package name */
    public final float f266125b;

    /* renamed from: c, reason: collision with root package name */
    public final float f266126c;

    /* renamed from: d, reason: collision with root package name */
    public final float f266127d;

    public j(float f16, float f17, float f18, float f19) {
        this.f266124a = f16;
        this.f266125b = f17;
        this.f266126c = f18;
        this.f266127d = f19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (!(this.f266124a == jVar.f266124a)) {
            return false;
        }
        if (!(this.f266125b == jVar.f266125b)) {
            return false;
        }
        if (this.f266126c == jVar.f266126c) {
            return (this.f266127d > jVar.f266127d ? 1 : (this.f266127d == jVar.f266127d ? 0 : -1)) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f266124a) * 31) + Float.hashCode(this.f266125b)) * 31) + Float.hashCode(this.f266126c)) * 31) + Float.hashCode(this.f266127d);
    }

    public String toString() {
        return "RippleAlpha(draggedAlpha=" + this.f266124a + ", focusedAlpha=" + this.f266125b + ", hoveredAlpha=" + this.f266126c + ", pressedAlpha=" + this.f266127d + ')';
    }
}
