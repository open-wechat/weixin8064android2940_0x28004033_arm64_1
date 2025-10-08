package com.tencent.mm.plugin.emoji.ui;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class g0 implements ht4.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiCustomUI f92598d;

    public g0(EmojiCustomUI emojiCustomUI) {
        this.f92598d = emojiCustomUI;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        if (x8.K0(str)) {
            return;
        }
        if (str.length() == 32 || str.equals("event_update_emoji") || str.equals("delete_emoji_info_notify")) {
            this.f92598d.f92323i.e();
        }
    }
}
