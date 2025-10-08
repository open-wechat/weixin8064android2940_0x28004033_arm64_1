package np0;

import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f313119d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f313120e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nq0.f f313121f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f313122g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(j2 j2Var, nq0.f fVar, pq0.a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f313120e = j2Var;
        this.f313121f = fVar;
        this.f313122g = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h1(this.f313120e, this.f313121f, this.f313122g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313119d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            g1 g1Var = new g1(this.f313122g, null);
            this.f313119d = 1;
            if (kotlinx.coroutines.l.g(o0Var, g1Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        j2 j2Var = this.f313120e;
        j2Var.G3().f4();
        j2Var.s4().a();
        BaseTimelineView.l(j2Var.s4(), this.f313121f.f313331c, false, 2, null);
        j2Var.A4();
        j2Var.E4();
        return oh5.f0.f319900a;
    }
}
