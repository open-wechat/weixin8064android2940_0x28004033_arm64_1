package xm2;

import com.tencent.mm.plugin.finder.video.LiveFeedPlayerView;

/* loaded from: classes9.dex */
public final class r9 implements s00.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f425157a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LiveFeedPlayerView f425158b;

    public r9(long j16, LiveFeedPlayerView liveFeedPlayerView) {
        this.f425157a = j16;
        this.f425158b = liveFeedPlayerView;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) {
        StringBuilder sb6 = new StringBuilder("tryToNotifyLiveEnd liveStatus:");
        sb6.append(i16);
        sb6.append(", local liveId:");
        long j17 = this.f425157a;
        sb6.append(j17);
        sb6.append(" resp live id ");
        sb6.append(j16);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j("AbsTXLivePlayListener", sb6.toString(), null);
        if (j17 == j16 && i16 == 2) {
            LiveFeedPlayerView liveFeedPlayerView = this.f425158b;
            xh0.w player = liveFeedPlayerView.getPlayer();
            if (player != null) {
                xh0.w.s(player, true, false, false, 6, null);
            }
            liveFeedPlayerView.X();
        }
    }
}
