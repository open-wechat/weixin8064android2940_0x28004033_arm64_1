package y4;

import java.util.List;

/* loaded from: classes14.dex */
public final class f extends e {

    /* renamed from: g, reason: collision with root package name */
    public final long f429423g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(long j16, long j17, long j18, long j19, boolean z16, List states) {
        super(j16, j17, j18, z16, states);
        kotlin.jvm.internal.o.g(states, "states");
        this.f429423g = j19;
    }

    @Override // y4.e, y4.d
    public boolean equals(Object obj) {
        if ((obj instanceof f) && super.equals(obj)) {
            if (this.f429423g == ((f) obj).f429423g) {
                return true;
            }
        }
        return false;
    }

    @Override // y4.e, y4.d
    public int hashCode() {
        return (super.hashCode() * 31) + Long.hashCode(this.f429423g);
    }

    @Override // y4.e
    public String toString() {
        return "FrameData(frameStartNanos=" + this.f429417a + ", frameDurationUiNanos=" + this.f429418b + ", frameDurationCpuNanos=" + this.f429421e + ", frameOverrunNanos=" + this.f429423g + ", isJank=" + this.f429419c + ", states=" + this.f429420d + ')';
    }
}
