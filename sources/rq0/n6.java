package rq0;

import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class n6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f348181d;

    /* renamed from: e */
    public final /* synthetic */ pq0.o f348182e;

    /* renamed from: f */
    public final /* synthetic */ w6 f348183f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(pq0.o oVar, w6 w6Var, Continuation continuation) {
        super(2, continuation);
        this.f348182e = oVar;
        this.f348183f = w6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n6(this.f348182e, this.f348183f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348181d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f348181d = 1;
            if (this.f348182e.D(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        w6 w6Var = this.f348183f;
        if (((cp0.i1) ((oh5.n) w6Var.F).getValue()).R3()) {
            BaseTimelineView.i(((cp0.i1) ((oh5.n) w6Var.F).getValue()).j4(), false, 1, null);
        }
        return oh5.f0.f319900a;
    }
}
