package dq;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;

/* loaded from: classes10.dex */
public abstract class v0 {
    public static final r a() {
        EmojiGroupInfo emojiGroupInfo = new EmojiGroupInfo();
        emojiGroupInfo.field_productID = "capture";
        emojiGroupInfo.field_packName = a3.f181960a.getString(R.string.bwy);
        return new t(1, emojiGroupInfo);
    }

    public static final r b() {
        EmojiGroupInfo emojiGroupInfo = new EmojiGroupInfo();
        emojiGroupInfo.field_productID = "custom";
        emojiGroupInfo.field_packName = a3.f181960a.getString(R.string.bwz);
        return new t(1, emojiGroupInfo);
    }
}
