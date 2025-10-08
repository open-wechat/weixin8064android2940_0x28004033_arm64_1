package ao0;

import kotlin.Result;

/* loaded from: classes.dex */
public abstract class q {
    public static final void a(kotlinx.coroutines.q qVar, Object obj) {
        kotlin.jvm.internal.o.g(qVar, "<this>");
        if (((kotlinx.coroutines.r) qVar).m()) {
            qVar.resumeWith(Result.m311constructorimpl(obj));
        }
    }
}
