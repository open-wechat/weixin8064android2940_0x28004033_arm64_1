package com.tencent.mm.plugin.fav.ui.detail;

import java.util.Map;
import vz1.g4;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BaseFavDetailReportUI f95104d;

    public c(BaseFavDetailReportUI baseFavDetailReportUI) {
        this.f95104d = baseFavDetailReportUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseFavDetailReportUI baseFavDetailReportUI = this.f95104d;
        baseFavDetailReportUI.f95016h.f387326t = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().t9((int) baseFavDetailReportUI.f95016h.f387309c) + 1;
        vz1.e2 e2Var = baseFavDetailReportUI.f95016h;
        Map map = vz1.f2.f387329a;
        ql3.f.INSTANCE.kvStat(15098, e2Var.toString());
        String.format("scene[%s],index[%s],favId[%s],type[%s],infoLength[%s],source[%s],timestamp[%s],detailPeriod[%s],subDetailPeriod[%s],needOpenOtherApp[%s],subDetailCount[%s],shareFriendCount[%s],shareSnsCount[%s],editContentCount[%s],editTagCount[%s],isDelete[%s],isScrollBottom[%s],subScene[%s]", Integer.valueOf(e2Var.f387307a), Integer.valueOf(e2Var.f387308b), Long.valueOf(e2Var.f387309c), Integer.valueOf(e2Var.f387310d), e2Var.f387311e, Integer.valueOf(e2Var.f387312f), Long.valueOf(e2Var.f387313g), Long.valueOf(e2Var.f387314h), Long.valueOf(e2Var.f387315i), Integer.valueOf(e2Var.f387316j ? 1 : 0), Integer.valueOf(e2Var.f387317k), Integer.valueOf(e2Var.f387318l), Integer.valueOf(e2Var.f387319m), Integer.valueOf(e2Var.f387320n), Integer.valueOf(e2Var.f387321o), Integer.valueOf(e2Var.f387322p ? 1 : 0), Integer.valueOf(e2Var.f387323q ? 1 : 0), Integer.valueOf(e2Var.f387324r));
    }
}
