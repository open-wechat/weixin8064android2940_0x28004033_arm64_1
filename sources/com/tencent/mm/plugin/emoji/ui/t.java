package com.tencent.mm.plugin.emoji.ui;

import java.util.ArrayList;

/* loaded from: classes10.dex */
public class t extends qu1.s {

    /* renamed from: b */
    public final /* synthetic */ EmojiCustomUI f92695b;

    public t(EmojiCustomUI emojiCustomUI) {
        this.f92695b = emojiCustomUI;
    }

    @Override // qu1.s
    public void a(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "onMove(%d, %d)", Integer.valueOf(i16), Integer.valueOf(i17));
        EmojiCustomUI emojiCustomUI = this.f92695b;
        ArrayList arrayList = new ArrayList(emojiCustomUI.f92321g.f255292e);
        if (i17 >= 0) {
            emojiCustomUI.f92320f.performHapticFeedback(1);
        }
        if (i16 < 0 && i17 >= 0) {
            arrayList.add(i17, emojiCustomUI.T);
            emojiCustomUI.f92321g.A(arrayList);
            emojiCustomUI.f92321g.notifyItemInserted(i17);
        } else if (i17 < 0) {
            int iIndexOf = arrayList.indexOf(emojiCustomUI.T);
            if (arrayList.remove(emojiCustomUI.T)) {
                emojiCustomUI.f92321g.A(arrayList);
                emojiCustomUI.f92321g.notifyItemRemoved(iIndexOf);
            }
        } else {
            arrayList.add(i17, (dq.u0) arrayList.remove(i16));
            emojiCustomUI.f92321g.A(arrayList);
            emojiCustomUI.f92321g.notifyItemMoved(i16, i17);
        }
        qu1.e eVar = emojiCustomUI.f92335x;
        boolean z16 = i17 == arrayList.size() - 1;
        eVar.f340197m = z16;
        eVar.f340191d.C0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFreeSortingItemDec", "set showLastDots: " + z16, null);
    }
}
