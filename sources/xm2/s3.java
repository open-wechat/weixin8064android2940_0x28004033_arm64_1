package xm2;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.FinderLivePlayView;
import org.json.JSONException;
import wq4.jp1;

/* loaded from: classes13.dex */
public final class s3 extends xh0.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePlayView f425163d;

    public s3(FinderLivePlayView finderLivePlayView) {
        this.f425163d = finderLivePlayView;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) throws JSONException {
        ha haVar;
        FeedData feedData;
        jp1 liveInfo;
        FinderLivePlayView finderLivePlayView = this.f425163d;
        int i16 = com.tencent.mm.sdk.platformtools.w4.i(finderLivePlayView.getContext());
        StringBuilder sb6 = new StringBuilder("onNetStatus curPlayStatus:");
        sb6.append(finderLivePlayView.f122827g);
        sb6.append(", netQuality:");
        sb6.append(i16);
        sb6.append(", isPlaying:");
        xh0.w txLivePlayer = finderLivePlayView.getTxLivePlayer();
        sb6.append(txLivePlayer != null && ((xh0.t) txLivePlayer).u());
        com.tencent.mm.sdk.platformtools.m2.j("AbsTXLivePlayListener", sb6.toString(), null);
        xh0.w txLivePlayer2 = finderLivePlayView.getTxLivePlayer();
        if (!(txLivePlayer2 != null && ((xh0.t) txLivePlayer2).u()) || i16 == -1 || finderLivePlayView.f122827g != -2301 || (haVar = finderLivePlayView.f122832n) == null) {
            return;
        }
        String str = haVar.f424935a;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || str == null) {
            return;
        }
        xh0.w txLivePlayer3 = finderLivePlayView.getTxLivePlayer();
        if (txLivePlayer3 != null) {
            xh0.w.s(txLivePlayer3, false, false, false, 6, null);
        }
        if (md2.k4.f304092a.A0()) {
            ha haVar2 = finderLivePlayView.f122832n;
            if ((haVar2 == null || (feedData = haVar2.f424940f) == null || (liveInfo = feedData.getLiveInfo()) == null || liveInfo.getInteger(2) != 2) ? false : true) {
                com.tencent.mm.sdk.platformtools.m2.j("AbsTXLivePlayListener", "onNetStatus try to start play but live status is end!", null);
                return;
            }
        }
        if (str == null) {
            str = "";
        }
        finderLivePlayView.W(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:442:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x03dc  */
    @Override // xh0.a, com.tencent.rtmp.ITXLivePlayListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPlayEvent(int r27, android.os.Bundle r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xm2.s3.onPlayEvent(int, android.os.Bundle):void");
    }
}
