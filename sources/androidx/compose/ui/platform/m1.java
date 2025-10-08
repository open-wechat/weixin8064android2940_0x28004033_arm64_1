package androidx.compose.ui.platform;

import android.view.Choreographer;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m1 implements j1.q2 {

    /* renamed from: d */
    public final Choreographer f6315d;

    public m1(Choreographer choreographer) {
        kotlin.jvm.internal.o.g(choreographer, "choreographer");
        this.f6315d = choreographer;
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
        return j1.p2.f275762d;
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
        th5.l context = continuation.getContext();
        int i16 = th5.f.Y0;
        th5.i iVar = context.get(th5.e.f364636d);
        i1 i1Var = iVar instanceof i1 ? (i1) iVar : null;
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        l1 l1Var = new l1(rVar, this, lVar);
        if (i1Var == null || !kotlin.jvm.internal.o.b(i1Var.f6264e, this.f6315d)) {
            this.f6315d.postFrameCallback(l1Var);
            rVar.l(new k1(this, l1Var));
        } else {
            synchronized (i1Var.f6266g) {
                i1Var.f6268i.add(l1Var);
                if (!i1Var.f6271o) {
                    i1Var.f6271o = true;
                    i1Var.f6264e.postFrameCallback(i1Var.f6272p);
                }
            }
            rVar.l(new j1(i1Var, l1Var));
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}
