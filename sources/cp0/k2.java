package cp0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class k2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f204879d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f204880e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.r f204881f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(i1 i1Var, pq0.r rVar, Continuation continuation) {
        super(2, continuation);
        this.f204880e = i1Var;
        this.f204881f = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k2(this.f204880e, this.f204881f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f204879d;
        pq0.r rVar = this.f204881f;
        i1 i1Var = this.f204880e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = i1Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            y8VarG3.g4(rVar.i(), true);
            y8 y8VarG32 = i1Var.G3();
            kotlin.jvm.internal.o.f(y8VarG32, "<get-playbackControlUIC>(...)");
            MJTime mJTimeH = rVar.h();
            this.f204879d = 1;
            if (y8.T3(y8VarG32, null, mJTimeH, false, this, 5, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        MJTime mJTimeA = rVar.f329847a.A();
        kotlin.jvm.internal.o.f(mJTimeA, "getPresentationStartTime(...)");
        BaseTimelineView.l(i1Var.j4(), mJTimeA, false, 2, null);
        y8 y8VarG33 = i1Var.G3();
        kotlin.jvm.internal.o.f(y8VarG33, "<get-playbackControlUIC>(...)");
        this.f204879d = 2;
        if (y8.i4(y8VarG33, false, mJTimeA, 1, false, null, this, 25, null) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
