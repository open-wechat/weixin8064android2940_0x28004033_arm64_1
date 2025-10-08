package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* loaded from: classes11.dex */
public abstract class d2 {
    public static final CancellationException a(String str, Throwable th6) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th6);
        return cancellationException;
    }
}
