package wt1;

import android.database.Cursor;
import com.tencent.mm.autogen.events.UploadEmojiMsgEvent;
import com.tencent.mm.feature.emoji.api.s5;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.c4;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.r4;
import r53.i3;

/* loaded from: classes7.dex */
public class e3 extends com.tencent.mm.sdk.event.n {
    public e3() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        Cursor cursorD2;
        i8 i8Var = ((UploadEmojiMsgEvent) iEvent).f52271g.f213113a;
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        EmojiInfo emojiInfoX1 = r4.f().c().X1(i8Var.I0());
        if (emojiInfoX1 != null) {
            if (emojiInfoX1.field_type == 1) {
                if (EmojiInfo.F0(emojiInfoX1.field_catalog)) {
                    ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
                    cursorD2 = r4.f().c().D2(emojiInfoX1.field_catalog);
                } else if (emojiInfoX1.field_catalog == 17 && emojiInfoX1.j().length() > 0 && EmojiInfo.F0(x8.O(emojiInfoX1.j(), 0))) {
                    ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
                    cursorD2 = r4.f().c().D2(x8.O(emojiInfoX1.j(), 0));
                } else {
                    cursorD2 = null;
                }
                if (cursorD2 != null) {
                    int iQ = x8.Q(cursorD2.getCount() - 1, 0);
                    EmojiInfo emojiInfo = new EmojiInfo();
                    cursorD2.moveToPosition(iQ);
                    emojiInfo.convertFrom(cursorD2);
                    cursorD2.close();
                    emojiInfoX1 = emojiInfo;
                }
                ((com.tencent.mm.feature.emoji.b0) ((s5) bv4.n0.c(s5.class))).Ka(i8Var, emojiInfoX1.getMd5());
                i8Var.t1(0);
                c4 c4Var = new c4(i8Var.j());
                c4Var.f183299c = false;
                i8Var.C1(1);
                i8Var.g1(c4Var.d());
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(i8Var.getMsgId(), i8Var, true);
            }
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).ma().Z(i8Var.V0(), emojiInfoX1, i8Var, null);
        }
        return false;
    }
}
