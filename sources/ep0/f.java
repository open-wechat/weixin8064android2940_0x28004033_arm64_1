package ep0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import cp0.t6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import rq0.y8;

/* loaded from: classes6.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f222587d;

    /* renamed from: e */
    public final /* synthetic */ g0 f222588e;

    /* renamed from: f */
    public final /* synthetic */ ClipSegment f222589f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g0 g0Var, ClipSegment clipSegment, Continuation continuation) {
        super(2, continuation);
        this.f222588e = g0Var;
        this.f222589f = clipSegment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f222588e, this.f222589f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f222587d;
        g0 g0Var = this.f222588e;
        ClipSegment clipSegment = this.f222589f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = g0Var.G3();
            t6 t6Var = t6.f205048d;
            this.f222587d = 1;
            if (y8VarG3.P3(clipSegment, t6Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Double d16 = new Double(clipSegment.v1());
        double dDoubleValue = d16.doubleValue();
        if (!((Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue)) ? false : true)) {
            d16 = null;
        }
        double dDoubleValue2 = 1 / (d16 != null ? d16.doubleValue() : 1.0d);
        MJTime mJTimeAdd = g0Var.H.sub(clipSegment.A()).add(clipSegment.x1().getStartTime().multi(dDoubleValue2));
        kotlin.jvm.internal.o.f(mJTimeAdd, "add(...)");
        MJTime mJTimeSub = clipSegment.x1().getEndTime().multi(dDoubleValue2).sub(new MJTime(1L));
        kotlin.jvm.internal.o.f(mJTimeSub, "sub(...)");
        MJTime mJTimeB = ao0.v.b(mJTimeAdd, mJTimeSub);
        if (g0Var.G3().R) {
            g0Var.G3().R3(mJTimeB, true);
        }
        return oh5.f0.f319900a;
    }
}
