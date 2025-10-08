package com.tencent.mm.plugin.emoji.ui.v2;

import android.os.Message;
import com.tencent.mm.plugin.emoji.ui.v3.banner.EmojiStoreV3BannerView;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public class b extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV2BaseFragment f92839a;

    public b(EmojiStoreV2BaseFragment emojiStoreV2BaseFragment) {
        this.f92839a = emojiStoreV2BaseFragment;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        String string;
        String string2;
        EmojiStoreV2BaseFragment emojiStoreV2BaseFragment = this.f92839a;
        emojiStoreV2BaseFragment.getClass();
        switch (message.what) {
            case 131074:
                pt1.b bVar = emojiStoreV2BaseFragment.f92735u;
                if (bVar != null) {
                    bVar.notifyDataSetChanged();
                    break;
                }
                break;
            case 131075:
                if (emojiStoreV2BaseFragment.f92735u != null && message.getData() != null && (string = message.getData().getString("product_id")) != null) {
                    emojiStoreV2BaseFragment.f92735u.r(string, message.getData().getInt("progress"));
                    break;
                }
                break;
            case 131076:
                if (emojiStoreV2BaseFragment.f92735u != null && message.getData() != null && (string2 = message.getData().getString("product_id")) != null) {
                    emojiStoreV2BaseFragment.f92735u.s(string2, message.getData().getInt("status"));
                    break;
                }
                break;
            case 131077:
                EmojiStoreV3BannerView emojiStoreV3BannerView = emojiStoreV2BaseFragment.f92725h;
                if (emojiStoreV3BannerView != null) {
                    emojiStoreV3BannerView.c();
                    break;
                }
                break;
        }
    }
}
