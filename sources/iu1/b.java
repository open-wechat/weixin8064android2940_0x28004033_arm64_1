package iu1;

import android.view.View;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.plugin.emoji.ui.picker.EmojiMediaPickerUI;
import com.tencent.mm.plugin.emoji.ui.picker.GalleryTabTittleView;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import qt2.c2;

/* loaded from: classes10.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TabLayout f272456d;

    /* renamed from: e */
    public final /* synthetic */ EmojiMediaPickerUI f272457e;

    public b(TabLayout tabLayout, EmojiMediaPickerUI emojiMediaPickerUI) {
        this.f272456d = tabLayout;
        this.f272457e = emojiMediaPickerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/picker/EmojiMediaPickerUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("clicked the title of gallery tab, selectedTabPosition: ");
        TabLayout tabLayout = this.f272456d;
        sb6.append(tabLayout.getSelectedTabPosition());
        m2.j("MicroMsg.EmojiAlbumPickerUI", sb6.toString(), null);
        boolean z16 = false;
        if (tabLayout.getSelectedTabPosition() == 0) {
            EmojiMediaPickerUI emojiMediaPickerUI = this.f272457e;
            c2 c2Var = emojiMediaPickerUI.f92675f;
            if (c2Var != null && ((AlbumPreviewUI) c2Var).f130137r.f130167m) {
                z16 = true;
            }
            if (z16) {
                GalleryTabTittleView galleryTabTittleView = emojiMediaPickerUI.f92674e;
                if (galleryTabTittleView == null) {
                    kotlin.jvm.internal.o.o("galleryTitleView");
                    throw null;
                }
                galleryTabTittleView.a();
            } else {
                GalleryTabTittleView galleryTabTittleView2 = emojiMediaPickerUI.f92674e;
                if (galleryTabTittleView2 == null) {
                    kotlin.jvm.internal.o.o("galleryTitleView");
                    throw null;
                }
                galleryTabTittleView2.f92677e.animate().rotation(180.0f).setDuration(300L).start();
            }
            c2 c2Var2 = emojiMediaPickerUI.f92675f;
            if (c2Var2 != null) {
                ((AlbumPreviewUI) c2Var2).f130137r.d();
            }
        } else {
            ea.i iVarK = tabLayout.k(0);
            if (iVarK != null) {
                iVarK.b();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/picker/EmojiMediaPickerUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
