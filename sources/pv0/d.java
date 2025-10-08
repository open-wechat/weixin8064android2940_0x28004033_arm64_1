package pv0;

import hu0.j1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes.dex */
public final class d extends vh5.l implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public int f331060d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f331061e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ int f331062f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f331063g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f331064h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, Continuation continuation) {
        super(4, continuation);
        this.f331064h = gVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj2).intValue();
        d dVar = new d(this.f331064h, (Continuation) obj4);
        dVar.f331061e = (String) obj;
        dVar.f331062f = iIntValue;
        dVar.f331063g = (j1) obj3;
        return dVar.invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f331060d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = this.f331062f;
            j1 j1Var = (j1) this.f331063g;
            this.f331061e = null;
            this.f331060d = 1;
            int i18 = b.f331053a[j1Var.f264993a.ordinal()];
            g gVar = this.f331064h;
            if (i18 == 1) {
                gVar.a(true, i17);
            } else {
                gVar.a(false, i17);
            }
            if (f0Var == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
