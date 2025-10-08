package kp0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import cp0.i1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import rq0.y8;

/* loaded from: classes6.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f293430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f293431e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJTimeRange f293432f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(i1 i1Var, MJTimeRange mJTimeRange, Continuation continuation) {
        super(2, continuation);
        this.f293431e = i1Var;
        this.f293432f = mJTimeRange;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f293431e, this.f293432f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f293430d;
        i1 i1Var = this.f293431e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = i1Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f293430d = 1;
            if (y8.T3(y8VarG3, null, null, false, this, 7, null) == aVar) {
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
        y8 y8VarG32 = i1Var.G3();
        kotlin.jvm.internal.o.f(y8VarG32, "<get-playbackControlUIC>(...)");
        MJTime startTime = this.f293432f.getStartTime();
        kotlin.jvm.internal.o.f(startTime, "getStartTime(...)");
        this.f293430d = 2;
        if (y8.i4(y8VarG32, false, startTime, 1, false, null, this, 25, null) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
