package fk4;

import com.tencent.mm.plugin.webview.ui.tools.emojistore.BaseEmojiStoreSearchWebViewUI;

/* loaded from: classes6.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BaseEmojiStoreSearchWebViewUI f230721d;

    public c(BaseEmojiStoreSearchWebViewUI baseEmojiStoreSearchWebViewUI) {
        this.f230721d = baseEmojiStoreSearchWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseEmojiStoreSearchWebViewUI baseEmojiStoreSearchWebViewUI = this.f230721d;
        baseEmojiStoreSearchWebViewUI.f174084q3.a();
        baseEmojiStoreSearchWebViewUI.hideVKB();
    }
}
