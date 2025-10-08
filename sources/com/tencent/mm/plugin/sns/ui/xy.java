package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class xy extends l1 {
    public xy(Context context) {
        super(context, 2, "", 0, "");
        SnsMethodCalculate.markStartTimeMs("setLoadingEndInvisible", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        this.f159693h = false;
        SnsMethodCalculate.markEndTimeMs("setLoadingEndInvisible", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
    }

    @Override // com.tencent.mm.plugin.sns.ui.l1
    public int m() {
        SnsMethodCalculate.markStartTimeMs("timelineScene", "com.tencent.mm.plugin.sns.ui.WsFoldDetailTimeLine");
        SnsMethodCalculate.markEndTimeMs("timelineScene", "com.tencent.mm.plugin.sns.ui.WsFoldDetailTimeLine");
        return 1;
    }
}
