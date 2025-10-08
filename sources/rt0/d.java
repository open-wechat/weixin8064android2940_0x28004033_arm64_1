package rt0;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.tencent.mm.model.gdpr.ui.MPGdprPolicyUI;
import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.plugin.webview.ui.tools.widget.x1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import wq4.op5;
import wq4.pp5;

/* loaded from: classes6.dex */
public class d implements x1 {

    /* renamed from: a */
    public final /* synthetic */ MPGdprPolicyUI f349403a;

    public d(MPGdprPolicyUI mPGdprPolicyUI) {
        this.f349403a = mPGdprPolicyUI;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.x1
    public void a(MMWebView mMWebView, String str) {
        this.f349403a.runOnUiThread(new b(this));
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.x1
    public boolean b(Bundle bundle) {
        this.f349403a.runOnUiThread(new a(this));
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.x1
    public boolean c(String str) {
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w1
    public boolean callback(int i16, Bundle bundle) {
        if (i16 == 200) {
            boolean z16 = bundle.getBoolean("OnMPGdprPolicyAgreement_KIsAgree", false);
            String str = MPGdprPolicyUI.f66274m;
            MPGdprPolicyUI mPGdprPolicyUI = this.f349403a;
            ResultReceiver resultReceiver = mPGdprPolicyUI.f66279i;
            if (resultReceiver != null) {
                resultReceiver.send(z16 ? 1 : -1, null);
            }
            mPGdprPolicyUI.f66279i = null;
            if (z16 && !x8.K0(mPGdprPolicyUI.f66278h) && mPGdprPolicyUI.f66277g.f66264e != 0) {
                i iVar = new i();
                op5 op5Var = new op5();
                op5Var.f406717d = mPGdprPolicyUI.f66278h;
                op5Var.f406718e = mPGdprPolicyUI.f66277g.f66264e;
                l lVar = new l();
                lVar.f66574a = op5Var;
                lVar.f66575b = new pp5();
                lVar.f66577d = 2734;
                lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/setgdrpauth";
                iVar.k(lVar.a());
                iVar.j();
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.x1
    public void d(MMWebView mMWebView, String str) {
        this.f349403a.runOnUiThread(new c(this));
    }
}
