package aq;

import com.tencent.mm.storage.emotion.EmojiInfo;
import nt1.f;

/* loaded from: classes10.dex */
public final class b {
    public final void a(c cVar, boolean z16) {
        if (z16) {
            int i16 = cVar.f8680g;
            if (i16 == 1) {
                f.a(7L, 1L);
                return;
            } else if (i16 == 2) {
                f.a(11L, 1L);
                return;
            } else {
                if (i16 != 3) {
                    return;
                }
                f.a(24L, 1L);
                return;
            }
        }
        EmojiInfo emojiInfo = cVar.f8674a;
        int i17 = cVar.f8680g;
        if (i17 == 1) {
            f.a(8L, 1L);
            f.b(emojiInfo.getMd5(), 3, 0, 1, emojiInfo.field_groupId, 1, emojiInfo.field_designerID);
        } else if (i17 == 2) {
            f.a(12L, 1L);
            f.b(emojiInfo.getMd5(), 4, 0, 1, emojiInfo.field_groupId, 1, emojiInfo.field_designerID);
        } else {
            if (i17 != 3) {
                return;
            }
            f.a(25L, 1L);
        }
    }
}
