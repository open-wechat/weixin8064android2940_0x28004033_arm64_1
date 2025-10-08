package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282631d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282632e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282632e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i2(this.f282632e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282631d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int iOrdinal = this.f282632e.f283111s.ordinal();
            if (iOrdinal != 0 && iOrdinal != 1) {
                switch (iOrdinal) {
                    case 14:
                    case 15:
                    case 16:
                        break;
                    default:
                        z7 z7Var = this.f282632e;
                        this.f282631d = 1;
                        obj = z7Var.t(this);
                        if (obj == aVar) {
                            return aVar;
                        }
                        break;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingCorePlugin", "getFaceEffectModel >> but state is " + this.f282632e.f283111s, null);
            yq0.s1 s1Var = yq0.s1.f438624b;
            return yq0.s1.f438624b;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return obj;
    }
}
