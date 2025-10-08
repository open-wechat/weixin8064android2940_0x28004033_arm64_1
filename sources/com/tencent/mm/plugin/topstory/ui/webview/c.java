package com.tencent.mm.plugin.topstory.ui.webview;

import android.webkit.ConsoleMessage;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.xweb.WebView;
import com.tencent.xweb.s0;
import mh4.e3;

/* loaded from: classes6.dex */
public class c extends s0 {
    @Override // com.tencent.xweb.s0
    public boolean b(ConsoleMessage consoleMessage) {
        m2.j("MicroMsg.TopStory.TopStoryWebChromeClient", "onConsoleMessage %d %s %s %s", Integer.valueOf(consoleMessage.lineNumber()), consoleMessage.messageLevel().name(), consoleMessage.message(), consoleMessage.sourceId());
        if (consoleMessage.messageLevel() != ConsoleMessage.MessageLevel.ERROR || x8.K0(consoleMessage.message())) {
            return false;
        }
        ql3.f.INSTANCE.c(19153, Integer.valueOf(o1.a(1)), consoleMessage.messageLevel(), 1);
        if (consoleMessage.message().contains("SyntaxError")) {
            e3.e(22);
            return false;
        }
        if (!consoleMessage.message().contains("Maximum call stack size exceeded")) {
            return false;
        }
        e3.e(33);
        return false;
    }

    @Override // com.tencent.xweb.s0
    public boolean i(WebView webView, String str, String str2, com.tencent.xweb.z zVar) {
        m2.j("MicroMsg.TopStory.TopStoryWebChromeClient", "onJsAlert %s %s", str, str2);
        return false;
    }

    @Override // com.tencent.xweb.s0
    public boolean j(WebView webView, String str, String str2, com.tencent.xweb.z zVar) {
        m2.j("MicroMsg.TopStory.TopStoryWebChromeClient", "onJsConfirm %s %s", str, str2);
        return false;
    }

    @Override // com.tencent.xweb.s0
    public boolean k(WebView webView, String str, String str2, String str3, com.tencent.xweb.y yVar) {
        m2.j("MicroMsg.TopStory.TopStoryWebChromeClient", "onJsPrompt %s %s", str, str2);
        return false;
    }

    @Override // com.tencent.xweb.s0
    public void n(WebView webView, int i16) {
    }
}
