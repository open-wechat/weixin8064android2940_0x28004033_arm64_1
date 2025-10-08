package qg2;

import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.mm.sdk.platformtools.m2;
import s00.u0;
import xh0.w;

/* loaded from: classes9.dex */
public final class e implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f336902a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NearbyLivePreviewView f336903b;

    public e(long j16, NearbyLivePreviewView nearbyLivePreviewView) {
        this.f336902a = j16;
        this.f336903b = nearbyLivePreviewView;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) {
        StringBuilder sb6 = new StringBuilder("tryToNotifyLiveEnd liveStatus:");
        sb6.append(i16);
        sb6.append(", local liveId:");
        long j17 = this.f336902a;
        sb6.append(j17);
        sb6.append(" resp live id ");
        sb6.append(j16);
        sb6.append('!');
        m2.j("AbsTXLivePlayListener", sb6.toString(), null);
        if (j17 == j16 && i16 == 2) {
            NearbyLivePreviewView nearbyLivePreviewView = this.f336903b;
            w player = nearbyLivePreviewView.getPlayer();
            if (player != null) {
                w.s(player, true, false, false, 6, null);
            }
            NearbyLivePreviewView.b(nearbyLivePreviewView);
        }
    }
}
