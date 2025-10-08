package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes10.dex */
public final class i0 implements yp.p {

    /* renamed from: a */
    public final /* synthetic */ EmojiInfo f92169a;

    public i0(EmojiInfo emojiInfo) {
        this.f92169a = emojiInfo;
    }

    @Override // yp.p
    public void a(boolean z16) {
        m2.j("MicroMsg.FTS.FTSEmojiLogic", "onResult: " + z16, null);
        c.f92150a.a(z16, this.f92169a);
    }
}
