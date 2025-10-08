package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class vj implements tw4.b6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsMsgUI f160827a;

    public vj(SnsMsgUI snsMsgUI) {
        this.f160827a = snsMsgUI;
    }

    @Override // tw4.b6
    public int a(View view) {
        SnsMethodCalculate.markStartTimeMs("getViewPosition", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$5");
        int positionForView = this.f160827a.f157494e.getPositionForView(view);
        SnsMethodCalculate.markEndTimeMs("getViewPosition", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$5");
        return positionForView;
    }
}
