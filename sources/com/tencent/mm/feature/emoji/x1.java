package com.tencent.mm.feature.emoji;

import com.tencent.mm.storage.emotion.EmojiInfo;

@cv4.b
/* loaded from: classes10.dex */
public final class x1 extends bv4.w implements com.tencent.mm.feature.emoji.api.i6 {
    public void aa(long j16) throws Throwable {
        kq.x xVar = kq.x.f293541a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiUploadManager", "addUploadTask: " + j16, null);
        EmojiInfo emojiInfoM1 = com.tencent.mm.storage.r4.f().c().M1(j16);
        StringBuilder sb6 = new StringBuilder("addUploadTask: ");
        sb6.append(emojiInfoM1 != null ? emojiInfoM1.getMd5() : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiUploadManager", sb6.toString(), null);
        if (emojiInfoM1 != null) {
            xVar.a(emojiInfoM1);
        }
    }
}
