package c81;

import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class d implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d */
    public final /* synthetic */ e f20675d;

    public d(e eVar) {
        this.f20675d = eVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        com.tencent.mm.plugin.webview.stub.v0 v0Var;
        e eVar = this.f20675d;
        m mVar = eVar.f20681d;
        mVar.f20731n = null;
        mVar.f20730m = null;
        ((ScanCodeSheetItemLogic) mVar.f20736s).n();
        m mVar2 = eVar.f20681d;
        vk4.s sVar = mVar2.f20735r;
        if (sVar == null || (v0Var = mVar2.f20652f) == null) {
            return;
        }
        try {
            v0Var.z5(sVar.f384089c);
            eVar.f20681d.f20735r.b();
        } catch (Exception unused) {
            m2.e("MicroMsg.AppBrand.HTMLViewScanHelper", "cancel capture failed", null);
        }
    }
}
