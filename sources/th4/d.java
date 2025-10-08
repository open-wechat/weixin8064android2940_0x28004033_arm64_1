package th4;

import ah0.v;
import android.content.DialogInterface;
import android.net.Uri;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.search.FTSEditTextView;
import java.util.Arrays;
import vh4.h0;

/* loaded from: classes6.dex */
public final class d implements DialogInterface.OnShowListener {

    /* renamed from: d */
    public final /* synthetic */ k f364585d;

    public d(k kVar) {
        this.f364585d = kVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        BaseWebSearchWebView webView;
        n nVar = this.f364585d.f364603n;
        if (nVar != null) {
            String str = nVar.f364615g;
            m2.j(str, "onShow dialog", null);
            String str2 = nVar.f364613e.f398153g;
            if (str2 != null) {
                Uri uri = Uri.parse(str2);
                lf0.g gVar = new lf0.g();
                for (String str3 : uri.getQueryParameterNames()) {
                    gVar.h(str3, uri.getQueryParameter(str3));
                }
                FTSEditTextView fTSEditTextView = nVar.f364617i;
                String inEditTextQuery = fTSEditTextView.getInEditTextQuery();
                kotlin.jvm.internal.o.f(inEditTextQuery, "getInEditTextQuery(...)");
                if (inEditTextQuery.length() > 0) {
                    gVar.h("query", fTSEditTextView.getInEditTextQuery());
                }
                m2.j(str, "onUiInit " + gVar, null);
                sh4.d dVar = nVar.f364618m;
                dVar.getClass();
                vh4.c cVar = dVar.f381850a;
                if (cVar == null || (webView = cVar.getWebView()) == null) {
                    return;
                }
                String string = gVar.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                try {
                    m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onUiInit", string);
                    String str4 = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onUiInit", "onUiInit", string}, 3));
                    kotlin.jvm.internal.o.f(str4, "format(...)");
                    v.V(new h0(webView, str4));
                } catch (Exception e16) {
                    m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
                }
            }
        }
    }
}
