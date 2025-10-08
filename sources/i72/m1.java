package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.h4;
import zd2.d4;

/* loaded from: classes.dex */
public final class m1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267842d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f267843e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb2.m f267844f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f267845g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(m82.h hVar, Continuation continuation, u1 u1Var, qb2.m mVar, di5.l lVar) {
        super(2, continuation);
        this.f267842d = hVar;
        this.f267843e = u1Var;
        this.f267844f = mVar;
        this.f267845g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m1(this.f267842d, continuation, this.f267843e, this.f267844f, this.f267845g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m1 m1Var = (m1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        h4 h4Var = ((d4) this.f267843e.business(d4.class)).Y;
        if (h4Var != null) {
            h4Var.f334448o = this.f267844f.f334617g;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "newModifyAnchorBattle success", null);
        di5.l lVar = this.f267845g;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        return oh5.f0.f319900a;
    }
}
