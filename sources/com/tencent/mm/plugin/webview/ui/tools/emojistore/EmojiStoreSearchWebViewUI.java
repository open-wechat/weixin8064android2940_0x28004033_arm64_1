package com.tencent.mm.plugin.webview.ui.tools.emojistore;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class EmojiStoreSearchWebViewUI extends BaseEmojiStoreSearchWebViewUI {
    @Override // com.tencent.mm.plugin.webview.ui.tools.emojistore.BaseEmojiStoreSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void D7(int i16, Bundle bundle) {
        m2.j("MicroMsg.emoji.EmojiStoreSearchWebViewUI", "handleEmojiStoreAction action:%d", Integer.valueOf(i16));
        super.D7(i16, bundle);
    }
}
