package xp;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import yp.p;

/* loaded from: classes10.dex */
public final class g implements p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiInfo f425760a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f425761b;

    public g(EmojiInfo emojiInfo, di5.l lVar) {
        this.f425760a = emojiInfo;
        this.f425761b = lVar;
    }

    @Override // yp.p
    public void a(boolean z16) {
        StringBuilder sb6 = new StringBuilder("onResult: ");
        EmojiInfo emojiInfo = this.f425760a;
        sb6.append(emojiInfo.getMd5());
        sb6.append(", ");
        sb6.append(z16);
        m2.j("MicroMsg.EmojiCoverFetcher", sb6.toString(), null);
        di5.l lVar = this.f425761b;
        if (!z16) {
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
        } else if (h.f425762a.a(emojiInfo)) {
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
        } else if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
    }
}
