package rq0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f348423d;

    /* renamed from: e */
    public final /* synthetic */ w6 f348424e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(w6 w6Var, Continuation continuation) {
        super(2, continuation);
        this.f348424e = w6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v6(this.f348424e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348423d;
        w6 w6Var = this.f348424e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = w6Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f348423d = 1;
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
        y8 y8VarG32 = w6Var.G3();
        kotlin.jvm.internal.o.f(y8VarG32, "<get-playbackControlUIC>(...)");
        MJTime ZeroTime = MJTime.ZeroTime;
        kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
        this.f348423d = 2;
        if (y8.i4(y8VarG32, false, ZeroTime, 0, false, null, this, 29, null) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
