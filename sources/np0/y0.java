package np0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f313260d;

    /* renamed from: e */
    public final /* synthetic */ j2 f313261e;

    /* renamed from: f */
    public final /* synthetic */ boolean f313262f;

    /* renamed from: g */
    public final /* synthetic */ MJTime f313263g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(j2 j2Var, boolean z16, MJTime mJTime, Continuation continuation) {
        super(2, continuation);
        this.f313261e = j2Var;
        this.f313262f = z16;
        this.f313263g = mJTime;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y0(this.f313261e, this.f313262f, this.f313263g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        pq0.e eVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313260d;
        j2 j2Var = this.f313261e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = j2Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f313260d = 1;
            if (y8.k4(y8VarG3, false, this, 1, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (this.f313262f) {
            pq0.a0 a0VarT4 = j2Var.t4();
            if (a0VarT4 != null && (eVar = a0VarT4.I) != null) {
                eVar.f329806d = false;
            }
            y8 y8VarG32 = j2Var.G3();
            kotlin.jvm.internal.o.f(y8VarG32, "<get-playbackControlUIC>(...)");
            MJTime mJTime = this.f313263g;
            y8VarG32.h4(mJTime, false, 0L);
            j2Var.x4(mJTime);
        }
        return oh5.f0.f319900a;
    }
}
