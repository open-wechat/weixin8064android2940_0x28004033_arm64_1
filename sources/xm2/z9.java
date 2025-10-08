package xm2;

import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.LiveFeedPlayerView;

/* loaded from: classes9.dex */
public final class z9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f425329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LiveFeedPlayerView f425330e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9(boolean z16, LiveFeedPlayerView liveFeedPlayerView) {
        super(0);
        this.f425329d = z16;
        this.f425330e = liveFeedPlayerView;
    }

    @Override // di5.a
    public Object invoke() {
        FeedData feedData;
        float f16 = this.f425329d ? 1.0f : 0.0f;
        LiveFeedPlayerView liveFeedPlayerView = this.f425330e;
        if (!(liveFeedPlayerView.getAlpha() == f16)) {
            StringBuilder sb6 = new StringBuilder("set alpha:");
            sb6.append(f16);
            sb6.append(" feedId: ");
            ha haVar = liveFeedPlayerView.f122982y;
            sb6.append((haVar == null || (feedData = haVar.f424940f) == null) ? null : Long.valueOf(feedData.getFeedId()));
            liveFeedPlayerView.Y(sb6.toString());
            liveFeedPlayerView.setAlpha(f16);
        }
        return oh5.f0.f319900a;
    }
}
