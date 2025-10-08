package a10;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f416d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f417e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f418f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(long j16, long j17, long j18, Continuation continuation) {
        super(2, continuation);
        this.f416d = j16;
        this.f417e = j17;
        this.f418f = j18;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f416d, this.f417e, this.f418f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y yVar = (y) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        yVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ql3.f.INSTANCE.idkeyStat(this.f416d, this.f417e, this.f418f, false);
        return oh5.f0.f319900a;
    }
}
