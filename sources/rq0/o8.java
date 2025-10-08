package rq0;

import com.tencent.maas.model.time.MJTimeRange;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y8 f348224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJTimeRange f348225e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8(y8 y8Var, MJTimeRange mJTimeRange, Continuation continuation) {
        super(2, continuation);
        this.f348224d = y8Var;
        this.f348225e = mJTimeRange;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o8(this.f348224d, this.f348225e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Throwable {
        o8 o8Var = (o8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o8Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        y8 y8Var = this.f348224d;
        kotlinx.coroutines.l.e(y8Var.f348522x, new n8(y8Var, this.f348225e, null));
        return oh5.f0.f319900a;
    }
}
