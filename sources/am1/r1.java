package am1;

import android.text.style.WrapTogetherSpan;

/* loaded from: classes3.dex */
public final class r1 implements WrapTogetherSpan {

    /* renamed from: e */
    public static final q1 f4419e = new q1(null);

    /* renamed from: d */
    public final long f4420d;

    public r1(long j16) {
        this.f4420d = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r1) && this.f4420d == ((r1) obj).f4420d;
    }

    public int hashCode() {
        return Long.hashCode(this.f4420d);
    }

    public String toString() {
        return "TimestampSpan(timestamp=" + this.f4420d + ')';
    }
}
