package kz3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class z0 extends n0 {

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f294771g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f294771g = oh5.h.a(new y0(this));
    }

    @Override // kz3.g
    public View.OnCreateContextMenuListener d() {
        SnsMethodCalculate.markStartTimeMs("getMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveOtherClick");
        SnsMethodCalculate.markStartTimeMs("getLinkMenuListner", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveOtherClick");
        com.tencent.mm.plugin.sns.ui.listener.h1 h1Var = (com.tencent.mm.plugin.sns.ui.listener.h1) ((oh5.n) this.f294771g).getValue();
        SnsMethodCalculate.markEndTimeMs("getLinkMenuListner", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveOtherClick");
        SnsMethodCalculate.markEndTimeMs("getMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveOtherClick");
        return h1Var;
    }
}
