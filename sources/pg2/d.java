package pg2;

import oh5.f0;
import wq4.al2;

/* loaded from: classes9.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g f327033d;

    /* renamed from: e */
    public final /* synthetic */ al2 f327034e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, al2 al2Var) {
        super(0);
        this.f327033d = gVar;
        this.f327034e = al2Var;
    }

    @Override // di5.a
    public Object invoke() {
        g gVar = this.f327033d;
        if (!gVar.f327047o) {
            gVar.f327047o = true;
            ah0.v.K("LbsPresenter_requestLbs", true, new c(gVar, this.f327034e));
        }
        return f0.f319900a;
    }
}
