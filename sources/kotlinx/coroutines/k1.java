package kotlinx.coroutines;

/* loaded from: classes11.dex */
public final class k1 extends RuntimeException {

    /* renamed from: d, reason: collision with root package name */
    public final th5.l f293195d;

    public k1(th5.l lVar) {
        this.f293195d = lVar;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.f293195d.toString();
    }
}
