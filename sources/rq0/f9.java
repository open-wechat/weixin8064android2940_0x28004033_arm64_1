package rq0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.Segment;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f347938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k9 f347939e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Segment f347940f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MJTimeRange f347941g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f347942h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9(k9 k9Var, Segment segment, MJTimeRange mJTimeRange, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f347939e = k9Var;
        this.f347940f = segment;
        this.f347941g = mJTimeRange;
        this.f347942h = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f9(this.f347939e, this.f347940f, this.f347941g, this.f347942h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347938d;
        Segment segment = this.f347940f;
        k9 k9Var = this.f347939e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MJTime startTime = this.f347941g.getStartTime();
            kotlin.jvm.internal.o.f(startTime, "getStartTime(...)");
            this.f347938d = 1;
            if (k9.O3(k9Var, segment, startTime, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        di5.a aVar2 = this.f347942h;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        u0 u0VarC3 = k9Var.C3();
        MJID mjid = segment.f29972a;
        kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
        u0.c4(u0VarC3, mjid, true, false, 4, null);
        return oh5.f0.f319900a;
    }
}
