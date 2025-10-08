package al5;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class h {
    public static final Object a(th5.l lVar, Object obj, Object obj2, di5.p pVar, Continuation frame) {
        Object objC = kotlinx.coroutines.internal.r0.c(lVar, obj2);
        try {
            r0 r0Var = new r0(frame, lVar);
            kotlin.jvm.internal.m0.e(pVar, 2);
            Object objInvoke = pVar.invoke(obj, r0Var);
            kotlinx.coroutines.internal.r0.a(lVar, objC);
            if (objInvoke == uh5.a.f373049d) {
                kotlin.jvm.internal.o.g(frame, "frame");
            }
            return objInvoke;
        } catch (Throwable th6) {
            kotlinx.coroutines.internal.r0.a(lVar, objC);
            throw th6;
        }
    }
}
