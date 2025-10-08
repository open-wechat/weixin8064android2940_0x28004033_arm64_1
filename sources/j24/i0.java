package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;

/* loaded from: classes4.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276324d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(StoryGalleryView storyGalleryView) {
        super(0);
        this.f276324d = storyGalleryView;
    }

    @Override // di5.a
    public Object invoke() {
        StoryGalleryView storyGalleryView = this.f276324d;
        if (storyGalleryView.I != null) {
            d24.d.f207627a.a(12);
            r0 r0Var = storyGalleryView.I;
            if (r0Var != null) {
                ((f24.c) r0Var).a();
            }
        } else {
            q14.h hVar = storyGalleryView.C;
            if (hVar != null) {
                hVar.Y0();
            }
        }
        return oh5.f0.f319900a;
    }
}
