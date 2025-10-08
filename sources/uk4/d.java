package uk4;

import com.tencent.mm.plugin.webview.luggage.f0;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewInputFooter;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes6.dex */
public class d implements a45.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f373922d;

    public d(e eVar) {
        this.f373922d = eVar;
    }

    @Override // a45.e
    public void K5(String str) {
    }

    @Override // a45.e
    public void f1(String str) {
        e eVar = this.f373922d;
        WebViewInputFooter webViewInputFooter = eVar.f373923d;
        i iVar = webViewInputFooter.f177119d;
        if (iVar != null) {
            webViewInputFooter.f177127o.getText().toString();
            com.tencent.mm.plugin.webview.luggage.e0 e0Var = ((f0) iVar).f172175a;
            e0Var.getClass();
            WebViewInputFooter webViewInputFooter2 = e0Var.f172159v;
            if (webViewInputFooter2 != null) {
                webViewInputFooter2.a();
            }
        }
        WebViewInputFooter webViewInputFooter3 = eVar.f373923d;
        webViewInputFooter3.f177127o.clearComposingText();
        webViewInputFooter3.f177127o.setText("");
    }

    @Override // a45.e
    public void z0(String str) {
        MMActivity mMActivity = this.f373922d.f373923d.f177130r;
        if (mMActivity != null) {
            co.a.makeText(mMActivity, "exceed max-length", 0).show();
        }
    }
}
