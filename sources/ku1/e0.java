package ku1;

import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3HomeUI;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3TabView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.List;
import rg0.j1;

/* loaded from: classes9.dex */
public final class e0 implements ViewPager.OnPageChangeListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreV3HomeUI f294067d;

    public e0(EmojiStoreV3HomeUI emojiStoreV3HomeUI) {
        this.f294067d = emojiStoreV3HomeUI;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        v vVar;
        EmojiStoreV3TabView emojiStoreV3TabView;
        ImageView imageView;
        ea.i iVarK;
        EmojiStoreV3HomeUI emojiStoreV3HomeUI = this.f294067d;
        emojiStoreV3HomeUI.f92928i = i16;
        TabLayout tabLayout = emojiStoreV3HomeUI.f92931o;
        if (tabLayout != null && (iVarK = tabLayout.k(i16)) != null) {
            iVarK.b();
        }
        if (emojiStoreV3HomeUI.f92928i != 1 || emojiStoreV3HomeUI.f92929m) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12090, new Object[0]);
        j1.u().d().x(y2.USERINFO_EMOJI_STORE_NEW_ORIGINAL_BOOLEAN, Boolean.FALSE);
        if (emojiStoreV3HomeUI.f92935s && emojiStoreV3HomeUI.f92931o != null) {
            List list = emojiStoreV3HomeUI.f92933q;
            if ((list != null ? ((ArrayList) list).size() : 0) > 1) {
                m2.j("MicroMsg.EmojiStoreV3HomeUI", "cleanPersonPoint", null);
                List list2 = emojiStoreV3HomeUI.f92933q;
                if (list2 != null && (vVar = (v) ((ArrayList) list2).get(1)) != null && (emojiStoreV3TabView = vVar.f294140d) != null && (imageView = emojiStoreV3TabView.f92960f) != null) {
                    imageView.setVisibility(4);
                }
            }
        }
        emojiStoreV3HomeUI.f92929m = true;
    }
}
