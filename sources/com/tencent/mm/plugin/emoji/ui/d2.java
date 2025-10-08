package com.tencent.mm.plugin.emoji.ui;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class d2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiMineListFragment f92526d;

    public d2(EmojiMineListFragment emojiMineListFragment) {
        this.f92526d = emojiMineListFragment;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = EmojiSortUI.f92441g;
        EmojiMineListFragment emojiMineListFragment = this.f92526d;
        Context contextRequireContext = emojiMineListFragment.requireContext();
        kotlin.jvm.internal.o.f(contextRequireContext, "requireContext(...)");
        String str = emojiMineListFragment.f92395e;
        if (str == null) {
            return true;
        }
        Intent intent = new Intent(contextRequireContext, (Class<?>) EmojiSortUI.class);
        intent.putExtra("type", "type_sort_ip_set");
        intent.putExtra("ip_set_key", str);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextRequireContext, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiSortUI$Companion", "showIpSort", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextRequireContext.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextRequireContext, "com/tencent/mm/plugin/emoji/ui/EmojiSortUI$Companion", "showIpSort", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }
}
