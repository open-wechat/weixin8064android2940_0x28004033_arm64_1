package j24;

import com.tencent.mm.plugin.story.ui.layout.AvatarLayoutManager;
import com.tencent.mm.plugin.story.ui.view.gallery.GalleryVerticalControlView;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276312d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(StoryGalleryView storyGalleryView) {
        super(2);
        this.f276312d = storyGalleryView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        float fFloatValue = ((Number) obj2).floatValue();
        StoryGalleryView storyGalleryView = this.f276312d;
        storyGalleryView.f162210w = iIntValue + fFloatValue;
        int i16 = iIntValue + 1;
        float f16 = 1 - fFloatValue;
        GalleryVerticalControlView galleryVerticalControlView = storyGalleryView.L;
        int iB = galleryVerticalControlView.f162170r == q14.k.MultiUserGallery ? is4.a.b(galleryVerticalControlView.getContext(), 52) : is4.a.b(galleryVerticalControlView.getContext(), 32);
        AvatarLayoutManager avatarLayoutManager = galleryVerticalControlView.f162172t;
        if (avatarLayoutManager != null) {
            int i17 = (int) (iB * f16);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(avatarLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/GalleryVerticalControlView", "setScrollOffset", "(IF)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            avatarLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(avatarLayoutManager, "com/tencent/mm/plugin/story/ui/view/gallery/GalleryVerticalControlView", "setScrollOffset", "(IF)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        return oh5.f0.f319900a;
    }
}
