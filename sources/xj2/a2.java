package xj2;

import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;
import com.tencent.mm.sdk.platformtools.d4;
import xm2.ha;
import xm2.pa;

/* loaded from: classes14.dex */
public final class a2 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public long f424095d = -1;

    /* renamed from: e, reason: collision with root package name */
    public long f424096e = -1;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLiveThumbPlayerProxy f424097f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ha f424098g;

    public a2(FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy, ha haVar) {
        this.f424097f = finderLiveThumbPlayerProxy;
        this.f424098g = haVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f424097f;
        long currentPlayMs = finderLiveThumbPlayerProxy.getCurrentPlayMs();
        long videoDurationMs = finderLiveThumbPlayerProxy.getVideoDurationMs();
        if (this.f424096e != currentPlayMs) {
            pa lifecycle = finderLiveThumbPlayerProxy.getLifecycle();
            ha haVar = this.f424098g;
            if (lifecycle != null) {
                lifecycle.s(haVar.f424938d, currentPlayMs, videoDurationMs);
            }
            long j16 = this.f424095d;
            if (j16 == -1 || currentPlayMs - j16 > 1000 || currentPlayMs < j16) {
                pa lifecycle2 = finderLiveThumbPlayerProxy.getLifecycle();
                if (lifecycle2 != null) {
                    pa.e(lifecycle2, haVar.f424938d, ((int) currentPlayMs) / 1000, ((int) videoDurationMs) / 1000, null, 8, null);
                }
                String fTPPTag = finderLiveThumbPlayerProxy.getFTPPTag();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(currentPlayMs);
                sb6.append('/');
                sb6.append(videoDurationMs);
                com.tencent.mm.sdk.platformtools.m2.j(fTPPTag, sb6.toString(), null);
                this.f424095d = currentPlayMs;
            }
            this.f424096e = currentPlayMs;
        }
        b74.a aVar = finderLiveThumbPlayerProxy.F;
        if (aVar == null) {
            return true;
        }
        aVar.i(currentPlayMs, videoDurationMs);
        return true;
    }
}
