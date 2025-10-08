package kz3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class x extends g {

    /* renamed from: f */
    public final w f294765f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f294765f = new w(this, context);
    }

    @Override // kz3.g
    public View.OnCreateContextMenuListener d() {
        SnsMethodCalculate.markStartTimeMs("getMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveContentClick");
        SnsMethodCalculate.markEndTimeMs("getMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveContentClick");
        return this.f294765f;
    }
}
