package oi5;

/* loaded from: classes14.dex */
public abstract class j {
    public static void a(k kVar, Object[] args) {
        kotlin.jvm.internal.o.g(args, "args");
        if (k0.a(kVar) == args.length) {
            return;
        }
        throw new IllegalArgumentException("Callable expects " + k0.a(kVar) + " arguments, but " + args.length + " were provided.");
    }
}
