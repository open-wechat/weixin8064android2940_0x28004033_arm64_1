package np0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class c2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f313084d;

    /* renamed from: e */
    public int f313085e;

    /* renamed from: f */
    public final /* synthetic */ pq0.q f313086f;

    /* renamed from: g */
    public final /* synthetic */ j2 f313087g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(pq0.q qVar, j2 j2Var, Continuation continuation) {
        super(2, continuation);
        this.f313086f = qVar;
        this.f313087g = j2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c2(this.f313086f, this.f313087g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        MJTime mJTime;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313085e;
        j2 j2Var = this.f313087g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            pq0.q qVar = this.f313086f;
            MJTime mJTimeH = qVar.h();
            y8 y8VarG3 = j2Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            y8VarG3.g4(qVar.i(), true);
            y8 y8VarG32 = j2Var.G3();
            kotlin.jvm.internal.o.f(y8VarG32, "<get-playbackControlUIC>(...)");
            this.f313084d = mJTimeH;
            this.f313085e = 1;
            if (y8.T3(y8VarG32, null, mJTimeH, false, this, 5, null) == aVar) {
                return aVar;
            }
            mJTime = mJTimeH;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            MJTime mJTime2 = (MJTime) this.f313084d;
            ResultKt.throwOnFailure(obj);
            mJTime = mJTime2;
        }
        BaseTimelineView.l(j2Var.s4(), mJTime, false, 2, null);
        y8 y8VarG33 = j2Var.G3();
        kotlin.jvm.internal.o.f(y8VarG33, "<get-playbackControlUIC>(...)");
        this.f313084d = null;
        this.f313085e = 2;
        if (y8.i4(y8VarG33, false, mJTime, 1, false, null, this, 25, null) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
