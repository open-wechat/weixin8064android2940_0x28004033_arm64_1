package com.tencent.mm.plugin.emoji.ui.v2;

import android.os.MessageQueue;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class l0 implements MessageQueue.IdleHandler {
    public l0(EmojiStoreV2UI emojiStoreV2UI) {
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        m2.j("MicroMsg.emoji.EmojiStoreV2UI", "now try to activity the tools process", null);
        ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).da();
        return false;
    }
}
