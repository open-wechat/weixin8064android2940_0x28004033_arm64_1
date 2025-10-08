package com.tencent.mm.plugin.emoji.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.storage.r4;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class h2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiMineUI f92605d;

    public h2(EmojiMineUI emojiMineUI) {
        this.f92605d = emojiMineUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        int size = r4.f().b().G1().size();
        EmojiMineUI emojiMineUI = this.f92605d;
        if (size <= 1) {
            tw4.e1.i(emojiMineUI.getContext(), R.string.buu, R.string.yv);
            return true;
        }
        if (!w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            int i16 = EmojiMineUI.f92399v;
            tw4.e1.x(emojiMineUI, emojiMineUI.getString(R.string.bya), "", emojiMineUI.getString(R.string.by_), new i2(emojiMineUI));
            return true;
        }
        Intent intent = new Intent();
        intent.setClass(emojiMineUI, EmojiSortUI.class);
        EmojiMineUI emojiMineUI2 = this.f92605d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(emojiMineUI2, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiMineUI$3", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        emojiMineUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(emojiMineUI2, "com/tencent/mm/plugin/emoji/ui/EmojiMineUI$3", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }
}
