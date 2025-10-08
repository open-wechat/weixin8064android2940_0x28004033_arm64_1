package kq;

import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import ph5.b0;

/* loaded from: classes10.dex */
public final class v extends k {

    /* renamed from: g, reason: collision with root package name */
    public final String f293540g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(EmojiInfo emojiInfo, i iVar) {
        super(emojiInfo, false, iVar);
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        this.f293540g = "MicroMsg.EmojiUploadCheck";
        if (xp.n.b(emojiInfo) || xp.n.a(emojiInfo)) {
            a(0, null);
            return;
        }
        EmojiInfo emojiInfoX1 = r4.f().c().X1(emojiInfo.getMd5());
        if (!xp.n.b(emojiInfoX1) && !xp.n.a(emojiInfoX1)) {
            d(new r(this));
        } else {
            ru1.m.r(emojiInfoX1, emojiInfo);
            a(0, null);
        }
    }

    public final void d(di5.l lVar) {
        new cq.a(1, 0, b0.c(this.f293521a.getMd5()), null, null, 24, null).j().K(new s(this, lVar));
    }
}
