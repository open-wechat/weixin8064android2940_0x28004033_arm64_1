package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f283027d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f283028e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f283029f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(z7 z7Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f283028e = z7Var;
        this.f283029f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x5(this.f283028e, this.f283029f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f283027d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.q2 q2Var = this.f283028e.f283115u;
            if (q2Var != null) {
                z7 z7Var = this.f283028e;
                this.f283027d = 1;
                if (z7Var.T(q2Var, com.tencent.mm.plugin.appbrand.jsapi.audio.j3.NAME, this) == aVar) {
                    return aVar;
                }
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
        z7 z7Var2 = this.f283028e;
        boolean z16 = this.f283029f;
        this.f283027d = 2;
        if (z7.b(z7Var2, com.tencent.mm.plugin.appbrand.jsapi.audio.j3.NAME, z16, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
