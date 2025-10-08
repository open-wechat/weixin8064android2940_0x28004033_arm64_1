package m3;

import java.util.concurrent.ExecutionException;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class s {
    public static final Object a(ma.a aVar, Continuation continuation) throws Throwable {
        try {
            if (aVar.isDone()) {
                return j.e(aVar);
            }
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
            aVar.addListener(new u(aVar, rVar), q.INSTANCE);
            rVar.l(new r(aVar));
            Object objI = rVar.i();
            uh5.a aVar2 = uh5.a.f373049d;
            return objI;
        } catch (ExecutionException e16) {
            Throwable cause = e16.getCause();
            if (cause != null) {
                throw cause;
            }
            kotlin.jvm.internal.o.n();
            throw null;
        }
    }
}
