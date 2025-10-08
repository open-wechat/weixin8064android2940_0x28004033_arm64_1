package sp0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.FancyTextSegment;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import rq0.y8;

/* loaded from: classes6.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f357829d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f357830e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f357831f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f357830e = d0Var;
        this.f357831f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f357830e, this.f357831f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357829d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d0 d0Var = this.f357830e;
            MJID mjid = d0Var.C;
            if (mjid != null) {
                pq0.h hVarC4 = d0Var.L3().c4(mjid);
                if (hVarC4 != null) {
                    String text = this.f357831f;
                    kotlin.jvm.internal.o.g(text, "text");
                    FancyTextSegment fancyTextSegment = hVarC4.f329822p;
                    fancyTextSegment.getClass();
                    Boolean boolX0 = Boolean.FALSE;
                    Timeline timelineD = fancyTextSegment.D();
                    if (timelineD != null) {
                        boolX0 = FancyTextSegment.x0(fancyTextSegment, text, timelineD);
                    }
                    boolX0.booleanValue();
                    MJTimeRange mJTimeRangeB = hVarC4.f329847a.B();
                    kotlin.jvm.internal.o.f(mJTimeRangeB, "getPresentationTimeRange(...)");
                    ao0.t.a(d0Var, mJTimeRangeB);
                }
                y8 y8VarG3 = d0Var.G3();
                kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
                this.f357829d = 1;
                if (y8.T3(y8VarG3, null, null, false, this, 7, null) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
