package fo2;

import com.tencent.mm.plugin.finder.view.image.FinderLivePhotoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import xm2.o9;

/* loaded from: classes2.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLivePhotoLayout f232346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f232347e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(FinderLivePhotoLayout finderLivePhotoLayout, String str) {
        super(0);
        this.f232346d = finderLivePhotoLayout;
        this.f232347e = str;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLivePhotoLayout finderLivePhotoLayout = this.f232346d;
        o9 videoView = finderLivePhotoLayout.getVideoView();
        if (o.a(videoView != null ? Float.valueOf(videoView.getAlpha()) : null, 1.0f)) {
            m2.s(finderLivePhotoLayout.getF124383e(), "dismissThumb return for alpha == 1.", null);
        } else {
            o9 videoView2 = finderLivePhotoLayout.getVideoView();
            if (videoView2 != null) {
                videoView2.setAlpha(1.0f);
            }
            finderLivePhotoLayout.getThumbView().setVisibility(8);
            m2.j(finderLivePhotoLayout.getF124383e(), "[dismissThumb] " + this.f232347e, null);
        }
        return f0.f319900a;
    }
}
