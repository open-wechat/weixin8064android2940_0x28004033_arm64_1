package com.tencent.mm.plugin.emoji.ui;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes10.dex */
public class g3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreVpHeader f92601d;

    public g3(EmojiStoreVpHeader emojiStoreVpHeader) {
        this.f92601d = emojiStoreVpHeader;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        int i16 = EmojiStoreVpHeader.f92445q;
        EmojiStoreVpHeader emojiStoreVpHeader = this.f92601d;
        ViewPager viewPager = emojiStoreVpHeader.f92447e;
        if (viewPager == null) {
            return;
        }
        viewPager.setCurrentItem(emojiStoreVpHeader.f92449g.size() * 30, false);
    }
}
