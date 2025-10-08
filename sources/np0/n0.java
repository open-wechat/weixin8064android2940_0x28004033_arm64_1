package np0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class n0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f313162d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f313163e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f313164f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f313165g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(j2 j2Var, double d16, pq0.a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f313163e = j2Var;
        this.f313164f = d16;
        this.f313165g = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n0(this.f313163e, this.f313164f, this.f313165g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313162d;
        j2 j2Var = this.f313163e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = j2Var.G3();
            this.f313162d = 1;
            if (y8VarG3.j4(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        mq0.i timelineLayoutType = j2Var.s4().getTimelineLayoutType();
        pq0.a0 a0Var = this.f313165g;
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(this.f313164f / a0Var.s(timelineLayoutType));
        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
        j2Var.J4(mJTimeFromSeconds);
        j2Var.G3().h4(a0Var.a(mJTimeFromSeconds), false, 16L);
        return oh5.f0.f319900a;
    }
}
