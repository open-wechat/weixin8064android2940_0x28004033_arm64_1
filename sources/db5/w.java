package db5;

/* loaded from: classes14.dex */
public final class w implements n {
    public w(float f16) {
    }

    @Override // db5.n
    public long a(long j16, long j17) {
        return wa5.s.a(1.0f, 1.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        ((w) obj).getClass();
        return Float.compare(1.0f, 1.0f) == 0;
    }

    public int hashCode() {
        return Float.hashCode(1.0f);
    }

    public String toString() {
        return "FixedScale(value=1.0)";
    }
}
