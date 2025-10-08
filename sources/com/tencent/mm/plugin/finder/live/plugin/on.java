package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;

/* loaded from: classes3.dex */
public final class on implements ld2.i {

    /* renamed from: a */
    public final /* synthetic */ no f107747a;

    public on(no noVar) {
        this.f107747a = noVar;
    }

    public boolean c(View view, int i16, int i17, ld2.j state, qb2.g comboData, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(comboData, "comboData");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "batchCallback on " + state + ", clickCnt:" + i16 + ", diffCnt is " + i17 + ", comboId is " + comboData.f334374b + ", needCheckBalance:" + z16 + ", networkEnable:" + this.f107747a.S + " isFromPatchSend: " + z17, null);
        if (mn.f107464a[state.ordinal()] == 1) {
            no noVar = this.f107747a;
            if (noVar.U) {
                aj0.b bVar = aj0.b.Y1;
                Bundle bundle = new Bundle();
                bundle.putInt("PARAM_FINDER_LIVE_MEMBER_LIST_AUTOREFRESH_VALUE", noVar.V);
                noVar.f107594p.statusChange(bVar, bundle);
            }
            this.f107747a.A1();
            return true;
        }
        String str = this.f107747a.f107597r;
        qb2.w6 w6Var = qb2.w6.f335063a;
        w6Var.h(str, false);
        z52.h hVarE = w6Var.e(str);
        if (str == null || hVarE == null) {
            no noVar2 = this.f107747a;
            noVar2.getClass();
            ah0.v.V(new eo(null, noVar2));
            this.f107747a.D1();
            return false;
        }
        if (!z16 || z17) {
            int i18 = z17 ? i17 : 1;
            int iR0 = ((int) hVarE.R0()) * i18;
            ld2.p pVar = this.f107747a.K;
            boolean z18 = pVar != null ? pVar.f297751m : true;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "batchCallback quota batchCount: " + i18 + ", totalPrice: " + iR0 + "  curBalance: " + ((zd2.v0) this.f107747a.P0(zd2.v0.class)).f444163i3 + "isCurrentSingleClickEnable: " + z18, null);
            if (!z18) {
                return true;
            }
            no.B1(this.f107747a, str, i17, comboData, false, z17, 8, null);
            return true;
        }
        int iR02 = (int) hVarE.R0();
        long j16 = ((zd2.v0) this.f107747a.P0(zd2.v0.class)).f444163i3;
        int iCeil = (j16 >= 0 || iR02 <= 0) ? i17 : i17 - ((int) Math.ceil(((-j16) * 1.0d) / iR02));
        if (!this.f107747a.v1(iR02, false)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "batchCallback quota disable, safeDiffCnt - 1", null);
            iCeil--;
        }
        int i19 = iCeil;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "batchCallback price = " + iR02 + ", realTimeBalance = " + j16 + ", safeDiffCnt = " + i19, null);
        if (i19 <= 0) {
            return true;
        }
        no.B1(this.f107747a, str, i19, comboData, false, false, 24, null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x05de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(android.view.View r33, int r34, ld2.j r35, qb2.g r36, int r37, boolean r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.on.d(android.view.View, int, ld2.j, qb2.g, int, boolean):boolean");
    }
}
