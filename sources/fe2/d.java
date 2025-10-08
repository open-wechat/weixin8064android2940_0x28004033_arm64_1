package fe2;

import com.tencent.mm.plugin.finder.live.plugin.wc;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f228061d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f228062e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(l5 l5Var, Continuation continuation) {
        super(2, continuation);
        this.f228062e = l5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f228062e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        wc wcVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f228061d;
        l5 l5Var = this.f228062e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            c cVar = new c(l5Var, null);
            this.f228061d = 1;
            obj = kotlinx.coroutines.l.g(o0Var, cVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).Vc().S0(((zd2.x0) l5Var.c(zd2.x0.class)).f444317q.getLong(0));
            md2.k4.f304092a.e3(l5Var.f389182b, "charge live invalid!");
            td2.c cVar2 = l5Var.f389183c;
            if (cVar2 != null) {
                aj0.c.e(cVar2, aj0.b.I4, null, 2, null);
            }
            td2.c cVar3 = l5Var.f389183c;
            if (cVar3 != null && (wcVar = (wc) cVar3.getPlugin(wc.class)) != null) {
                wcVar.u1();
            }
        }
        return oh5.f0.f319900a;
    }
}
