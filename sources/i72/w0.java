package i72;

import com.tencent.mm.plugin.finder.live.plugin.q7;
import com.tencent.mm.plugin.finder.live.plugin.sa;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.h4;
import zd2.d4;

/* loaded from: classes3.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267980d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f267981e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u1 f267982f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h4 f267983g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(m82.h hVar, Continuation continuation, di5.l lVar, u1 u1Var, h4 h4Var) {
        super(2, continuation);
        this.f267980d = hVar;
        this.f267981e = lVar;
        this.f267982f = u1Var;
        this.f267983g = h4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w0(this.f267980d, continuation, this.f267981e, this.f267982f, this.f267983g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w0 w0Var = (w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ba2.s1 s1VarV1;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Object obj2 = null;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "anchorNewAcceptBattle success ", null);
        di5.l lVar = this.f267981e;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        if (((d4) this.f267982f.business(d4.class)).f443706s.size() <= 1) {
            sa saVar = (sa) this.f267982f.E3(sa.class);
            if (saVar != null) {
                saVar.y1();
            }
            sa saVar2 = (sa) this.f267982f.E3(sa.class);
            if (saVar2 != null) {
                saVar2.w1();
            }
            q7 q7Var = (q7) this.f267982f.E3(q7.class);
            if (q7Var != null) {
                q7Var.H1(2);
            }
        } else {
            h4 h4Var = this.f267983g;
            h4Var.f334438e = 5;
            List list = h4Var.f334439f;
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (kotlin.jvm.internal.o.b(((xd2.k) next).f422671a, ((zd2.v0) this.f267982f.business(zd2.v0.class)).f444185n)) {
                        obj2 = next;
                        break;
                    }
                }
            }
            xd2.k kVar = (xd2.k) obj2;
            if (kVar != null) {
                kVar.f422675e = true;
            }
            sa saVar3 = (sa) this.f267982f.E3(sa.class);
            if (saVar3 != null && (s1VarV1 = saVar3.v1()) != null) {
                wa2.m mVarB = ((wa2.w) s1VarV1).b();
                mVarB.f390158e.setVisibility(0);
                mVarB.f390159f.setVisibility(8);
                mVarB.f390156c.setVisibility(4);
                mVarB.f390155b.setVisibility(4);
            }
        }
        return oh5.f0.f319900a;
    }
}
