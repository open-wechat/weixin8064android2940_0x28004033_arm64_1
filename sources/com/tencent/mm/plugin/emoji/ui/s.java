package com.tencent.mm.plugin.emoji.ui;

import android.os.Looper;
import android.os.Message;

/* loaded from: classes10.dex */
public class s extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ EmojiBaseActivity f92690a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(EmojiBaseActivity emojiBaseActivity, Looper looper) {
        super(looper);
        this.f92690a = emojiBaseActivity;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        this.f92690a.L6(message);
    }
}
