package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class h0 {
    public static final Object a(Object obj, Continuation continuation) {
        if (!(obj instanceof d0)) {
            return Result.m311constructorimpl(obj);
        }
        Result.Companion companion = Result.INSTANCE;
        return Result.m311constructorimpl(ResultKt.createFailure(((d0) obj).f292820a));
    }

    public static final Object b(Object obj, di5.l lVar) {
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
        return thM314exceptionOrNullimpl == null ? lVar != null ? new e0(obj, lVar) : obj : new d0(thM314exceptionOrNullimpl, false, 2, null);
    }
}
