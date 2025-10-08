package pq0;

import com.tencent.maas.base.MJID;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f329866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f329867e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var, r rVar, Continuation continuation) {
        super(2, continuation);
        this.f329866d = a0Var;
        this.f329867e = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f329866d, this.f329867e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z zVar = (z) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        zVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MJID segmentID = this.f329867e.f329848b;
        a0 a0Var = this.f329866d;
        a0Var.getClass();
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        a0Var.H.b(segmentID);
        return oh5.f0.f319900a;
    }
}
