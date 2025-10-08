package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;

/* loaded from: classes4.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276319d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(StoryGalleryView storyGalleryView) {
        super(1);
        this.f276319d = storyGalleryView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        c24.l lVar = this.f276319d.A;
        if (lVar != null) {
            lVar.b(iIntValue);
        }
        return oh5.f0.f319900a;
    }
}
