package com.tencent.mm.plugin.emoji.ui.fts;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.q5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes10.dex */
public class k implements q5 {

    /* renamed from: a */
    public final /* synthetic */ FTSEmojiDetailPageUI f92591a;

    public k(FTSEmojiDetailPageUI fTSEmojiDetailPageUI) {
        this.f92591a = fTSEmojiDetailPageUI;
    }

    @Override // com.tencent.mm.feature.emoji.api.q5
    public void a(boolean z16, IEmojiInfo iEmojiInfo) {
        FTSEmojiDetailPageUI fTSEmojiDetailPageUI;
        EmojiInfo emojiInfo;
        if (iEmojiInfo == null || !z16 || (emojiInfo = (fTSEmojiDetailPageUI = this.f92591a).f92571r) == null || !emojiInfo.getMd5().equals(iEmojiInfo.getMd5())) {
            m2.j("MicroMsg.FTS.FTSEmojiDetailPageUI", "somethings error.", null);
        } else {
            m2.j("MicroMsg.FTS.FTSEmojiDetailPageUI", "emojiServiceCallback onDownload %s", fTSEmojiDetailPageUI.f92571r.getMd5());
            x3.h(new j(this));
        }
    }
}
