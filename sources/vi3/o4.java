package vi3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class o4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f382661d;

    /* renamed from: e */
    public final /* synthetic */ s4 f382662e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(s4 s4Var, Continuation continuation) {
        super(2, continuation);
        this.f382662e = s4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o4(this.f382662e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f382661d;
        s4 s4Var = this.f382662e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            em0.j jVar = s4Var.f382717d.f298283e;
            this.f382661d = 1;
            obj = jVar.f(2, this);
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMenuPortraitPlugin", "set portrait mode >> " + zBooleanValue, null);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        n4 n4Var = new n4(s4Var, zBooleanValue, null);
        this.f382661d = 2;
        if (kotlinx.coroutines.l.g(f3Var, n4Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
