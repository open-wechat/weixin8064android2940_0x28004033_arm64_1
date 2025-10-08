package com.tencent.mm.plugin.emoji.ui.v2;

import android.os.Message;
import android.widget.Button;
import android.widget.ProgressBar;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class e0 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ EmojiStoreV2SingleRecommendView f92846a;

    public e0(EmojiStoreV2SingleRecommendView emojiStoreV2SingleRecommendView) {
        this.f92846a = emojiStoreV2SingleRecommendView;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        EmojiStoreV2SingleRecommendView emojiStoreV2SingleRecommendView = this.f92846a;
        switch (i16) {
            case 131075:
                int i17 = message.getData().getInt("progress");
                if (!x8.K0(message.getData().getString("product_id"))) {
                    Button button = emojiStoreV2SingleRecommendView.f92797i;
                    if (button != null) {
                        button.setVisibility(8);
                    }
                    ProgressBar progressBar = emojiStoreV2SingleRecommendView.f92798m;
                    if (progressBar != null) {
                        progressBar.setVisibility(0);
                        emojiStoreV2SingleRecommendView.f92798m.setProgress(i17);
                        break;
                    }
                } else {
                    m2.s("MicroMsg.emoji.EmojiStoreV2SingleRecommendView", "product id is null", null);
                    break;
                }
                break;
            case 131076:
                message.getData().getInt("status");
                if (!x8.K0(message.getData().getString("product_id"))) {
                    Button button2 = emojiStoreV2SingleRecommendView.f92797i;
                    if (button2 != null) {
                        button2.setVisibility(0);
                        emojiStoreV2SingleRecommendView.getClass();
                    }
                    ProgressBar progressBar2 = emojiStoreV2SingleRecommendView.f92798m;
                    if (progressBar2 != null) {
                        progressBar2.setVisibility(8);
                        emojiStoreV2SingleRecommendView.f92798m.setProgress(0);
                        break;
                    }
                } else {
                    m2.s("MicroMsg.emoji.EmojiStoreV2SingleRecommendView", "product id is null", null);
                    break;
                }
                break;
        }
    }
}
