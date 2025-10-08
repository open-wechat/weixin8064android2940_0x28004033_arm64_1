package m04;

import android.os.SystemClock;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.n85;

/* loaded from: classes9.dex */
public final class f1 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d */
    public final /* synthetic */ di5.a f301712d;

    /* renamed from: e */
    public final /* synthetic */ l1 f301713e;

    public f1(di5.a aVar, l1 l1Var) {
        this.f301712d = aVar;
        this.f301713e = l1Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$setOnSheetDismissListener$1");
        this.f301712d.invoke();
        l1 l1Var = this.f301713e;
        ((ScanCodeSheetItemLogic) l1Var.e()).n();
        n85 n85VarF = l1Var.f();
        if (n85VarF != null) {
            n85VarF.f405500d = 1;
            n85VarF.f405508o = (int) (SystemClock.elapsedRealtime() - n85VarF.f405511r);
        }
        rp4.a.f347724a.a(l1Var.c());
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$setOnSheetDismissListener$1");
    }
}
