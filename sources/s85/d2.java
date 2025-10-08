package s85;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ de4.t f353876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f353877e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(de4.t tVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f353876d = tVar;
        this.f353877e = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d2(this.f353876d, this.f353877e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d2 d2Var = (d2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        long j16 = this.f353877e;
        de4.t tVar = this.f353876d;
        if (tVar != null) {
            a aVar2 = i2.f353906c;
            if (aVar2 != null) {
                aVar2.y(tVar, j16);
            }
        } else {
            a aVar3 = i2.f353906c;
            if (aVar3 != null) {
                aVar3.y(de4.t.MP_ROOM_TYPE_UNKNOWN, j16);
            }
        }
        return oh5.f0.f319900a;
    }
}
