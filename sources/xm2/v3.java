package xm2;

import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.FinderLivePlayView;

/* loaded from: classes13.dex */
public final class v3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePlayView f425230d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(FinderLivePlayView finderLivePlayView) {
        super(0);
        this.f425230d = finderLivePlayView;
    }

    @Override // di5.a
    public Object invoke() {
        FeedData feedData;
        FeedData feedData2;
        FeedData feedData3;
        FeedData feedData4;
        FinderLivePlayView finderLivePlayView = this.f425230d;
        if (finderLivePlayView.f122846y0) {
            l52.r1 r1Var = finderLivePlayView.f122823J;
            if (r1Var != null) {
                l52.p1 p1Var = (l52.p1) ((l52.c0) r1Var).f295863a.f295876a;
                if (p1Var.O2()) {
                    StringBuilder sb6 = new StringBuilder("onLivePlayerPause, feedId: ");
                    l52.q0 q0Var = p1Var.B;
                    sb6.append((q0Var == null || (feedData3 = q0Var.f295959h) == null) ? null : Long.valueOf(feedData3.getFeedId()));
                    com.tencent.mm.sdk.platformtools.m2.j("FinderVideoPassive", sb6.toString(), null);
                    p1Var.m2().setMusicCtrlBtnStatus(false);
                } else {
                    StringBuilder sb7 = new StringBuilder("currFeed mediaType: ");
                    l52.q0 q0Var2 = p1Var.B;
                    sb7.append((q0Var2 == null || (feedData4 = q0Var2.f295959h) == null) ? null : Integer.valueOf(feedData4.getMediaType()));
                    sb7.append(", not live feed");
                    com.tencent.mm.sdk.platformtools.m2.j("FinderVideoPassive", sb7.toString(), null);
                }
            }
        } else {
            l52.r1 r1Var2 = finderLivePlayView.f122823J;
            if (r1Var2 != null) {
                l52.p1 p1Var2 = (l52.p1) ((l52.c0) r1Var2).f295863a.f295876a;
                if (p1Var2.O2()) {
                    StringBuilder sb8 = new StringBuilder("onLivePlayerPlay, feedId: ");
                    l52.q0 q0Var3 = p1Var2.B;
                    sb8.append((q0Var3 == null || (feedData = q0Var3.f295959h) == null) ? null : Long.valueOf(feedData.getFeedId()));
                    com.tencent.mm.sdk.platformtools.m2.j("FinderVideoPassive", sb8.toString(), null);
                    p1Var2.m2().setMusicCtrlBtnStatus(true);
                } else {
                    StringBuilder sb9 = new StringBuilder("currFeed mediaType: ");
                    l52.q0 q0Var4 = p1Var2.B;
                    sb9.append((q0Var4 == null || (feedData2 = q0Var4.f295959h) == null) ? null : Integer.valueOf(feedData2.getMediaType()));
                    sb9.append(", not live feed");
                    com.tencent.mm.sdk.platformtools.m2.j("FinderVideoPassive", sb9.toString(), null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
