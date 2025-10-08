package o54;

import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.v5;
import com.tencent.mm.feature.emoji.k0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import e64.z;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public abstract class a {
    public static final IEmojiInfo a(z zVar) {
        o.g(zVar, "<this>");
        ((k0) ((v5) n0.c(v5.class))).getClass();
        EmojiInfo emojiInfo = new EmojiInfo();
        emojiInfo.field_md5 = b(zVar.f219395d, emojiInfo.getMd5());
        emojiInfo.field_cdnUrl = b(zVar.f219396e, emojiInfo.field_cdnUrl);
        emojiInfo.field_thumbUrl = b(zVar.f219397f, emojiInfo.field_thumbUrl);
        emojiInfo.field_designerID = b(zVar.f219398g, emojiInfo.field_designerID);
        emojiInfo.field_encrypturl = b(zVar.f219399h, emojiInfo.field_encrypturl);
        emojiInfo.field_aeskey = b(zVar.f219400i, emojiInfo.field_aeskey);
        emojiInfo.field_groupId = b(zVar.f219401m, emojiInfo.field_groupId);
        emojiInfo.field_externUrl = b(zVar.f219402n, emojiInfo.field_externUrl);
        emojiInfo.field_externMd5 = b(zVar.f219403o, emojiInfo.field_externMd5);
        emojiInfo.field_activityid = b(zVar.f219404p, emojiInfo.field_activityid);
        emojiInfo.field_attachedText = b(zVar.f219405q, emojiInfo.field_attachedText);
        emojiInfo.field_attachTextColor = b(zVar.f219406r, emojiInfo.field_attachTextColor);
        emojiInfo.field_lensId = b(zVar.f219407s, emojiInfo.field_lensId);
        return emojiInfo;
    }

    public static final String b(String str, String str2) {
        return x8.K0(str) ? str2 == null ? "" : str2 : str;
    }
}
