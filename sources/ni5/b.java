package ni5;

import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes12.dex */
public abstract class b {
    static {
        Object objM311constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m318isSuccessimpl(objM311constructorimpl)) {
            objM311constructorimpl = Boolean.TRUE;
        }
        Object objM311constructorimpl2 = Result.m311constructorimpl(objM311constructorimpl);
        Boolean bool = Boolean.FALSE;
        if (Result.m317isFailureimpl(objM311constructorimpl2)) {
            objM311constructorimpl2 = bool;
        }
        ((Boolean) objM311constructorimpl2).booleanValue();
    }

    public static final a a(di5.l compute) {
        kotlin.jvm.internal.o.g(compute, "compute");
        return new i(compute);
    }
}
