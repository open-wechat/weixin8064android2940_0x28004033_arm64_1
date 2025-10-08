package xm2;

import com.tencent.mm.plugin.finder.video.FinderLiveCardMediaLayout;

/* loaded from: classes2.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCardMediaLayout f425217d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f425218e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(FinderLiveCardMediaLayout finderLiveCardMediaLayout, String str) {
        super(0);
        this.f425217d = finderLiveCardMediaLayout;
        this.f425218e = str;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveCardMediaLayout finderLiveCardMediaLayout = this.f425217d;
        o9 videoView = finderLiveCardMediaLayout.getVideoView();
        if (kotlin.jvm.internal.o.a(videoView != null ? Float.valueOf(videoView.getAlpha()) : null, 0.0f)) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveCardMediaLayout", "return for alpha == 0.", null);
        } else {
            o9 videoView2 = finderLiveCardMediaLayout.getVideoView();
            if (videoView2 != null) {
                videoView2.setAlpha(0.0f);
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveCardMediaLayout", "[hideLive] " + this.f425218e + ' ' + finderLiveCardMediaLayout.l(), null);
        }
        return oh5.f0.f319900a;
    }
}
