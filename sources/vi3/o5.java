package vi3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class o5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f382663d;

    /* renamed from: e */
    public final /* synthetic */ r5 f382664e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(r5 r5Var, Continuation continuation) {
        super(2, continuation);
        this.f382664e = r5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o5(this.f382664e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f382663d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            em0.j jVar = this.f382664e.f382689d.f298283e;
            this.f382663d = 1;
            obj = jVar.f(0, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMenuSwitchNightPlugin", "set none mode >> " + ((Boolean) obj).booleanValue(), null);
        return oh5.f0.f319900a;
    }
}
