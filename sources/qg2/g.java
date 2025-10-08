package qg2;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.mm.sdk.platformtools.w4;
import xh0.t;
import xh0.w;

/* loaded from: classes13.dex */
public final class g extends xh0.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyLivePreviewView f336905d;

    public g(NearbyLivePreviewView nearbyLivePreviewView) {
        this.f336905d = nearbyLivePreviewView;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
        NearbyLivePreviewView nearbyLivePreviewView = this.f336905d;
        int i16 = w4.i(nearbyLivePreviewView.getContext());
        StringBuilder sb6 = new StringBuilder("onNetStatus curPlayStatus:");
        sb6.append(nearbyLivePreviewView.f114616n);
        sb6.append(", netQuality:");
        sb6.append(i16);
        sb6.append(", isPlaying:");
        w player = nearbyLivePreviewView.getPlayer();
        sb6.append(player != null && ((t) player).u());
        nearbyLivePreviewView.r(sb6.toString());
        w player2 = nearbyLivePreviewView.getPlayer();
        if ((player2 != null && ((t) player2).u()) && i16 != -1 && nearbyLivePreviewView.f114616n == -2301) {
            nearbyLivePreviewView.r("restart");
            w wVar = nearbyLivePreviewView.player;
            if (wVar != null) {
                w.s(wVar, false, false, false, 6, null);
            }
            nearbyLivePreviewView.f114617o = false;
            dc5.f.K(nearbyLivePreviewView, nearbyLivePreviewView.f114621s, null, null, null, 14, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ad  */
    @Override // xh0.a, com.tencent.rtmp.ITXLivePlayListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPlayEvent(int r31, android.os.Bundle r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qg2.g.onPlayEvent(int, android.os.Bundle):void");
    }
}
