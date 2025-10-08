package xm2;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.video.LiveFeedPlayerView;

/* loaded from: classes13.dex */
public final class t9 extends xh0.a {

    /* renamed from: d */
    public final /* synthetic */ LiveFeedPlayerView f425203d;

    public t9(LiveFeedPlayerView liveFeedPlayerView) {
        this.f425203d = liveFeedPlayerView;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
        LiveFeedPlayerView liveFeedPlayerView = this.f425203d;
        int i16 = com.tencent.mm.sdk.platformtools.w4.i(liveFeedPlayerView.getContext());
        StringBuilder sb6 = new StringBuilder("onNetStatus curPlayStatus:");
        sb6.append(liveFeedPlayerView.f122968h);
        sb6.append(", netQuality:");
        sb6.append(i16);
        sb6.append(", isPlaying:");
        xh0.w player = liveFeedPlayerView.getPlayer();
        boolean z16 = false;
        sb6.append(player != null && ((xh0.t) player).u());
        liveFeedPlayerView.Y(sb6.toString());
        xh0.w player2 = liveFeedPlayerView.getPlayer();
        if (player2 != null && ((xh0.t) player2).u()) {
            z16 = true;
        }
        if (z16 && i16 != -1 && liveFeedPlayerView.f122968h == -2301) {
            liveFeedPlayerView.Y("restart");
            xh0.w wVar = liveFeedPlayerView.player;
            if (wVar != null) {
                xh0.w.s(wVar, false, false, false, 6, null);
            }
            pp2.k4.o(liveFeedPlayerView, null, 1, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:425:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0307  */
    @Override // xh0.a, com.tencent.rtmp.ITXLivePlayListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPlayEvent(int r31, android.os.Bundle r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xm2.t9.onPlayEvent(int, android.os.Bundle):void");
    }
}
