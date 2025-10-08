package uh5;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import th5.l;
import th5.m;

/* loaded from: classes12.dex */
public abstract class f {
    /* JADX WARN: Multi-variable type inference failed */
    public static final Continuation a(p pVar, Object obj, Continuation completion) {
        o.g(pVar, "<this>");
        o.g(completion, "completion");
        if (pVar instanceof vh5.a) {
            return ((vh5.a) pVar).create(obj, completion);
        }
        l context = completion.getContext();
        return context == m.f364638d ? new d(completion, pVar, obj) : new e(completion, context, pVar, obj);
    }

    public static final Continuation b(Continuation continuation) {
        Continuation<Object> continuationIntercepted;
        o.g(continuation, "<this>");
        vh5.d dVar = continuation instanceof vh5.d ? (vh5.d) continuation : null;
        return (dVar == null || (continuationIntercepted = dVar.intercepted()) == null) ? continuation : continuationIntercepted;
    }
}
