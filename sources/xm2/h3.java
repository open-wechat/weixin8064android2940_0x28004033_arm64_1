package xm2;

import com.tencent.mm.plugin.finder.video.FinderLivePlayView;
import pp2.sa;

/* loaded from: classes13.dex */
public final class h3 implements sa {

    /* renamed from: a */
    public final /* synthetic */ FinderLivePlayView f424930a;

    public h3(FinderLivePlayView finderLivePlayView) {
        this.f424930a = finderLivePlayView;
    }

    @Override // pp2.sa
    public xh0.w getLivePlayer() {
        return this.f424930a.getTxLivePlayer();
    }
}
