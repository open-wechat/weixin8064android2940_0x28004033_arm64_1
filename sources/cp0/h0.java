package cp0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f204823d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f204824e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f204825f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f204826g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(i1 i1Var, double d16, pq0.a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f204824e = i1Var;
        this.f204825f = d16;
        this.f204826g = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f204824e, this.f204825f, this.f204826g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f204823d;
        i1 i1Var = this.f204824e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = i1Var.G3();
            this.f204823d = 1;
            if (y8VarG3.j4(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        mq0.i timelineLayoutType = i1Var.j4().getTimelineLayoutType();
        pq0.a0 a0Var = this.f204826g;
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(this.f204825f / a0Var.s(timelineLayoutType));
        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
        i1Var.q4(mJTimeFromSeconds);
        MJTime mJTimeA = a0Var.a(mJTimeFromSeconds);
        y8 y8VarG32 = i1Var.G3();
        kotlin.jvm.internal.o.f(y8VarG32, "<get-playbackControlUIC>(...)");
        y8VarG32.h4(mJTimeA, false, 0L);
        return oh5.f0.f319900a;
    }
}
