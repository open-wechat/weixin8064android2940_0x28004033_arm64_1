package kotlinx.coroutines.scheduling;

/* loaded from: classes12.dex */
public final class e extends h {

    /* renamed from: f, reason: collision with root package name */
    public static final e f293255f = new e();

    public e() {
        super(n.f293261b, n.f293262c, n.f293263d, "DefaultDispatcher");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.o0
    public String toString() {
        return "Dispatchers.Default";
    }
}
