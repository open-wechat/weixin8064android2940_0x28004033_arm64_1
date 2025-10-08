package xm2;

import com.tencent.mm.plugin.finder.video.FinderLiveCardMediaLayout;

/* loaded from: classes2.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCardMediaLayout f425314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f425315e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(FinderLiveCardMediaLayout finderLiveCardMediaLayout, String str) {
        super(0);
        this.f425314d = finderLiveCardMediaLayout;
        this.f425315e = str;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveCardMediaLayout finderLiveCardMediaLayout = this.f425314d;
        o9 videoView = finderLiveCardMediaLayout.getVideoView();
        if (kotlin.jvm.internal.o.a(videoView != null ? Float.valueOf(videoView.getAlpha()) : null, 1.0f)) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveCardMediaLayout", "return for alpha == 1.", null);
        } else {
            o9 videoView2 = finderLiveCardMediaLayout.getVideoView();
            if (videoView2 != null) {
                videoView2.setAlpha(1.0f);
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveCardMediaLayout", "[showLive] " + this.f425315e + ' ' + finderLiveCardMediaLayout.l(), null);
        }
        return oh5.f0.f319900a;
    }
}
