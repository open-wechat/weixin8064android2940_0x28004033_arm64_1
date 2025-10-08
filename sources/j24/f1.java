package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes4.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276304d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(StoryGalleryView storyGalleryView) {
        super(1);
        this.f276304d = storyGalleryView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        boolean z16 = iIntValue == 3;
        StoryGalleryView storyGalleryView = this.f276304d;
        storyGalleryView.B = z16;
        storyGalleryView.f162213y.setScrollEnable(!z16);
        storyGalleryView.H = iIntValue == 1;
        o35.a0 a0Var = storyGalleryView.f162192J;
        x3.l(a0Var.f316374j);
        a0Var.f316373i = !storyGalleryView.B;
        return oh5.f0.f319900a;
    }
}
