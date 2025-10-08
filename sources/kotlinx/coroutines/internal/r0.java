package kotlinx.coroutines.internal;

import kotlinx.coroutines.s3;

/* loaded from: classes12.dex */
public abstract class r0 {

    /* renamed from: a, reason: collision with root package name */
    public static final l0 f293172a = new l0("NO_THREAD_ELEMENTS");

    public static final void a(th5.l lVar, Object obj) {
        if (obj == f293172a) {
            return;
        }
        if (!(obj instanceof u0)) {
            Object objFold = lVar.fold(null, p0.f293164d);
            if (objFold == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            }
            ((kotlinx.coroutines.u0) ((s3) objFold)).t(lVar, obj);
            return;
        }
        u0 u0Var = (u0) obj;
        s3[] s3VarArr = u0Var.f293180c;
        int length = s3VarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i16 = length - 1;
            s3 s3Var = s3VarArr[length];
            kotlin.jvm.internal.o.d(s3Var);
            ((kotlinx.coroutines.u0) s3Var).t(lVar, u0Var.f293179b[length]);
            if (i16 < 0) {
                return;
            } else {
                length = i16;
            }
        }
    }

    public static final Object b(th5.l lVar) {
        Object objFold = lVar.fold(0, o0.f293161d);
        kotlin.jvm.internal.o.d(objFold);
        return objFold;
    }

    public static final Object c(th5.l lVar, Object obj) {
        if (obj == null) {
            obj = b(lVar);
        }
        return obj == 0 ? f293172a : obj instanceof Integer ? lVar.fold(new u0(lVar, ((Number) obj).intValue()), q0.f293168d) : ((kotlinx.coroutines.u0) ((s3) obj)).u(lVar);
    }
}
