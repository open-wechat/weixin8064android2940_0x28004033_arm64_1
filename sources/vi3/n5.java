package vi3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class n5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f382654d;

    /* renamed from: e */
    public final /* synthetic */ r5 f382655e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(r5 r5Var, Continuation continuation) {
        super(2, continuation);
        this.f382655e = r5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n5(this.f382655e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f382654d;
        r5 r5Var = this.f382655e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            em0.j jVar = r5Var.f382689d.f298283e;
            this.f382654d = 1;
            obj = jVar.f(1, this);
            if (obj == aVar) {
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
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMenuSwitchNightPlugin", "set night mode >> " + zBooleanValue, null);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        m5 m5Var = new m5(r5Var, zBooleanValue, null);
        this.f382654d = 2;
        if (kotlinx.coroutines.l.g(f3Var, m5Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
