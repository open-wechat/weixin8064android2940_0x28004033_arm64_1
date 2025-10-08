package xm2;

import com.tencent.mm.plugin.finder.video.LiveFeedPlayerView;

/* loaded from: classes13.dex */
public final class q9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveFeedPlayerView f425139d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9(LiveFeedPlayerView liveFeedPlayerView) {
        super(0);
        this.f425139d = liveFeedPlayerView;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("LiveFeedPlayerView, live url=");
        ha haVar = this.f425139d.f122982y;
        sb6.append(haVar != null ? haVar.f424935a : null);
        return sb6.toString();
    }
}
