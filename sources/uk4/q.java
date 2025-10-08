package uk4;

import com.tencent.mm.plugin.webview.ui.tools.oa;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewRedesignInputFooter;
import com.tencent.mm.pluginsdk.ui.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes6.dex */
public class q implements k0 {

    /* renamed from: a */
    public final /* synthetic */ WebViewRedesignInputFooter f373935a;

    public q(WebViewRedesignInputFooter webViewRedesignInputFooter) {
        this.f373935a = webViewRedesignInputFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        try {
            WebViewRedesignInputFooter webViewRedesignInputFooter = this.f373935a;
            if (webViewRedesignInputFooter.f177150w) {
                gj4.m mVar = ((oa) webViewRedesignInputFooter.f177135e).f176573a.f173806x0;
                if (mVar != null) {
                    mVar.K(str);
                }
            } else {
                webViewRedesignInputFooter.a(str);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.WebViewInputFooter", "appendText, exp = %s", e16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        t tVar;
        WebViewRedesignInputFooter webViewRedesignInputFooter = this.f373935a;
        if (!webViewRedesignInputFooter.f177150w || (tVar = webViewRedesignInputFooter.f177135e) == null) {
            MMEditText mMEditText = webViewRedesignInputFooter.f177142o;
            if (mMEditText != null) {
                mMEditText.r();
                return;
            }
            return;
        }
        gj4.m mVar = ((oa) tVar).f176573a.f173806x0;
        if (mVar != null) {
            mVar.K("[DELETE_EMOTION]");
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
