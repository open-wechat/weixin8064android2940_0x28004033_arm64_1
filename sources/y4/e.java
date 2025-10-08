package y4;

import android.view.FrameMetrics;
import java.util.List;

/* loaded from: classes14.dex */
public class e extends d {

    /* renamed from: e, reason: collision with root package name */
    public final long f429421e;

    /* renamed from: f, reason: collision with root package name */
    public FrameMetrics f429422f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(long j16, long j17, long j18, boolean z16, List states) {
        super(j16, j17, z16, states);
        kotlin.jvm.internal.o.g(states, "states");
        this.f429421e = j18;
    }

    @Override // y4.d
    public boolean equals(Object obj) {
        if ((obj instanceof e) && super.equals(obj)) {
            if (this.f429421e == ((e) obj).f429421e) {
                return true;
            }
        }
        return false;
    }

    @Override // y4.d
    public int hashCode() {
        return (super.hashCode() * 31) + Long.hashCode(this.f429421e);
    }

    public String toString() {
        return "FrameData(frameStartNanos=" + this.f429417a + ", frameDurationUiNanos=" + this.f429418b + ", frameDurationCpuNanos=" + this.f429421e + ", isJank=" + this.f429419c + ", states=" + this.f429420d + ')';
    }
}
