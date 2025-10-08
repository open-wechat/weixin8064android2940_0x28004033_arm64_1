package fo2;

import com.tencent.mm.plugin.finder.view.image.FinderLivePhotoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;
import xm2.o9;

/* loaded from: classes2.dex */
public final class l extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLivePhotoLayout f232351d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(FinderLivePhotoLayout finderLivePhotoLayout) {
        super(0);
        this.f232351d = finderLivePhotoLayout;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLivePhotoLayout finderLivePhotoLayout = this.f232351d;
        o9 videoView = finderLivePhotoLayout.getVideoView();
        if (!((videoView != null ? videoView.getAlpha() : 0.0f) == 0.0f)) {
            o9 videoView2 = finderLivePhotoLayout.getVideoView();
            if (videoView2 != null) {
                videoView2.setAlpha(0.0f);
            }
            finderLivePhotoLayout.getThumbView().setVisibility(0);
            m2.j(finderLivePhotoLayout.getF124383e(), "[showThumb]", null);
        }
        return f0.f319900a;
    }
}
