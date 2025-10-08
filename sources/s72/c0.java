package s72;

import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ d0 f352836d;

    /* renamed from: e */
    public final /* synthetic */ LinkedList f352837e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, LinkedList linkedList, Continuation continuation) {
        super(2, continuation);
        this.f352836d = d0Var;
        this.f352837e = linkedList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f352836d, this.f352837e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        d0 d0Var = this.f352836d;
        ConcurrentLinkedQueue concurrentLinkedQueue = d0Var.f352874i;
        LinkedList linkedList = this.f352837e;
        synchronized (concurrentLinkedQueue) {
            d0Var.f352874i.addAll(linkedList);
        }
        return oh5.f0.f319900a;
    }
}
