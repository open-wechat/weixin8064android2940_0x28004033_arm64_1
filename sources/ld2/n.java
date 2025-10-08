package ld2;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes3.dex */
public final class n implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f297712d;

    public n(p pVar) {
        this.f297712d = pVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        p.a(this.f297712d);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ContinuousClickManager", "ContinuousClickManager Timer callback: clickCnt = " + this.f297712d.f297745g + ", state = " + this.f297712d.f297743e.name() + ", lastClickCnt = " + this.f297712d.f297746h, null);
        if (this.f297712d.f297746h != this.f297712d.f297745g) {
            int i16 = this.f297712d.f297745g - this.f297712d.f297746h;
            p pVar = this.f297712d;
            pVar.f297746h = pVar.f297745g;
            if (i16 < 0) {
                p pVar2 = this.f297712d;
                j jVar = j.f297680d;
                pVar2.e(jVar);
                p pVar3 = this.f297712d;
                i iVar = pVar3.f297750l;
                if (iVar != null) {
                    i.b(iVar, pVar3.f297752n, this.f297712d.f297745g, 0, jVar, this.f297712d.f297744f, false, this.f297712d.f297749k, 32, null);
                }
                return false;
            }
            p pVar4 = this.f297712d;
            i iVar2 = pVar4.f297750l;
            if (iVar2 != null) {
                i.b(iVar2, pVar4.f297752n, this.f297712d.f297745g, i16, this.f297712d.f297743e, this.f297712d.f297744f, false, this.f297712d.f297749k, 32, null);
            }
            k2 k2Var = this.f297712d.f297753o;
            k2Var.a("onTimerExpired", i16, k2Var.b(true));
        }
        p pVar5 = this.f297712d;
        if (!pVar5.f297748j || System.currentTimeMillis() - pVar5.f297747i < 3000) {
            return true;
        }
        p pVar6 = this.f297712d;
        j jVar2 = j.f297680d;
        pVar6.e(jVar2);
        p pVar7 = this.f297712d;
        i iVar3 = pVar7.f297750l;
        if (iVar3 == null) {
            return false;
        }
        i.b(iVar3, pVar7.f297752n, this.f297712d.f297745g, 0, jVar2, this.f297712d.f297744f, false, this.f297712d.f297749k, 32, null);
        return false;
    }
}
