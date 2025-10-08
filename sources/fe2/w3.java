package fe2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f228371d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f228372e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f228373f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(l5 l5Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f228372e = l5Var;
        this.f228373f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w3(this.f228372e, this.f228373f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f228371d;
        l5 l5Var = this.f228372e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "start delayExitTrtcJob", null);
            this.f228371d = 1;
            if (kotlinx.coroutines.j1.b(40000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "delayExitTrtcJob do it", null);
        this.f228373f.invoke();
        return oh5.f0.f319900a;
    }
}
