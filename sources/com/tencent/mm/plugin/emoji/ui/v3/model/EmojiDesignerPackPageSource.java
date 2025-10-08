package com.tencent.mm.plugin.emoji.ui.v3.model;

import androidx.lifecycle.f;
import c65.c;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BK\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012 \u0010\u000e\u001a\u001c\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\t\u00a2\u0006\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/v3/model/EmojiDesignerPackPageSource;", "Landroidx/lifecycle/f;", "Lc65/c;", "Lc65/a;", "lifecycle", "", "designerUIN", "Lcom/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreDesignerPackList;", "lastData", "Lkotlin/Function2;", "", "Lwq4/gg0;", "", "Loh5/f0;", "dataCallback", "<init>", "(Lc65/c;ILcom/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreDesignerPackList;Ldi5/p;)V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class EmojiDesignerPackPageSource implements f {
    public EmojiDesignerPackPageSource(c lifecycle, int i16, EmojiStoreDesignerPackList emojiStoreDesignerPackList, p dataCallback) {
        o.g(lifecycle, "lifecycle");
        o.g(dataCallback, "dataCallback");
        StringBuilder sb6 = new StringBuilder("create: ");
        sb6.append(emojiStoreDesignerPackList);
        sb6.append(", ");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.EmojiDesignerPackPageSource", sb6.toString(), null);
    }

    public /* synthetic */ EmojiDesignerPackPageSource(c cVar, int i16, EmojiStoreDesignerPackList emojiStoreDesignerPackList, p pVar, int i17, i iVar) {
        this(cVar, i16, (i17 & 4) != 0 ? null : emojiStoreDesignerPackList, pVar);
    }
}
