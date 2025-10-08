package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class kj implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsMsgUI f159663d;

    public kj(SnsMsgUI snsMsgUI) {
        this.f159663d = snsMsgUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$13");
        int itemId = menuItem.getItemId();
        SnsMsgUI snsMsgUI = this.f159663d;
        if (itemId == 0) {
            SnsMsgUI.T6(snsMsgUI, snsMsgUI.f157493J);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onMMMenuItemSelected delMsg snsCommentID:%d", Integer.valueOf(snsMsgUI.f157493J));
        } else if (itemId == 1) {
            int i17 = SnsMsgUI.f157492p0;
            SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            snsMsgUI.getClass();
            SnsMethodCalculate.markStartTimeMs("notRemind", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            tw4.e1.z(snsMsgUI, snsMsgUI.getString(R.string.hbu), "", snsMsgUI.getString(R.string.hbt), snsMsgUI.getString(R.string.f46319sg), new nj(snsMsgUI), null);
            SnsMethodCalculate.markEndTimeMs("notRemind", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            uy3.e.a();
            uy3.e.f376917b.c();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onMMMenuItemSelected notRemind snsCommentID:%d", Integer.valueOf(snsMsgUI.f157493J));
        } else if (itemId == 2) {
            SnsMsgUI.M6(snsMsgUI, false);
            uy3.e.a();
            uy3.e.f376917b.c();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onMMMenuItemSelected remindImp snsCommentID:%d", Integer.valueOf(snsMsgUI.f157493J));
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$13");
    }
}
