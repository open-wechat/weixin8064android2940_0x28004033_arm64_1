package u04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes4.dex */
public final class f0 extends t {

    /* renamed from: n */
    public r3 f368824n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(s04.b pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
    }

    @Override // s04.a
    public String d() {
        SnsMethodCalculate.markStartTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
        SnsMethodCalculate.markEndTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
        return "SnsPublish.MultiPicDialogPc";
    }

    @Override // s04.a
    public void i() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
        super.i();
        this.f368824n = null;
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
    }

    public final void p() {
        SnsMethodCalculate.markStartTimeMs("dismissCommitLoadingDialog", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
        kotlinx.coroutines.l.d(o().q(), null, null, new d0(this, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("dismissCommitLoadingDialog", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
    }

    public final void q() {
        SnsMethodCalculate.markStartTimeMs("showCommitLoadingDialog", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
        kotlinx.coroutines.l.d(o().q(), null, null, new e0(this, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("showCommitLoadingDialog", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
    }
}
