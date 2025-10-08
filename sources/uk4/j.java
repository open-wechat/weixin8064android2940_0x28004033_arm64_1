package uk4;

import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.na;
import com.tencent.mm.plugin.webview.ui.tools.newjsapi.ob;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewRedesignInputFooter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class j implements a45.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewRedesignInputFooter f373928d;

    public j(WebViewRedesignInputFooter webViewRedesignInputFooter) {
        this.f373928d = webViewRedesignInputFooter;
    }

    @Override // a45.e
    public void K5(String str) {
    }

    @Override // a45.e
    public void f1(String str) {
        WebViewRedesignInputFooter webViewRedesignInputFooter = this.f373928d;
        u uVar = webViewRedesignInputFooter.f177134d;
        if (uVar != null) {
            String text = webViewRedesignInputFooter.f177142o.getText().toString();
            m2.j("MicroMsg.WebViewUI", "keyboard onTextSend, text = %s", text);
            WebViewUI webViewUI = ((na) uVar).f175813a;
            c3 c3Var = webViewUI.C1;
            if (c3Var == null) {
                m2.j("MicroMsg.WebViewUI", "controller == null", null);
            } else {
                gj4.m jsApiHandler = c3Var.g0();
                kotlin.jvm.internal.o.g(jsApiHandler, "jsApiHandler");
                kotlin.jvm.internal.o.g(text, "text");
                if (ob.f176296e == null) {
                    m2.j("MicroMsg.JsApiShowKeyBoard", "callbackID == null, return", null);
                } else {
                    HashMap map = new HashMap();
                    map.put(MimeTypes.BASE_TYPE_TEXT, text);
                    jsApiHandler.c(ob.f176296e, "showKeyboard:ok", map);
                    ob.f176296e = null;
                }
            }
            if (webViewUI.G != null) {
                m2.j("MicroMsg.WebViewUI", "keyboard hide onWebPlusKeyBoardTextSent", null);
                webViewUI.G.b();
            }
        }
        webViewRedesignInputFooter.f177142o.clearComposingText();
        webViewRedesignInputFooter.f177142o.setText("");
    }

    @Override // a45.e
    public void z0(String str) {
    }
}
