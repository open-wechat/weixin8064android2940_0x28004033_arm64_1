package iu1;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.ui.picker.EmojiMediaPickerUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMTextView;

/* loaded from: classes9.dex */
public final class c implements ea.c {

    /* renamed from: d */
    public final /* synthetic */ ViewPager f272459d;

    /* renamed from: e */
    public final /* synthetic */ MMTextView f272460e;

    /* renamed from: f */
    public final /* synthetic */ EmojiMediaPickerUI f272461f;

    public c(ViewPager viewPager, MMTextView mMTextView, EmojiMediaPickerUI emojiMediaPickerUI) {
        this.f272459d = viewPager;
        this.f272460e = mMTextView;
        this.f272461f = emojiMediaPickerUI;
    }

    @Override // ea.c
    public void W1(ea.i tab) {
        kotlin.jvm.internal.o.g(tab, "tab");
    }

    @Override // ea.c
    public void j1(ea.i tab) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(tab, "tab");
        this.f272459d.setCurrentItem(tab.f219939e, true);
        m2.j("MicroMsg.EmojiAlbumPickerUI", "onTabSelected, position: " + tab.f219939e, null);
        if (tab.f219939e == 1) {
            this.f272460e.setTextColor(this.f272461f.getResources().getColorStateList(R.color.ac2));
        }
    }

    @Override // ea.c
    public void m2(ea.i tab) {
        kotlin.jvm.internal.o.g(tab, "tab");
    }
}
