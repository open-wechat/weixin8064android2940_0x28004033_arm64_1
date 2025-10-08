package xm2;

import com.tencent.mm.plugin.finder.video.LiveFeedPlayerView;
import com.tencent.rtmp.TXLiveConstants;

/* loaded from: classes9.dex */
public final class ca extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveFeedPlayerView f424856d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca(LiveFeedPlayerView liveFeedPlayerView) {
        super(1);
        this.f424856d = liveFeedPlayerView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        int iIntValue = ((Number) obj).intValue();
        Integer numValueOf = Integer.valueOf(iIntValue);
        int playStatus = 2;
        Integer[] numArr = {2003, Integer.valueOf(TXLiveConstants.PLAY_EVT_GET_MESSAGE)};
        int i16 = 0;
        while (true) {
            if (i16 >= 2) {
                z16 = false;
                break;
            }
            if (kotlin.jvm.internal.o.b(numArr[i16], numValueOf)) {
                z16 = true;
                break;
            }
            i16++;
        }
        LiveFeedPlayerView liveFeedPlayerView = this.f424856d;
        if (!z16) {
            playStatus = iIntValue < 0 ? 1 : liveFeedPlayerView.getPlayStatus();
        }
        liveFeedPlayerView.setPlayStatus(playStatus);
        return oh5.f0.f319900a;
    }
}
