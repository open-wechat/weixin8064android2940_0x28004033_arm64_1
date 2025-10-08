package uo0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import rq0.y8;

/* loaded from: classes6.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f374603d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f374604e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f374605f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f374606g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(f0 f0Var, double d16, pq0.a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f374604e = f0Var;
        this.f374605f = d16;
        this.f374606g = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f374604e, this.f374605f, this.f374606g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f374603d;
        f0 f0Var = this.f374604e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = f0Var.G3();
            this.f374603d = 1;
            if (y8VarG3.j4(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        mq0.i timelineLayoutType = f0Var.e4().getTimelineLayoutType();
        pq0.a0 a0Var = this.f374606g;
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(this.f374605f / a0Var.s(timelineLayoutType));
        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
        f0Var.G3().h4(a0Var.a(mJTimeFromSeconds), false, 16L);
        return oh5.f0.f319900a;
    }
}
