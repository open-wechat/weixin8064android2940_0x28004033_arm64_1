package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;

/* loaded from: classes4.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276290d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(StoryGalleryView storyGalleryView) {
        super(2);
        this.f276290d = storyGalleryView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        c24.l lVar = this.f276290d.A;
        if (lVar != null) {
            lVar.h(3, iIntValue, zBooleanValue);
        }
        return oh5.f0.f319900a;
    }
}
