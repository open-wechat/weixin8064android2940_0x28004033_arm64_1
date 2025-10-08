package wd2;

import com.tencent.mm.autogen.events.FinderSquareLiveViewLayoutEvent;
import com.tencent.mm.plugin.finder.live.fragment.FinderLiveVisitorFragment;
import com.tencent.mm.plugin.finder.live.viewmodel.component.FinderLiveExitAnimateOpUIC;
import qb2.nc;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y72.r f390875d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveExitAnimateOpUIC f390876e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorFragment f390877f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(y72.r rVar, FinderLiveExitAnimateOpUIC finderLiveExitAnimateOpUIC, FinderLiveVisitorFragment finderLiveVisitorFragment) {
        super(0);
        this.f390875d = rVar;
        this.f390876e = finderLiveExitAnimateOpUIC;
        this.f390877f = finderLiveVisitorFragment;
    }

    @Override // di5.a
    public Object invoke() {
        vh0.i iVar;
        boolean z16 = this.f390875d instanceof y72.i;
        FinderLiveExitAnimateOpUIC finderLiveExitAnimateOpUIC = this.f390876e;
        if (z16) {
            FinderSquareLiveViewLayoutEvent finderSquareLiveViewLayoutEvent = new FinderSquareLiveViewLayoutEvent();
            finderSquareLiveViewLayoutEvent.f51670g.f212597a = finderLiveExitAnimateOpUIC.f110547h;
            finderSquareLiveViewLayoutEvent.e();
        }
        nc ncVar = nc.f334681a;
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        vh0.g gVar = (x0Var == null || (iVar = x0Var.f444319s) == null) ? null : iVar.f381704b;
        if (gVar != null && gVar.f381692l == 1) {
            ni0.s sVarQ0 = ncVar.q0();
            sh0.u uVar = sVarQ0 != null ? sVarQ0.G1 : null;
            if (uVar != null) {
                h62.z zVar = (h62.z) ncVar.i(h62.z.class);
                uVar.a(zVar != null ? zVar.C3() : null);
            }
            com.tencent.mm.sdk.platformtools.m2.j(finderLiveExitAnimateOpUIC.f110543d, "onDirectorExit need reSwitch to video", null);
        }
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveExitAnimateOpUIC.f110543d, "onDirectorExit start finish", null);
        FinderLiveVisitorFragment fragment = this.f390877f;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        bc2.a aVarD3 = ((o6) d05.z.f207384a.b(fragment).a(o6.class)).D3();
        if (aVarD3 != null) {
            fe2.l5 l5Var = (fe2.l5) aVarD3;
            if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(l5Var.f389182b)) {
                l5Var.f228168h1 = true;
            }
        }
        finderLiveExitAnimateOpUIC.C3("onDirectorExit");
        return oh5.f0.f319900a;
    }
}
