package j24;

import android.content.DialogInterface;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;

/* loaded from: classes4.dex */
public final class h1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276320d;

    public h1(StoryGalleryView storyGalleryView) {
        this.f276320d = storyGalleryView;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        StoryGalleryView storyGalleryView = this.f276320d;
        c24.l lVar = storyGalleryView.A;
        if (lVar != null) {
            int i17 = storyGalleryView.f162208u;
            int i18 = storyGalleryView.f162209v;
            d dVar = storyGalleryView.M;
            lVar.l(i17, i18, dVar != null ? dVar.D : false, null);
        }
    }
}
