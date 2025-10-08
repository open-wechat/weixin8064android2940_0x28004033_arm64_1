package ji5;

/* loaded from: classes12.dex */
public final class e implements f {

    /* renamed from: d, reason: collision with root package name */
    public final float f280340d;

    /* renamed from: e, reason: collision with root package name */
    public final float f280341e;

    public e(float f16, float f17) {
        this.f280340d = f16;
        this.f280341e = f17;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ji5.f
    public boolean d(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ji5.h
    public boolean e(Comparable comparable) {
        float fFloatValue = ((Number) comparable).floatValue();
        return fFloatValue >= this.f280340d && fFloatValue <= this.f280341e;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        if (!isEmpty() || !((e) obj).isEmpty()) {
            e eVar = (e) obj;
            if (!(this.f280340d == eVar.f280340d)) {
                return false;
            }
            if (!(this.f280341e == eVar.f280341e)) {
                return false;
            }
        }
        return true;
    }

    @Override // ji5.h
    public Comparable g() {
        return Float.valueOf(this.f280341e);
    }

    @Override // ji5.h
    public Comparable h() {
        return Float.valueOf(this.f280340d);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (Float.hashCode(this.f280340d) * 31) + Float.hashCode(this.f280341e);
    }

    @Override // ji5.h
    public boolean isEmpty() {
        return this.f280340d > this.f280341e;
    }

    public String toString() {
        return this.f280340d + ".." + this.f280341e;
    }
}
