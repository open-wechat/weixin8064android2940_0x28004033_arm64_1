package y62;

import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.pg1;

/* loaded from: classes3.dex */
public final class kb extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f431099d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f431100e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ub f431101f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb(LinkedList linkedList, ub ubVar, Continuation continuation) {
        super(2, continuation);
        this.f431100e = linkedList;
        this.f431101f = ubVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        kb kbVar = new kb(this.f431100e, this.f431101f, continuation);
        kbVar.f431099d = obj;
        return kbVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        kb kbVar = (kb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        kbVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f431099d;
        Iterator it = this.f431100e.iterator();
        while (it.hasNext()) {
            ((kotlinx.coroutines.b3) kotlinx.coroutines.l.b(x0Var, null, null, new jb((pg1) it.next(), this.f431101f, null), 3, null)).c0();
        }
        return oh5.f0.f319900a;
    }
}
