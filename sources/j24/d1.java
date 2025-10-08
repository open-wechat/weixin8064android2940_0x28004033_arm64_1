package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.GalleryHorizontalControlView;
import com.tencent.mm.plugin.story.ui.view.gallery.GalleryVerticalControlView;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes4.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276279d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(StoryGalleryView storyGalleryView) {
        super(3);
        this.f276279d = storyGalleryView;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        boolean z16 = iIntValue == 3;
        StoryGalleryView storyGalleryView = this.f276279d;
        storyGalleryView.B = z16;
        storyGalleryView.f162213y.setScrollEnable(!z16);
        storyGalleryView.H = iIntValue == 1;
        o35.a0 a0Var = storyGalleryView.f162192J;
        x3.l(a0Var.f316374j);
        a0Var.f316373i = true ^ storyGalleryView.B;
        c24.l lVar = storyGalleryView.A;
        if (lVar != null) {
            lVar.h(iIntValue, iIntValue2, zBooleanValue);
        }
        GalleryVerticalControlView galleryVerticalControlView = storyGalleryView.L;
        if (iIntValue == 3) {
            galleryVerticalControlView.setVisibility(4);
            GalleryHorizontalControlView galleryHorizontalControlView = storyGalleryView.f162204q;
            if (galleryHorizontalControlView != null) {
                galleryHorizontalControlView.setVisibility(4);
            }
        } else {
            galleryVerticalControlView.setVisibility(0);
            GalleryHorizontalControlView galleryHorizontalControlView2 = storyGalleryView.f162204q;
            if (galleryHorizontalControlView2 != null) {
                galleryHorizontalControlView2.setVisibility(0);
            }
        }
        return oh5.f0.f319900a;
    }
}
