package gq2;

import android.view.View;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthTransparentUI;

/* loaded from: classes10.dex */
public class c extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ FingerPrintAuthTransparentUI f255370d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI) {
        super(false);
        this.f255370d = fingerPrintAuthTransparentUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI = this.f255370d;
        com.tencent.mm.ui.widget.dialog.h2 h2Var = fingerPrintAuthTransparentUI.f128800f;
        if (h2Var != null) {
            h2Var.cancel();
        }
        fingerPrintAuthTransparentUI.T6();
        fingerPrintAuthTransparentUI.finish();
    }
}
