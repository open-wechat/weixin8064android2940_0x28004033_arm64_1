package fk4;

import com.tencent.mm.plugin.webview.core.n1;
import com.tencent.mm.plugin.webview.ui.tools.emojistore.BaseEmojiStoreSearchWebViewUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public class e extends n1 {

    /* renamed from: a */
    public final /* synthetic */ BaseEmojiStoreSearchWebViewUI f230723a;

    public e(BaseEmojiStoreSearchWebViewUI baseEmojiStoreSearchWebViewUI, a aVar) {
        this.f230723a = baseEmojiStoreSearchWebViewUI;
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void c(WebView webView, String str) {
        m2.j("MicroMsg.emoji.BaseEmojiStoreSearchWebViewUI", "onPageFinished url:%s", str);
        BaseEmojiStoreSearchWebViewUI baseEmojiStoreSearchWebViewUI = this.f230723a;
        baseEmojiStoreSearchWebViewUI.showOptionMenu(false);
        baseEmojiStoreSearchWebViewUI.f174084q3.r(baseEmojiStoreSearchWebViewUI.f174085r3);
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void h(WebView webView, String str) {
        this.f230723a.showOptionMenu(false);
    }
}
