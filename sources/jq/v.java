package jq;

import android.content.Intent;
import com.tencent.mm.emoji.sync.EmojiSyncLoaderIPC$EmojiSyncData;
import com.tencent.mm.emoji.sync.EmojiUpdateReceiver;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public final class v implements e0 {
    @Override // jq.e0
    public void a(int i16) {
        EmojiSyncLoaderIPC$EmojiSyncData emojiSyncLoaderIPC$EmojiSyncDataC = k0.f281943q.c(1);
        Intent intent = new Intent();
        int i17 = EmojiUpdateReceiver.f61825a;
        intent.setAction("com.tencent.mm.Emoji_Update");
        intent.putExtra("type", "TYPE_UPDATE_EMOJI_SYNC");
        intent.putExtra("data", emojiSyncLoaderIPC$EmojiSyncDataC);
        a3.f181960a.sendBroadcast(intent);
    }
}
