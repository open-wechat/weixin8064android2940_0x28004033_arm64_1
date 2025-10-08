package vi3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class p4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f382670d;

    /* renamed from: e */
    public final /* synthetic */ s4 f382671e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(s4 s4Var, Continuation continuation) {
        super(2, continuation);
        this.f382671e = s4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p4(this.f382671e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f382670d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            em0.j jVar = this.f382671e.f382717d.f298283e;
            this.f382670d = 1;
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMenuPortraitPlugin", "set none mode >> " + ((Boolean) obj).booleanValue(), null);
        return oh5.f0.f319900a;
    }
}
