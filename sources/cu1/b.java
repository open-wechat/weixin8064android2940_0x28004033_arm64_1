package cu1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes7.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EmojiInfo f206109d;

    /* renamed from: e */
    public final /* synthetic */ c f206110e;

    public b(c cVar, EmojiInfo emojiInfo) {
        this.f206110e = cVar;
        this.f206109d = emojiInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        EmojiInfo emojiInfo = this.f206109d;
        if (emojiInfo == null || emojiInfo.H0()) {
            return;
        }
        m2.j("MicroMsg.emoji.EmojiFileCheckerMgr", "chatting emoji broken. try to recover:%s", emojiInfo.getMd5());
        this.f206110e.a(emojiInfo, true);
    }
}
