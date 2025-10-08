package cp0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class h3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f204830d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f204831e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.o f204832f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(i1 i1Var, pq0.o oVar, Continuation continuation) {
        super(2, continuation);
        this.f204831e = i1Var;
        this.f204832f = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h3(this.f204831e, this.f204832f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f204830d;
        i1 i1Var = this.f204831e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = i1Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f204830d = 1;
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
        MJTime mJTimeA = this.f204832f.f329847a.A();
        kotlin.jvm.internal.o.f(mJTimeA, "getPresentationStartTime(...)");
        this.f204830d = 2;
        if (y8.i4(y8VarG32, false, mJTimeA, 0, false, null, this, 29, null) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
