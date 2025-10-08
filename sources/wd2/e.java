package wd2;

import com.tencent.mm.plugin.finder.live.viewmodel.component.FinderLiveExitAnimateOpUIC;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveExitAnimateOpUIC f390842d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(FinderLiveExitAnimateOpUIC finderLiveExitAnimateOpUIC) {
        super(0);
        this.f390842d = finderLiveExitAnimateOpUIC;
    }

    @Override // di5.a
    public Object invoke() {
        if (((f82.j0) ((y00.n0) bv4.n0.c(y00.n0.class))).q9()) {
            y72.m.f432745a.c();
        }
        y72.m mVar = y72.m.f432745a;
        FinderLiveExitAnimateOpUIC finderLiveExitAnimateOpUIC = this.f390842d;
        y72.r rVarF = mVar.f(finderLiveExitAnimateOpUIC.f110547h);
        StringBuilder sb6 = new StringBuilder("directorHashCode: ");
        sb6.append(finderLiveExitAnimateOpUIC.f110550n);
        sb6.append(" direct: ");
        boolean z16 = false;
        sb6.append(rVarF != null ? rVarF.hashCode() : 0);
        String string = sb6.toString();
        String str = finderLiveExitAnimateOpUIC.f110543d;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        if (rVarF instanceof y72.i) {
            y72.i iVar = (y72.i) rVarF;
            if (iVar.d().f432761h != null && iVar.hashCode() == finderLiveExitAnimateOpUIC.f110550n) {
                com.tencent.mm.sdk.platformtools.m2.e(str, "checkLeak auto stop " + finderLiveExitAnimateOpUIC.f110547h + " scene: " + iVar.d().f432754a, null);
                rVarF.c();
                mVar.d();
                xh0.w wVar = iVar.d().f432761h;
                if (wVar != null) {
                    xh0.w.s(wVar, true, false, false, 6, null);
                }
            }
        }
        d15.f fVar = d15.v.f207547g;
        String key = String.valueOf(finderLiveExitAnimateOpUIC.f110547h);
        kotlin.jvm.internal.o.g(key, "key");
        com.tencent.mm.sdk.platformtools.m2.j("ViewFluentPerformer", "removePerformer key: ".concat(key), null);
        Object objRemove = d15.v.f207549i.remove(key);
        d15.v vVar = objRemove instanceof d15.v ? (d15.v) objRemove : null;
        if (vVar != null) {
            Object objD = vVar.d("key_player");
            xh0.w wVar2 = objD instanceof xh0.w ? (xh0.w) objD : null;
            StringBuilder sb7 = new StringBuilder("performerDirectorHashCode: ");
            sb7.append(finderLiveExitAnimateOpUIC.f110551o);
            sb7.append(" code: ");
            sb7.append(vVar.hashCode());
            sb7.append(" playing: ");
            sb7.append(wVar2 != null ? Boolean.valueOf(((xh0.t) wVar2).u()) : null);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
            if ((rVarF != null ? rVarF.hashCode() : 0) == finderLiveExitAnimateOpUIC.f110550n) {
                if (wVar2 != null && ((xh0.t) wVar2).u()) {
                    z16 = true;
                }
                if (z16) {
                    xh0.w.s(wVar2, true, false, false, 6, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
