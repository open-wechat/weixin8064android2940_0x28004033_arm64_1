package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299885d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f299886e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l7 f299887f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Integer f299888g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(String str, l7 l7Var, Integer num, Continuation continuation) {
        super(2, continuation);
        this.f299886e = str;
        this.f299887f = l7Var;
        this.f299888g = num;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o5(this.f299886e, this.f299887f, this.f299888g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299885d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "buildTemplate cancel ready " + this.f299886e, null);
            this.f299885d = 1;
            l7 l7Var = this.f299887f;
            l7Var.getClass();
            if (pc.h("228", new q5(this.f299888g, l7Var), this) == aVar) {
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
