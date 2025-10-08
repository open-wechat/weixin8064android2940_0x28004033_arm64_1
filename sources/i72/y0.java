package i72;

import com.tencent.mm.plugin.finder.live.plugin.q7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f268004d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f268005e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f268006f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(m82.h hVar, Continuation continuation, u1 u1Var, di5.l lVar) {
        super(2, continuation);
        this.f268004d = hVar;
        this.f268005e = u1Var;
        this.f268006f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y0(this.f268004d, continuation, this.f268005e, this.f268006f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y0 y0Var = (y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f268004d).f303333b).f303331a;
        if (jVar == null || (str = jVar.f23799g) == null) {
            str = "";
        }
        int i16 = jVar != null ? jVar.f23798f : 0;
        int i17 = jVar != null ? jVar.f23797e : 0;
        u1 u1Var = this.f268005e;
        q7 q7Var = (q7) u1Var.E3(q7.class);
        if (q7Var != null) {
            q7Var.G1(0);
        }
        if (str.length() > 0) {
            u7.g(u1Var.B3(), str);
        }
        di5.l lVar = this.f268006f;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "anchorNewCloseBattle fail, errCode: " + i16 + " errMsg: " + str + " errType: " + i17, null);
        return oh5.f0.f319900a;
    }
}
