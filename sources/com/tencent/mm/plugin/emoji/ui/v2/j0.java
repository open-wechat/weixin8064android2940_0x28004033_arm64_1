package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.plugin.emoji.ui.EmojiMineUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class j0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f92855d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV2UI f92856e;

    public j0(EmojiStoreV2UI emojiStoreV2UI, boolean z16) {
        this.f92856e = emojiStoreV2UI;
        this.f92855d = z16;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean z16 = this.f92855d;
        EmojiStoreV2UI emojiStoreV2UI = this.f92856e;
        if (z16) {
            hu1.t tVar = new hu1.t();
            p6 p6Var = (p6) bv4.n0.c(p6.class);
            if (p6Var != null) {
                ((t3) p6Var).aa(emojiStoreV2UI, tVar);
                return false;
            }
            m2.e("MicroMsg.emoji.EmojiStoreV2UI", "emoticon liteapp service not found", null);
        }
        Intent intent = new Intent();
        intent.putExtra(String.valueOf(10931), 1);
        intent.setClass(emojiStoreV2UI, EmojiMineUI.class);
        intent.putExtra("from_store", true);
        EmojiStoreV2UI emojiStoreV2UI2 = this.f92856e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(emojiStoreV2UI2, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2UI$2", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        emojiStoreV2UI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(emojiStoreV2UI2, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2UI$2", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        com.tencent.mm.plugin.newtips.model.p pVarGa = jc3.i.ga();
        pVarGa.a(44);
        pVarGa.q("stickernavright");
        return false;
    }
}
