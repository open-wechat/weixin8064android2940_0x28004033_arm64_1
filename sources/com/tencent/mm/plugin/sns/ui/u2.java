package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes6.dex */
public class u2 extends x6 {
    @Override // com.tencent.mm.plugin.sns.ui.xi, android.widget.ExpandableListAdapter
    public int getGroupCount() {
        SnsMethodCalculate.markStartTimeMs("getGroupCount", "com.tencent.mm.plugin.sns.ui.FinderPrivacyLabelUIAdapter");
        ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).getClass();
        if (((Number) ((o32.g) ((oh5.n) a20.f119203r9).getValue()).p()).intValue() == 1) {
            SnsMethodCalculate.markEndTimeMs("getGroupCount", "com.tencent.mm.plugin.sns.ui.FinderPrivacyLabelUIAdapter");
            return 5;
        }
        SnsMethodCalculate.markEndTimeMs("getGroupCount", "com.tencent.mm.plugin.sns.ui.FinderPrivacyLabelUIAdapter");
        return 4;
    }
}
