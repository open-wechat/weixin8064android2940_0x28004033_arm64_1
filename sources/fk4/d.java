package fk4;

import com.tencent.mm.plugin.webview.ui.tools.emojistore.BaseEmojiStoreSearchWebViewUI;
import gj4.m;

/* loaded from: classes6.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BaseEmojiStoreSearchWebViewUI f230722d;

    public d(BaseEmojiStoreSearchWebViewUI baseEmojiStoreSearchWebViewUI) {
        this.f230722d = baseEmojiStoreSearchWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f230722d.f173806x0;
        if (mVar != null) {
            mVar.D(true);
        }
    }
}
