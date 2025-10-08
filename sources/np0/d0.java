package np0;

import com.tencent.maas.base.MJID;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f313088d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.r f313089e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(j2 j2Var, pq0.r rVar, Continuation continuation) {
        super(2, continuation);
        this.f313088d = j2Var;
        this.f313089e = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f313088d, this.f313089e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d0 d0Var = (d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        pq0.a0 a0VarT4 = this.f313088d.t4();
        if (a0VarT4 != null) {
            MJID segmentID = this.f313089e.f329848b;
            kotlin.jvm.internal.o.g(segmentID, "segmentID");
            a0VarT4.H.b(segmentID);
        }
        return oh5.f0.f319900a;
    }
}
