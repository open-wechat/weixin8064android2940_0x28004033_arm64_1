package ji5;

/* loaded from: classes2.dex */
public abstract class o {
    public static final void a(boolean z16, Number step) {
        kotlin.jvm.internal.o.g(step, "step");
        if (z16) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + step + '.');
    }
}
