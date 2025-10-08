package th4;

import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.MessagePanelEmoticonSearchButtonClickReportStruct;
import com.tencent.mm.plugin.websearch.webview.WebSearchWebView;
import com.tencent.mm.pluginsdk.ui.chat.i8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.search.FTSEditTextView;
import org.json.JSONObject;
import wq4.ef0;

/* loaded from: classes9.dex */
public final class e implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ k f364586d;

    public e(k kVar) {
        this.f364586d = kVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        k kVar = this.f364586d;
        n nVar = kVar.f364603n;
        if (nVar != null) {
            m2.j(nVar.f364615g, "dismiss dialog", null);
            FTSEditTextView fTSEditTextView = nVar.f364617i;
            String inEditTextQuery = fTSEditTextView.getInEditTextQuery();
            ef0 ef0Var = nVar.f364613e;
            ef0Var.f398155i = inEditTextQuery;
            fTSEditTextView.d();
            fTSEditTextView.h();
            JSONObject json = ef0Var.toJSON();
            com.tencent.mm.view.manager.d dVar = ((com.tencent.mm.view.manager.e) nVar.f364614f).f200305a;
            i8 i8Var = dVar.B;
            if (i8Var != null) {
                i8Var.a(false, 0);
            }
            Runnable runnable = dVar.L;
            if (runnable != null) {
                runnable.run();
                dVar.L = null;
            }
            MessagePanelEmoticonSearchButtonClickReportStruct messagePanelEmoticonSearchButtonClickReportStruct = new MessagePanelEmoticonSearchButtonClickReportStruct();
            messagePanelEmoticonSearchButtonClickReportStruct.f56283d = messagePanelEmoticonSearchButtonClickReportStruct.b("SessionId", json.optString("sessionId"), true);
            messagePanelEmoticonSearchButtonClickReportStruct.f56285f = 99L;
            messagePanelEmoticonSearchButtonClickReportStruct.f56287h = System.currentTimeMillis();
            messagePanelEmoticonSearchButtonClickReportStruct.k();
            ((sh4.e) ((oq.m) n0.c(oq.m.class))).aa();
            nVar.f364619n.e();
            if (nVar.f364621p) {
                nVar.a().setBackgroundColor(0);
                nVar.a().getBackground().setAlpha(0);
                nVar.a().getSettings().B(0);
            }
            nVar.a().removeJavascriptInterface("emojiWebSearchJSApi");
            nVar.a().destroy();
        }
        o oVar = kVar.f364604o;
        if (oVar != null) {
            oVar.f364628i.e();
            boolean z16 = oVar.f364630n;
            WebSearchWebView webSearchWebView = oVar.f364629m;
            if (z16) {
                webSearchWebView.getSettings().B(0);
            }
            webSearchWebView.removeJavascriptInterface("emojiWebSearchJSApi");
            webSearchWebView.destroy();
        }
    }
}
