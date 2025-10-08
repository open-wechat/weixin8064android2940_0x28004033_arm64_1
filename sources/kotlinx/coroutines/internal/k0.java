package kotlinx.coroutines.internal;

import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes12.dex */
public abstract class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f293156a = 0;

    static {
        Object objM311constructorimpl;
        Object objM311constructorimpl2;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(vh5.a.class.getCanonicalName());
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m314exceptionOrNullimpl(objM311constructorimpl) != null) {
            objM311constructorimpl = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            objM311constructorimpl2 = Result.m311constructorimpl(k0.class.getCanonicalName());
        } catch (Throwable th7) {
            Result.Companion companion3 = Result.INSTANCE;
            objM311constructorimpl2 = Result.m311constructorimpl(ResultKt.createFailure(th7));
        }
        if (Result.m314exceptionOrNullimpl(objM311constructorimpl2) != null) {
            objM311constructorimpl2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
