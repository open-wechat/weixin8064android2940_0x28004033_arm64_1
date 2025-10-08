package a10;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f420d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f421e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(long j16, String str, Continuation continuation) {
        super(2, continuation);
        this.f420d = j16;
        this.f421e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f420d, this.f421e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z zVar = (z) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        zVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ql3.f.INSTANCE.kvStat((int) this.f420d, this.f421e);
        return oh5.f0.f319900a;
    }
}
