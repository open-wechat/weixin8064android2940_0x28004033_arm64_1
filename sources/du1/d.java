package du1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.r4;

/* loaded from: classes10.dex */
public class d implements d4 {
    public d() {
        e.f216061g = 0;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        if (e.f216061g < 100) {
            ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).sa().a("17", 6, e.f216061g, "");
            e.f216061g += 2;
            return true;
        }
        e.f216061g = 0;
        ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        uu4.d dVarB = r4.f().b();
        EmojiGroupInfo emojiGroupInfo = new EmojiGroupInfo();
        emojiGroupInfo.field_productID = "17";
        emojiGroupInfo.field_packName = "emoji_custom_all";
        emojiGroupInfo.field_type = 1;
        emojiGroupInfo.field_sort = 1;
        emojiGroupInfo.field_idx = 0;
        emojiGroupInfo.field_packType = 4;
        emojiGroupInfo.field_packFlag = 1;
        emojiGroupInfo.field_lastUseTime = System.currentTimeMillis();
        dVarB.insert(emojiGroupInfo);
        ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).sa().a("17", 7, e.f216061g, "");
        e.g();
        return false;
    }
}
