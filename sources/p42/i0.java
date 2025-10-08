package p42;

import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import com.tencent.mm.plugin.finder.storage.f40;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oe2.o1;
import oe2.p1;
import oe2.z3;

/* loaded from: classes9.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f324263d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RenderView f324264e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f324265f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f0 f324266g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(RenderView renderView, v vVar, f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f324264e = renderView;
        this.f324265f = vVar;
        this.f324266g = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f324264e, this.f324265f, this.f324266g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324263d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s sVar = s.f324339a;
            String strL = sVar.l(this.f324265f.f324349a, this.f324266g.f324252a);
            this.f324263d = 1;
            int i17 = RenderView.G;
            RenderView renderView = this.f324264e;
            renderView.getClass();
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            us4.n nVar = new us4.n(rVar);
            p1 p1Var = p1.f319052a;
            gj0.c cVarB = p1Var.e().b(new z3(strL, f40.f119622f), p1Var.h(o1.f319036r));
            h0 h0Var = new h0(nVar);
            cVarB.getClass();
            cVarB.f247285d = h0Var;
            sVar.q(cVarB, renderView.g(), renderView.getCtrlInfo(), renderView.getShowInfo(), strL);
            cVarB.f();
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
