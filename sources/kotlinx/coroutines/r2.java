package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* loaded from: classes10.dex */
public final class r2 extends CancellationException {

    /* renamed from: d, reason: collision with root package name */
    public final transient q2 f293224d;

    public r2(String str, Throwable th6, q2 q2Var) {
        super(str);
        this.f293224d = q2Var;
        if (th6 != null) {
            initCause(th6);
        }
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof r2) {
                r2 r2Var = (r2) obj;
                if (!kotlin.jvm.internal.o.b(r2Var.getMessage(), getMessage()) || !kotlin.jvm.internal.o.b(r2Var.f293224d, this.f293224d) || !kotlin.jvm.internal.o.b(r2Var.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        kotlin.jvm.internal.o.d(message);
        int iHashCode = ((message.hashCode() * 31) + this.f293224d.hashCode()) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.f293224d;
    }
}
