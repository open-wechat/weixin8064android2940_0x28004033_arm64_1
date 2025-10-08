package rq0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f347802d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w6 f347803e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f347804f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(w6 w6Var, float f16, Continuation continuation) {
        super(2, continuation);
        this.f347803e = w6Var;
        this.f347804f = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b6(this.f347803e, this.f347804f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        pq0.o oVarO;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347802d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            w6 w6Var = this.f347803e;
            pq0.a0 a0Var = w6Var.L3().f348262w;
            if (a0Var != null && (oVarO = a0Var.o()) != null) {
                oVarO.B(this.f347804f);
                w6Var.G3().S3();
                y8 y8VarG3 = w6Var.G3();
                kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
                MJTime ZeroTime = MJTime.ZeroTime;
                kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
                this.f347802d = 1;
                if (y8.i4(y8VarG3, false, ZeroTime, 0, false, null, this, 29, null) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
