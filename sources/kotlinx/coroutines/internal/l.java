package kotlinx.coroutines.internal;

/* loaded from: classes5.dex */
public abstract class l {
    public static final void a(int i16) {
        if (i16 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i16).toString());
    }
}
