package xm2;

import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.LiveFeedPlayerView;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class ea extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LiveFeedPlayerView f424896d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea(LiveFeedPlayerView liveFeedPlayerView) {
        super(0);
        this.f424896d = liveFeedPlayerView;
    }

    @Override // di5.a
    public Object invoke() {
        FeedData feedData;
        LiveFeedPlayerView liveFeedPlayerView = this.f424896d;
        ha haVar = liveFeedPlayerView.f122982y;
        l62.k kVar = new l62.k(1, (haVar == null || (feedData = haVar.f424940f) == null) ? 0L : feedData.getLiveId(), 0, 0, 12, null);
        liveFeedPlayerView.N = true;
        kVar.f296155d = new u9(new WeakReference(liveFeedPlayerView));
        return kVar;
    }
}
