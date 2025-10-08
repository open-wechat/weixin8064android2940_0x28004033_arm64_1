package oh5;

/* loaded from: classes10.dex */
public abstract class h {
    public static final g a(di5.a initializer) {
        kotlin.jvm.internal.o.g(initializer, "initializer");
        return new n(initializer, null, 2, null);
    }

    public static final g b(i mode, di5.a initializer) {
        kotlin.jvm.internal.o.g(mode, "mode");
        kotlin.jvm.internal.o.g(initializer, "initializer");
        int iOrdinal = mode.ordinal();
        if (iOrdinal == 0) {
            return new n(initializer, null, 2, null);
        }
        if (iOrdinal == 1) {
            return new m(initializer);
        }
        if (iOrdinal == 2) {
            return new g0(initializer);
        }
        throw new j();
    }
}
