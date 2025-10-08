package j1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g4 implements q2 {

    /* renamed from: d */
    public static final g4 f275616d = new g4();

    @Override // th5.l
    public Object fold(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // th5.l
    public th5.i get(th5.j key) {
        kotlin.jvm.internal.o.g(key, "key");
        return th5.h.a(this, key);
    }

    @Override // th5.i
    public th5.j getKey() {
        return p2.f275762d;
    }

    @Override // th5.l
    public th5.l minusKey(th5.j key) {
        kotlin.jvm.internal.o.g(key, "key");
        return th5.h.b(this, key);
    }

    @Override // th5.l
    public th5.l plus(th5.l context) {
        kotlin.jvm.internal.o.g(context, "context");
        return th5.g.a(this, context);
    }

    @Override // j1.q2
    public Object q(di5.l lVar, Continuation continuation) {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        return kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new f4(lVar, null), continuation);
    }
}
