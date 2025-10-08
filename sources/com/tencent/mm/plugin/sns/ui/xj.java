package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class xj implements tw4.e6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsMsgUI f161690a;

    public xj(SnsMsgUI snsMsgUI) {
        this.f161690a = snsMsgUI;
    }

    @Override // tw4.e6
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onItemDel", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$7");
        if (obj == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsMsgUI", "onItemDel object null", null);
            SnsMethodCalculate.markEndTimeMs("onItemDel", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$7");
            return;
        }
        try {
            SnsMsgUI.T6(this.f161690a, com.tencent.mm.sdk.platformtools.x8.D1(obj.toString(), 0));
            SnsMethodCalculate.markEndTimeMs("onItemDel", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$7");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsMsgUI", "onItemDel object not int", null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsMsgUI", e16, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("onItemDel", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$7");
        }
    }
}
