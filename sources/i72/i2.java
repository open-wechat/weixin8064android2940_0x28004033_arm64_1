package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.h4;

/* loaded from: classes.dex */
public final class i2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f267779d;

    /* renamed from: e */
    public final /* synthetic */ y2 f267780e;

    /* renamed from: f */
    public final /* synthetic */ h4 f267781f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f267782g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(y2 y2Var, h4 h4Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f267780e = y2Var;
        this.f267781f = h4Var;
        this.f267782g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i2(this.f267780e, this.f267781f, this.f267782g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f267779d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y2 y2Var = this.f267780e;
            String str = this.f267781f.f334434a;
            if (str == null) {
                str = "";
            }
            h2 h2Var = new h2(this.f267782g);
            this.f267779d = 1;
            if (y2.V3(y2Var, 3, str, false, h2Var, this, 4, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
