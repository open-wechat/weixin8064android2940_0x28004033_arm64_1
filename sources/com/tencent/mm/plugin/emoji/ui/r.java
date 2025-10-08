package com.tencent.mm.plugin.emoji.ui;

import android.os.Message;

/* loaded from: classes10.dex */
public class r extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ EmojiBaseActivity f92685a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(EmojiBaseActivity emojiBaseActivity, ee5.b bVar) {
        super(bVar);
        this.f92685a = emojiBaseActivity;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        this.f92685a.K6(message);
    }
}
