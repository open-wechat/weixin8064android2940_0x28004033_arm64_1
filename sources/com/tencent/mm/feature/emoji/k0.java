package com.tencent.mm.feature.emoji;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;

@cv4.b
/* loaded from: classes.dex */
public class k0 extends bv4.w implements com.tencent.mm.feature.emoji.api.v5 {
    public IEmojiInfo aa(IEmojiInfo iEmojiInfo) {
        return com.tencent.mm.storage.r4.f().c().S0((EmojiInfo) iEmojiInfo, true);
    }

    public IEmojiInfo da() {
        return new EmojiInfo();
    }

    public IEmojiInfo fa(String str) {
        return com.tencent.mm.storage.r4.f().c().X1(str);
    }
}
