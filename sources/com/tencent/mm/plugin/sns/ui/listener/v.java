package com.tencent.mm.plugin.sns.ui.listener;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes4.dex */
public class v implements t1 {
    public v(x xVar) {
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        SnsMethodCalculate.markStartTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$20$1");
        SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$20$1");
    }
}
