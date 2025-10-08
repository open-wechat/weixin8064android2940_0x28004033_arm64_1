package pn;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes9.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f328977a = new o();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f328978b = oh5.h.b(oh5.i.f319903d, l.f328974d);

    public final Executor a(String tag, di5.a aVar) {
        Executor executor;
        kotlin.jvm.internal.o.g(tag, "tag");
        if (((Boolean) f328978b.getValue()).booleanValue()) {
            return new n(tag);
        }
        if (aVar != null && (executor = (Executor) aVar.invoke()) != null) {
            return executor;
        }
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        kotlin.jvm.internal.o.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        return executorServiceNewSingleThreadExecutor;
    }
}
