package al5;

import java.util.concurrent.CancellationException;

/* loaded from: classes12.dex */
public final class a extends CancellationException {

    /* renamed from: d, reason: collision with root package name */
    public final transient kotlinx.coroutines.flow.k f4170d;

    public a(kotlinx.coroutines.flow.k kVar) {
        super("Flow was aborted, no more elements needed");
        this.f4170d = kVar;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
