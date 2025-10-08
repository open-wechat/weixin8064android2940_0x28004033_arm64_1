package kz3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog;

/* loaded from: classes3.dex */
public final class j0 extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // kz3.g
    public void a(View view) {
        SnsMethodCalculate.markStartTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveGroupClick");
        nz3.p pVarC = c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveGroupClick");
            return;
        }
        SnsGroupDialog snsGroupDialog = new SnsGroupDialog(b(), (int) pVarC.Z0(), 1, 2);
        snsGroupDialog.show();
        snsGroupDialog.f341338o = i0.f294722d;
        SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveGroupClick");
    }
}
