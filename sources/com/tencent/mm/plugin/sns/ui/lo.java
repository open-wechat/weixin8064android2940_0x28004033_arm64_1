package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Set;

/* loaded from: classes4.dex */
public class lo implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsStrangerCommentDetailUI f159867d;

    public lo(SnsStrangerCommentDetailUI snsStrangerCommentDetailUI) {
        this.f159867d = snsStrangerCommentDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$3");
        int i16 = SnsStrangerCommentDetailUI.f157636z;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsStrangerCommentDetailUI snsStrangerCommentDetailUI = this.f159867d;
        snsStrangerCommentDetailUI.getClass();
        SnsMethodCalculate.markStartTimeMs("showMenuDialog", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        String[] strArr = new String[1];
        com.tencent.mm.storage.d3 d3Var = snsStrangerCommentDetailUI.f157653x;
        if (d3Var == null) {
            snsStrangerCommentDetailUI.f157653x = new com.tencent.mm.storage.d3();
            SnsMethodCalculate.markEndTimeMs("showMenuDialog", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        } else {
            if (!d3Var.u2()) {
                com.tencent.mm.storage.d3 d3Var2 = snsStrangerCommentDetailUI.f157653x;
                Set set = nt0.b2.f314095a;
                nh5.a.g(null, d3Var2 != null);
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3Var2.h1(), true);
                if (d3VarN != null && !com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
                    d3Var2 = d3VarN;
                }
                d3Var2.setType(d3Var2.getType() | 2);
                nt0.b2.e0(d3Var2, true);
            }
            if (snsStrangerCommentDetailUI.f157653x.r2()) {
                strArr[0] = snsStrangerCommentDetailUI.getString(R.string.bfh);
            } else {
                strArr[0] = snsStrangerCommentDetailUI.getString(R.string.bfc);
            }
            tw4.e1.h(snsStrangerCommentDetailUI, "", strArr, "", false, new mo(snsStrangerCommentDetailUI));
            SnsMethodCalculate.markEndTimeMs("showMenuDialog", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        }
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$3");
        return true;
    }
}
