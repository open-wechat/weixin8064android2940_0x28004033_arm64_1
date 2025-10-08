package al5;

import java.util.concurrent.CancellationException;

/* loaded from: classes11.dex */
public final class w extends CancellationException {
    public w() {
        super("Child of the scoped flow was cancelled");
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
