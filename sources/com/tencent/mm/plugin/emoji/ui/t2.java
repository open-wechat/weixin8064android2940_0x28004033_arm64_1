package com.tencent.mm.plugin.emoji.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class t2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiSortFragment f92702d;

    public t2(EmojiSortFragment emojiSortFragment) {
        this.f92702d = emojiSortFragment;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean zS = w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a);
        EmojiSortFragment emojiSortFragment = this.f92702d;
        if (!zS) {
            int i16 = EmojiSortFragment.f92430q;
            tw4.e1.x(emojiSortFragment.getContext(), emojiSortFragment.getString(R.string.bya), "", emojiSortFragment.getString(R.string.by_), new z2(emojiSortFragment));
            return true;
        }
        emojiSortFragment.f92437m = tw4.e1.P(emojiSortFragment.getContext(), emojiSortFragment.getString(R.string.f46545yv), emojiSortFragment.getString(R.string.f46576zq), true, true, new u2(emojiSortFragment));
        ArrayList arrayList = new ArrayList();
        Iterator it = emojiSortFragment.f92433f.d().iterator();
        while (it.hasNext()) {
            arrayList.add(((EmojiGroupInfo) it.next()).field_productID);
        }
        emojiSortFragment.f92434g = new du1.z(arrayList, 2);
        rg0.j1.n().f345592b.g(emojiSortFragment.f92434g);
        return true;
    }
}
