package j24;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.story.ui.view.gallery.GalleryHorizontalControlView;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;

/* loaded from: classes4.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276303d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(StoryGalleryView storyGalleryView) {
        super(3);
        this.f276303d = storyGalleryView;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        StoryGalleryView.t(this.f276303d, ((Number) obj).intValue(), (RecyclerView) obj2, (GalleryHorizontalControlView) obj3);
        return oh5.f0.f319900a;
    }
}
