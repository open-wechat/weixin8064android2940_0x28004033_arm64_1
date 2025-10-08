package q2;

import java.util.List;

/* loaded from: classes12.dex */
public final class z extends d0 {
    public z() {
        super("Undefined intrinsics block and it is required");
    }

    @Override // o2.s0
    public o2.t0 b(o2.w0 measure, List measurables, long j16) {
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        throw new IllegalStateException("Undefined measure and it is required".toString());
    }
}
