package i72;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.oa;
import com.tencent.mm.plugin.finder.live.plugin.q7;
import com.tencent.mm.plugin.finder.live.plugin.sa;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;
import zd2.d4;

/* loaded from: classes3.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f268023d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f268024e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f268025f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(m82.h hVar, Continuation continuation, u1 u1Var, di5.l lVar) {
        super(2, continuation);
        this.f268023d = hVar;
        this.f268024e = u1Var;
        this.f268025f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f268023d, continuation, this.f268024e, this.f268025f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z0 z0Var = (z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "anchorNewCloseBattle success ", null);
        u1 u1Var = this.f268024e;
        sa saVar = (sa) u1Var.E3(sa.class);
        if (saVar != null) {
            saVar.K0(0);
            ba2.s1 s1VarV1 = saVar.v1();
            if (s1VarV1 != null) {
                ((wa2.w) s1VarV1).g(0);
            }
            ba2.s1 s1VarV12 = saVar.v1();
            if (s1VarV12 != null) {
                ((wa2.w) s1VarV12).e(new oa(saVar));
            }
            saVar.f108243q.k(8);
        }
        q7 q7Var = (q7) u1Var.E3(q7.class);
        if (q7Var != null) {
            q7Var.H1(0);
        }
        ((d4) u1Var.business(d4.class)).Y = null;
        u7.h(u1Var.B3(), u1Var.B3().getResources().getString(R.string.d6q));
        di5.l lVar = this.f268025f;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        return oh5.f0.f319900a;
    }
}
