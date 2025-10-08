package kotlinx.coroutines.internal;

/* loaded from: classes12.dex */
public abstract class j0 {
    public static final i0 a(Object obj) {
        if (obj == f.f293141a) {
            throw new IllegalStateException("Does not contain segment".toString());
        }
        if (obj != null) {
            return (i0) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
    }
}
