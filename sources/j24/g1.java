package j24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;

/* loaded from: classes3.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276313d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(StoryGalleryView storyGalleryView) {
        super(2);
        this.f276313d = storyGalleryView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        View child = (View) obj2;
        kotlin.jvm.internal.o.g(child, "child");
        StoryGalleryView.s(this.f276313d, iIntValue, child);
        return oh5.f0.f319900a;
    }
}
