package qp;

import android.content.Context;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;

/* loaded from: classes4.dex */
public final class g0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338612a;

    public g0(EmojiDebugUI emojiDebugUI) {
        this.f338612a = emojiDebugUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        EmojiInfo emojiInfoX1 = r4.f().c().X1("9bd1281af3a31710a45b84d736363691");
        EmojiInfo emojiInfoX12 = r4.f().c().X1("08f223fa83f1ca34e143d1e580252c7c");
        emojiInfoX1.field_catalog = 18;
        emojiInfoX12.field_catalog = 18;
        emojiInfoX1.field_reserved3 = 0;
        emojiInfoX12.field_reserved3 = 0;
        r4.f().c().F3(emojiInfoX1);
        r4.f().c().F3(emojiInfoX12);
        co.a.makeText((Context) this.f338612a, (CharSequence) "done", 0).show();
        return oh5.f0.f319900a;
    }
}
