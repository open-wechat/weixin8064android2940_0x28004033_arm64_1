package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class wj implements tw4.f6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsMsgUI f161465a;

    public wj(SnsMsgUI snsMsgUI) {
        this.f161465a = snsMsgUI;
    }

    @Override // tw4.f6
    public void a(View view, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("performItemClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$6");
        this.f161465a.f157494e.performItemClick(view, i16, i17);
        SnsMethodCalculate.markEndTimeMs("performItemClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$6");
    }
}
