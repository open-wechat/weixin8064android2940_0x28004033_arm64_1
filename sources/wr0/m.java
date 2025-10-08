package wr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ n f416746d;

    /* renamed from: e */
    public final /* synthetic */ o f416747e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, o oVar, Continuation continuation) {
        super(2, continuation);
        this.f416746d = nVar;
        this.f416747e = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f416746d, this.f416747e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m mVar = (m) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        mVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        vr0.a aVar;
        uh5.a aVar2 = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        vr0.b bVar = vr0.b.f385589a;
        int iOrdinal = this.f416746d.f416748a.ordinal();
        if (iOrdinal == 0) {
            aVar = vr0.a.f385586d;
        } else {
            if (iOrdinal != 1) {
                throw new oh5.j();
            }
            aVar = vr0.a.f385587e;
        }
        bVar.a(aVar, this.f416746d.f416756i);
        this.f416746d.f416751d = e.f416724e;
        d dVar = (d) kotlinx.coroutines.l.f(null, new l(this.f416746d, null), 1, null);
        this.f416746d.f416753f = dVar;
        if (dVar.f416721c <= 0 || dVar.f416722d <= 0) {
            this.f416746d.f416751d = e.f416725f;
        } else {
            this.f416746d.f416751d = e.f416726g;
            n nVar = this.f416746d;
            nVar.getClass();
            nVar.f416754g = kotlinx.coroutines.l.d(nVar.f416752e, nVar.f416759l, null, new j(new h(dVar, nVar, null), null), 2, null);
            o oVar = this.f416747e;
            if (oVar != null) {
                oVar.b();
            }
        }
        this.f416746d.getClass();
        return f0.f319900a;
    }
}
