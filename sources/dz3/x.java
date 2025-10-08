package dz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.y0;

/* loaded from: classes4.dex */
public final class x implements y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f217634d;

    public x(d0 d0Var) {
        this.f217634d = d0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$setupBottomSheet$3");
        m2.j("MicroMsg.Improve.ToolBarUIC", "BottomSheet Dismiss", null);
        SnsMethodCalculate.markStartTimeMs("report$default", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        this.f217634d.F3(0, 0);
        SnsMethodCalculate.markEndTimeMs("report$default", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$setupBottomSheet$3");
    }
}
