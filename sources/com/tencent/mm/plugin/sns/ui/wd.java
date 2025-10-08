package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class wd implements com.tencent.mm.ui.widget.dialog.y0 {
    public wd(SnsAdStreamVideoPlayUI snsAdStreamVideoPlayUI) {
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$3");
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$3");
    }
}
