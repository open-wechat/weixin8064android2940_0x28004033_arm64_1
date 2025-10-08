package rq0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class z1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f348531d;

    /* renamed from: e */
    public final /* synthetic */ boolean f348532e;

    /* renamed from: f */
    public final /* synthetic */ c5 f348533f;

    /* renamed from: g */
    public final /* synthetic */ MJTime f348534g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(boolean z16, c5 c5Var, MJTime mJTime, Continuation continuation) {
        super(2, continuation);
        this.f348532e = z16;
        this.f348533f = c5Var;
        this.f348534g = mJTime;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z1(this.f348532e, this.f348533f, this.f348534g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348531d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f348532e;
            c5 c5Var = this.f348533f;
            if (z16) {
                y8 y8VarG3 = c5Var.G3();
                kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
                MJTime mJTime = this.f348534g;
                this.f348531d = 1;
                if (y8.i4(y8VarG3, false, mJTime, 0, false, null, this, 29, null) == aVar) {
                    return aVar;
                }
            } else {
                y8 y8VarG32 = c5Var.G3();
                kotlin.jvm.internal.o.f(y8VarG32, "<get-playbackControlUIC>(...)");
                this.f348531d = 2;
                if (y8.k4(y8VarG32, false, this, 1, null) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1 && i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
