package dz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.x0;

/* loaded from: classes4.dex */
public final class y implements x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f217635a;

    public y(boolean z16) {
        this.f217635a = z16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public final void a() {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$setupBottomSheet$4");
        m2.j("MicroMsg.Improve.ToolBarUIC", "BottomSheet click cancel", null);
        kx3.b.f294493a.a(this.f217635a, 0, 1);
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$setupBottomSheet$4");
    }
}
