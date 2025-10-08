package bl5;

import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.c3;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.h0;

/* loaded from: classes12.dex */
public abstract class a {
    public static final void a(p pVar, Object obj, Continuation completion) {
        o.g(completion, "completion");
        try {
            m0.e(pVar, 2);
            Object objInvoke = pVar.invoke(obj, completion);
            if (objInvoke != uh5.a.f373049d) {
                completion.resumeWith(Result.m311constructorimpl(objInvoke));
            }
        } catch (Throwable th6) {
            Result.Companion companion = Result.INSTANCE;
            completion.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(th6)));
        }
    }

    public static final Object b(h0 h0Var, Object obj, p pVar) {
        Object d0Var;
        Object objU;
        try {
            m0.e(pVar, 2);
            d0Var = pVar.invoke(obj, h0Var);
        } catch (Throwable th6) {
            d0Var = new d0(th6, false, 2, null);
        }
        uh5.a aVar = uh5.a.f373049d;
        if (d0Var == aVar || (objU = h0Var.U(d0Var)) == c3.f292812b) {
            return aVar;
        }
        if (objU instanceof d0) {
            throw ((d0) objU).f292820a;
        }
        return c3.a(objU);
    }
}
