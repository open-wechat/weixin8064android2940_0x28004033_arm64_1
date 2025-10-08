package cp0;

import com.tencent.maas.base.MJID;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f205082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.r f205083e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(pq0.a0 a0Var, pq0.r rVar, Continuation continuation) {
        super(2, continuation);
        this.f205082d = a0Var;
        this.f205083e = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f205082d, this.f205083e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w wVar = (w) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        wVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MJID segmentID = this.f205083e.f329848b;
        pq0.a0 a0Var = this.f205082d;
        a0Var.getClass();
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        a0Var.H.b(segmentID);
        return oh5.f0.f319900a;
    }
}
