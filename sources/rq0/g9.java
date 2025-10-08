package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.Segment;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f347973d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k9 f347974e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Segment f347975f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f347976g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9(k9 k9Var, Segment segment, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f347974e = k9Var;
        this.f347975f = segment;
        this.f347976g = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g9(this.f347974e, this.f347975f, this.f347976g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347973d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Segment segment = this.f347975f;
            MJTimeRange mJTimeRangeB = segment.B();
            kotlin.jvm.internal.o.f(mJTimeRangeB, "getPresentationTimeRange(...)");
            k9 k9Var = this.f347974e;
            MJTime mJTimeA = ao0.t.a(k9Var, mJTimeRangeB);
            this.f347973d = 1;
            if (k9.O3(k9Var, segment, mJTimeA, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        di5.a aVar2 = this.f347976g;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        return oh5.f0.f319900a;
    }
}
