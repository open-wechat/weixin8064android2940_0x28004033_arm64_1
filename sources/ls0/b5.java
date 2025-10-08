package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class b5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299461d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f299462e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f299463f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f299463f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        b5 b5Var = new b5(this.f299463f, continuation);
        b5Var.f299462e = obj;
        return b5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299461d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f299462e;
                di5.p pVar = this.f299463f;
                this.f299461d = 1;
                if (pVar.invoke(x0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaasManager", "safeRunBlocking: " + e16, null);
        }
        return oh5.f0.f319900a;
    }
}
