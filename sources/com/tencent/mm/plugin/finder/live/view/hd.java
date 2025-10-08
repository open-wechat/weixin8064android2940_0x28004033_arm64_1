package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.Map;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class hd implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SimpleLivingCardView f110000a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderItem f110001b;

    public hd(SimpleLivingCardView simpleLivingCardView, FinderItem finderItem) {
        this.f110000a = simpleLivingCardView;
        this.f110001b = finderItem;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[4];
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        oh5.l lVar = new oh5.l("behaviour_session_id", strYa);
        boolean z16 = false;
        lVarArr[0] = lVar;
        SimpleLivingCardView simpleLivingCardView = this.f110000a;
        al2 reportObj = simpleLivingCardView.getReportObj();
        lVarArr[1] = new oh5.l("finder_context_id", reportObj != null ? reportObj.getString(1) : null);
        al2 reportObj2 = simpleLivingCardView.getReportObj();
        lVarArr[2] = new oh5.l("finder_tab_context_id", reportObj2 != null ? reportObj2.getString(2) : null);
        jp1 liveInfo = this.f110001b.getLiveInfo();
        if (liveInfo != null && liveInfo.getInteger(2) == 1) {
            z16 = true;
        }
        lVarArr[3] = new oh5.l("live_enter_status", Integer.valueOf(z16 ? 1 : 2));
        return ph5.c1.j(lVarArr);
    }
}
