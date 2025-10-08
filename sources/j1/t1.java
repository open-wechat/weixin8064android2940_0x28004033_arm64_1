package j1;

import android.view.Choreographer;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class t1 implements q2 {

    /* renamed from: d */
    public static final t1 f275795d = new t1();

    /* renamed from: e */
    public static final Choreographer f275796e;

    static {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        f275796e = (Choreographer) kotlinx.coroutines.l.e(((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h, new q1(null));
    }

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
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        s1 s1Var = new s1(rVar, lVar);
        f275796e.postFrameCallback(s1Var);
        rVar.l(new r1(s1Var));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}
