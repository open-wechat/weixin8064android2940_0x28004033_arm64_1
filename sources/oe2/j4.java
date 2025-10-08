package oe2;

import xm2.oa;

/* loaded from: classes14.dex */
public final class j4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l4 f318974d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dm.n f318975e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dm.g f318976f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(l4 l4Var, dm.n nVar, dm.g gVar) {
        super(0);
        this.f318974d = l4Var;
        this.f318975e = nVar;
        this.f318976f = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        l4 l4Var = this.f318974d;
        oa oaVar = l4Var.f318997e;
        if (oaVar != null) {
            oaVar.q(l4Var.f318996d, this.f318975e, this.f318976f);
        }
        return oh5.f0.f319900a;
    }
}
