package iu1;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.e2;
import com.tencent.mm.plugin.emoji.ui.picker.FinderTabFragment;
import com.tencent.mm.plugin.emoji.ui.picker.GalleryTabFragment;

/* loaded from: classes10.dex */
public final class e extends e2 {

    /* renamed from: d */
    public final /* synthetic */ GalleryTabFragment f272468d;

    /* renamed from: e */
    public final /* synthetic */ FinderTabFragment f272469e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(GalleryTabFragment galleryTabFragment, FinderTabFragment finderTabFragment, FragmentManager fragmentManager) {
        super(fragmentManager, 1);
        this.f272468d = galleryTabFragment;
        this.f272469e = finderTabFragment;
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return 2;
    }

    @Override // androidx.fragment.app.e2
    public Fragment getItem(int i16) {
        return i16 == 0 ? this.f272468d : this.f272469e;
    }
}
