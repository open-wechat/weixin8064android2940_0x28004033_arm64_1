package kotlinx.coroutines;

import java.io.Closeable;
import java.util.concurrent.Executor;

/* loaded from: classes12.dex */
public abstract class e2 extends o0 implements Closeable {
    static {
        n0 baseKey = o0.f293209d;
        kotlin.jvm.internal.o.g(baseKey, "baseKey");
    }

    public abstract Executor z();
}
