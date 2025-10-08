package jp4;

import com.tencent.mm.pluginsdk.model.app.z3;
import com.tencent.mm.storage.i8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import rg0.j1;

/* loaded from: classes7.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f281871d;

    /* renamed from: e */
    public Object f281872e;

    /* renamed from: f */
    public Object f281873f;

    /* renamed from: g */
    public Object f281874g;

    /* renamed from: h */
    public int f281875h;

    /* renamed from: i */
    public final /* synthetic */ i8 f281876i;

    /* renamed from: m */
    public final /* synthetic */ dm.g f281877m;

    /* renamed from: n */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.d f281878n;

    /* renamed from: o */
    public final /* synthetic */ o f281879o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(i8 i8Var, dm.g gVar, com.tencent.mm.pluginsdk.model.app.d dVar, o oVar, Continuation continuation) {
        super(2, continuation);
        this.f281876i = i8Var;
        this.f281877m = gVar;
        this.f281878n = dVar;
        this.f281879o = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f281876i, this.f281877m, this.f281878n, this.f281879o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f281875h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            dm.g gVar = this.f281877m;
            com.tencent.mm.pluginsdk.model.app.d dVar = this.f281878n;
            i8 i8Var = this.f281876i;
            this.f281871d = i8Var;
            this.f281872e = gVar;
            this.f281873f = dVar;
            o oVar = this.f281879o;
            this.f281874g = oVar;
            this.f281875h = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            us4.n nVar = new us4.n(rVar);
            j1.d().g(new z3(i8Var != null ? i8Var.V0() : null, i8Var != null ? i8Var.getMsgId() : 0L, true, gVar, new m(i8Var, oVar, nVar), null, dVar));
            rVar.l(l.f281867d);
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
