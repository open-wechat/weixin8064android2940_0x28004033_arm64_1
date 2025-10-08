package fq0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f232775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f232776e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(c1 c1Var, Continuation continuation) {
        super(2, continuation);
        this.f232776e = c1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(this.f232776e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f232775d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c1 c1Var = this.f232776e;
            mr0.m mVar = (mr0.m) ((oh5.n) c1Var.H).getValue();
            MJTime mJTime = (MJTime) ((oh5.n) c1Var.M).getValue();
            this.f232775d = 1;
            if (mVar.a(mJTime, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
