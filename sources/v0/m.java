package v0;

/* loaded from: classes5.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final q f377516a;

    /* renamed from: b, reason: collision with root package name */
    public final l f377517b;

    public m(q endState, l endReason) {
        kotlin.jvm.internal.o.g(endState, "endState");
        kotlin.jvm.internal.o.g(endReason, "endReason");
        this.f377516a = endState;
        this.f377517b = endReason;
    }

    public String toString() {
        return "AnimationResult(endReason=" + this.f377517b + ", endState=" + this.f377516a + ')';
    }
}
