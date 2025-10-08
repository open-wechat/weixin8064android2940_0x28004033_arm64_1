package fi2;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherVoiceRoomLinkMicView;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes13.dex */
public final class z extends xh0.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PlayTogetherVoiceRoomLinkMicView f229596d;

    public z(PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView) {
        this.f229596d = playTogetherVoiceRoomLinkMicView;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
        PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView = this.f229596d;
        int i16 = w4.i(playTogetherVoiceRoomLinkMicView.getContext());
        StringBuilder sb6 = new StringBuilder("onNetStatus curPlayStatus:");
        sb6.append(playTogetherVoiceRoomLinkMicView.f115218t);
        sb6.append(", netQuality:");
        sb6.append(i16);
        sb6.append(", isPlaying:");
        yh0.c player = playTogetherVoiceRoomLinkMicView.getPlayer();
        sb6.append(player != null && player.u());
        PlayTogetherVoiceRoomLinkMicView.s(playTogetherVoiceRoomLinkMicView, sb6.toString(), 0, 2, null);
        yh0.c player2 = playTogetherVoiceRoomLinkMicView.getPlayer();
        if ((player2 != null && player2.u()) && i16 != -1 && playTogetherVoiceRoomLinkMicView.f115218t == -2301) {
            playTogetherVoiceRoomLinkMicView.t();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b4  */
    @Override // xh0.a, com.tencent.rtmp.ITXLivePlayListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPlayEvent(int r29, android.os.Bundle r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1108
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fi2.z.onPlayEvent(int, android.os.Bundle):void");
    }
}
