package cu1;

import bv4.n0;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class c {

    /* renamed from: b */
    public static c f206111b;

    /* renamed from: a */
    public ArrayList f206112a = new ArrayList();

    public void a(EmojiInfo emojiInfo, boolean z16) {
        if (emojiInfo != null) {
            emojiInfo.field_reserved4 = 0;
            ((b0) n0.c(b0.class)).getClass();
            r4.f().c().P3(emojiInfo);
            ((b0) n0.c(b0.class)).Ca(emojiInfo);
            if (z16) {
                g0.INSTANCE.idkeyStat(231L, 0L, 1L, false);
            } else {
                g0.INSTANCE.idkeyStat(231L, 1L, 1L, false);
            }
        }
    }
}
