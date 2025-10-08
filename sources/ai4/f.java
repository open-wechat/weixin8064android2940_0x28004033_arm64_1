package ai4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.websearch.webview.WebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class f implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ l f3662d;

    public f(l lVar) {
        this.f3662d = lVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        l lVar = this.f3662d;
        n nVar = lVar.f3684n;
        if (nVar != null) {
            m2.j(nVar.f3692g, "dismiss dialog", null);
            nVar.f3690e.f411377i = nVar.f3693h.getInEditTextQuery();
            nVar.f3691f.onDismiss();
            nVar.f3695m.e();
            WebSearchWebView webSearchWebView = nVar.f3696n;
            webSearchWebView.removeJavascriptInterface("tagWebSearchJSApi");
            webSearchWebView.destroy();
        }
        o oVar = lVar.f3685o;
        if (oVar != null) {
            oVar.f3702i.e();
            WebSearchWebView webSearchWebView2 = oVar.f3703m;
            webSearchWebView2.removeJavascriptInterface("tagWebSearchJSApi");
            webSearchWebView2.destroy();
        }
    }
}
