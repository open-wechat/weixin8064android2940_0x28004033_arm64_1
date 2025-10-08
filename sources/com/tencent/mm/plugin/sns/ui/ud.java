package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ud implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ SnsAdStreamVideoPlayUI f160695d;

    public ud(SnsAdStreamVideoPlayUI snsAdStreamVideoPlayUI) {
        this.f160695d = snsAdStreamVideoPlayUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$1");
        if (g4Var.z()) {
            g4Var.a(1002, R.string.j8t);
            g4Var.a(1003, R.string.j8u);
            int i16 = SnsAdStreamVideoPlayUI.L;
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            boolean z16 = this.f160695d.f157042q;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            if (!z16) {
                g4Var.a(1004, R.string.j8r);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$1");
    }
}
