package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class z3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f283081d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f283082e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f283083f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f283084g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f283085h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(z7 z7Var, String str, String str2, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f283082e = z7Var;
        this.f283083f = str;
        this.f283084g = str2;
        this.f283085h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z3(this.f283082e, this.f283083f, this.f283084g, this.f283085h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f283081d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int iOrdinal = this.f283082e.f283111s.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                kotlinx.coroutines.q2 q2Var = this.f283082e.f283115u;
                if (q2Var != null) {
                    z7 z7Var = this.f283082e;
                    this.f283081d = 1;
                    if (z7Var.T(q2Var, "openAsyncAIGCDraft", this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "openAsyncAIGCDraft: " + this.f283082e.f283111s, null);
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        z7 z7Var2 = this.f283082e;
        kotlinx.coroutines.l.d(z7Var2.I, null, null, new y3(z7Var2, this.f283083f, this.f283084g, this.f283085h, null), 3, null);
        return oh5.f0.f319900a;
    }
}
