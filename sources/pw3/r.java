package pw3;

import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import w80.g2;

/* loaded from: classes4.dex */
public class r implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f331548d;

    public r(a0 a0Var) {
        this.f331548d = a0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$2");
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        a0 a0Var = this.f331548d;
        g2 g2Var = a0Var.f331363c;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        ((ScanCodeSheetItemLogic) g2Var).n();
        a0Var.m();
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$2");
    }
}
