package cg3;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import oh5.f0;
import wq4.jr3;
import wq4.lr3;

/* loaded from: classes4.dex */
public final class k implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f23680d;

    public k(o oVar) {
        this.f23680d = oVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        oh5.l lVar = (oh5.l) obj;
        zt0.a aVar = (zt0.a) lVar.f319907d;
        jr3 jr3Var = (aVar.f9203b == 0 && aVar.f9204c == 0) ? (jr3) aVar.f9207f : null;
        zt0.a aVar2 = (zt0.a) lVar.f319908e;
        lr3 lr3Var = (aVar2.f9203b == 0 && aVar2.f9204c == 0) ? (lr3) aVar2.f9207f : null;
        o0 o0Var = p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(b0.f293133a, new j(lr3Var, jr3Var, this.f23680d, null), continuation);
        return objG == uh5.a.f373049d ? objG : f0.f319900a;
    }
}
