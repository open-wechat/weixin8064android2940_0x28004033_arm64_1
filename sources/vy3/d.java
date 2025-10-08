package vy3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import s35.k;

/* loaded from: classes4.dex */
public final class d implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveSnsTimelineUI f387207d;

    public d(ImproveSnsTimelineUI improveSnsTimelineUI) {
        this.f387207d = improveSnsTimelineUI;
    }

    @Override // s35.k
    public final void h6(int i16) {
        SnsMethodCalculate.markStartTimeMs("onStatusBarHeightChange", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI$fixActionBarStuff$1");
        int i17 = ImproveSnsTimelineUI.f158852u;
        SnsMethodCalculate.markStartTimeMs("access$getActionBarContainer$p", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        View view = this.f387207d.f158853t;
        SnsMethodCalculate.markEndTimeMs("access$getActionBarContainer$p", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        if (view != null) {
            view.setPadding(0, i16, 0, 0);
        }
        SnsMethodCalculate.markEndTimeMs("onStatusBarHeightChange", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI$fixActionBarStuff$1");
    }
}
