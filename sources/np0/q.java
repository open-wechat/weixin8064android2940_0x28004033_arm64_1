package np0;

import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f313186d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f313187e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f313188f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(j2 j2Var, pq0.a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f313187e = j2Var;
        this.f313188f = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f313187e, this.f313188f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313186d;
        j2 j2Var = this.f313187e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j2Var.o4().b(this.f313188f.f329777g.f329859g);
            y8 y8VarG3 = j2Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f313186d = 1;
            if (y8.T3(y8VarG3, null, null, false, this, 7, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        BaseTimelineView.i(j2Var.s4(), false, 1, null);
        return oh5.f0.f319900a;
    }
}
