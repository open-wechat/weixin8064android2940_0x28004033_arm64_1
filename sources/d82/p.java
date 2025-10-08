package d82;

import android.os.Bundle;
import com.tencent.mm.live.core.view.LiveVideoView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class p extends xh0.a {

    /* renamed from: d */
    public final /* synthetic */ s f209006d;

    /* renamed from: e */
    public final /* synthetic */ LiveVideoView f209007e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f209008f;

    /* renamed from: g */
    public final /* synthetic */ di5.a f209009g;

    public p(s sVar, LiveVideoView liveVideoView, di5.l lVar, di5.a aVar) {
        this.f209006d = sVar;
        this.f209007e = liveVideoView;
        this.f209008f = lVar;
        this.f209009g = aVar;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
    }

    @Override // xh0.a, com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) {
        super.onPlayEvent(i16, bundle);
        if (i16 == 2009) {
            m2.j("AbsTXLivePlayListener", "switchInLiveRoom onPlayEvent PLAY_EVT_CHANGE_RESOLUTION", null);
            return;
        }
        if (i16 != 2033) {
            return;
        }
        m2.j("AbsTXLivePlayListener", "switchInLiveRoom switch view success. #1", null);
        s sVar = this.f209006d;
        sVar.getClass();
        LiveVideoView liveVideoView = this.f209007e;
        liveVideoView.post(new o(sVar, liveVideoView, this.f209008f, this.f209009g));
    }
}
