package o01;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes8.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f315805d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(LinkedList linkedList, Continuation continuation) {
        super(2, continuation);
        this.f315805d = linkedList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f315805d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b0 b0Var = (b0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m01.l.fa().j(this.f315805d);
        m01.l.fa().i();
        return oh5.f0.f319900a;
    }
}
